package zeev.fraiman.alarmmanagernotificationanddb;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;

import androidx.core.app.NotificationCompat;

public class NotificationReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {
        String message = intent.getStringExtra("message");
        int notificationId = intent.getIntExtra("notification_id", 0);

        NotificationManager notificationManager = (NotificationManager) context.
                getSystemService(Context.NOTIFICATION_SERVICE);

        // channel for notifications
        NotificationChannel channel = new NotificationChannel("default",
                "Notifications", NotificationManager.IMPORTANCE_DEFAULT);
        notificationManager.createNotificationChannel(channel);

        Notification notification = new NotificationCompat.Builder(context, "default")
                .setSmallIcon(R.drawable.ic_wolf_notification)
                .setContentTitle("Notification from ZeFra")
                .setContentText(message)
                .setAutoCancel(true)
                .build();

        // view notification
        notificationManager.notify(notificationId, notification);

        // delete notification after 10 minutes
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            notificationManager.cancel(notificationId);
            deleteNotificationFromDatabase(context, notificationId);
        }, 600000);
    }

    private void deleteNotificationFromDatabase(Context context, int notificationId) {
        DatabaseHelper dbHelper = new DatabaseHelper(context);
        dbHelper.deleteNotification(notificationId);
    }
}