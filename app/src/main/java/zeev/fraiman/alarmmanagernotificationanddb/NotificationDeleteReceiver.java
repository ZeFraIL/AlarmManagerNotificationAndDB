package zeev.fraiman.alarmmanagernotificationanddb;

import android.app.NotificationManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

public class NotificationDeleteReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {
        int notificationId = intent.getIntExtra("notification_id", 0);

        // Delete the notification from screen
        NotificationManager notificationManager = (NotificationManager) context.
                getSystemService(Context.NOTIFICATION_SERVICE);
        notificationManager.cancel(notificationId);

        // delete notification from DB
        DatabaseHelper dbHelper = new DatabaseHelper(context);
        dbHelper.deleteNotification(notificationId);
    }
}
