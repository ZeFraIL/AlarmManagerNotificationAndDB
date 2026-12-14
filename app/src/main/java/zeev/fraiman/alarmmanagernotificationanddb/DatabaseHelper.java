package zeev.fraiman.alarmmanagernotificationanddb;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.NonNull;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "notifications.db";
    private static final int DATABASE_VERSION = 2;

    public static final String TABLE_NAME = "mNotifications";
    public static final String COLUMN_ID = "ID";
    public static final String COLUMN_MESSAGE = "mMessage";
    public static final String COLUMN_TIME = "mTime";

    private static volatile DatabaseHelper instance;

    public static DatabaseHelper getInstance(@NonNull Context context) {
        if (instance == null) {
            synchronized (DatabaseHelper.class) {
                if (instance == null) {
                    instance = new DatabaseHelper(context.getApplicationContext());
                }
            }
        }
        return instance;
    }

    DatabaseHelper(@NonNull Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTableSql = "CREATE TABLE IF NOT EXISTS " + TABLE_NAME + " ("
                + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COLUMN_MESSAGE + " TEXT NOT NULL, "
                + COLUMN_TIME + " INTEGER NOT NULL)";
        db.execSQL(createTableSql);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        if (oldVersion < 2) {
            db.beginTransaction();
            try {
                String tempTable = TABLE_NAME + "_v2";
                db.execSQL("CREATE TABLE " + tempTable + " ("
                        + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                        + COLUMN_MESSAGE + " TEXT NOT NULL, "
                        + COLUMN_TIME + " INTEGER NOT NULL)");
                db.execSQL("INSERT INTO " + tempTable + " (" + COLUMN_MESSAGE + ", " + COLUMN_TIME + ") "
                        + "SELECT COALESCE(" + COLUMN_MESSAGE + ", ''), COALESCE(" + COLUMN_TIME + ", 0) "
                        + "FROM " + TABLE_NAME);
                db.execSQL("DROP TABLE " + TABLE_NAME);
                db.execSQL("ALTER TABLE " + tempTable + " RENAME TO " + TABLE_NAME);
                db.setTransactionSuccessful();
            } finally {
                db.endTransaction();
            }
        }
    }

    public int insertNotification(@NonNull String message, long time) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_MESSAGE, message);
        values.put(COLUMN_TIME, time);

        long rowId = db.insert(TABLE_NAME, null, values);
        if (rowId == -1L || rowId > Integer.MAX_VALUE) {
            return NotificationConstants.INVALID_NOTIFICATION_ID;
        }
        return (int) rowId;
    }

    public boolean deleteNotification(int id) {
        if (id == NotificationConstants.INVALID_NOTIFICATION_ID) {
            return false;
        }
        SQLiteDatabase db = getWritableDatabase();
        int deletedRows = db.delete(
                TABLE_NAME,
                COLUMN_ID + " = ?",
                new String[]{String.valueOf(id)}
        );
        return deletedRows > 0;
    }

    public int deleteNotificationsBefore(long timeMillis) {
        SQLiteDatabase db = getWritableDatabase();
        return db.delete(
                TABLE_NAME,
                COLUMN_TIME + " <= ?",
                new String[]{String.valueOf(timeMillis)}
        );
    }

    @NonNull
    public List<NotificationItem> getAllNotifications() {
        List<NotificationItem> items = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        String[] columns = {COLUMN_ID, COLUMN_MESSAGE, COLUMN_TIME};

        try (Cursor cursor = db.query(
                TABLE_NAME,
                columns,
                null,
                null,
                null,
                null,
                COLUMN_TIME + " ASC"
        )) {
            int idIndex = cursor.getColumnIndexOrThrow(COLUMN_ID);
            int messageIndex = cursor.getColumnIndexOrThrow(COLUMN_MESSAGE);
            int timeIndex = cursor.getColumnIndexOrThrow(COLUMN_TIME);

            while (cursor.moveToNext()) {
                int id = cursor.getInt(idIndex);
                String message = cursor.getString(messageIndex);
                long time = cursor.getLong(timeIndex);
                items.add(new NotificationItem(id, message != null ? message : "", time));
            }
        }
        return items;
    }

    @NonNull
    public List<NotificationItem> getFutureNotifications(long currentTimeMillis) {
        List<NotificationItem> items = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        String[] columns = {COLUMN_ID, COLUMN_MESSAGE, COLUMN_TIME};

        try (Cursor cursor = db.query(
                TABLE_NAME,
                columns,
                COLUMN_TIME + " > ?",
                new String[]{String.valueOf(currentTimeMillis)},
                null,
                null,
                COLUMN_TIME + " ASC"
        )) {
            int idIndex = cursor.getColumnIndexOrThrow(COLUMN_ID);
            int messageIndex = cursor.getColumnIndexOrThrow(COLUMN_MESSAGE);
            int timeIndex = cursor.getColumnIndexOrThrow(COLUMN_TIME);

            while (cursor.moveToNext()) {
                int id = cursor.getInt(idIndex);
                String message = cursor.getString(messageIndex);
                long time = cursor.getLong(timeIndex);
                items.add(new NotificationItem(id, message != null ? message : "", time));
            }
        }
        return items;
    }
}
