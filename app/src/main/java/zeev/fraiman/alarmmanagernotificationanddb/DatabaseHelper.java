package zeev.fraiman.alarmmanagernotificationanddb;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "notifications.db";

    public static final String TABLE_NAME = "mNotifications";
    public static final String COLUMN_ID = "ID";
    public static final String COLUMN_MESSAGE = "mMessage";
    public static final String COLUMN_TIME = "mTime";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String st = "CREATE TABLE IF NOT EXISTS " + TABLE_NAME + " ("
                + COLUMN_ID + " TEXT PRIMARY KEY, "
                + COLUMN_MESSAGE + " TEXT, "
                + COLUMN_TIME + " INTEGER)";
        db.execSQL(st);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        //db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        //onCreate(db);
    }

    public int insertNotification(String message, long time) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_ID, ""+System.currentTimeMillis());
        values.put(COLUMN_MESSAGE, message);
        values.put(COLUMN_TIME, time);

        long id = db.insert(TABLE_NAME, null, values);
        db.close();
        return (int) id;
    }

    public void deleteNotification(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_NAME, COLUMN_ID + " = ?", new String[]{String.valueOf(id)});
        db.close();
    }
}
