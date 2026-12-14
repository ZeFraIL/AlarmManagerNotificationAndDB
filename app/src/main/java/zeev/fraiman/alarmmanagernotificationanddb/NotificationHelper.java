package zeev.fraiman.alarmmanagernotificationanddb;

import android.Manifest;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;

public final class NotificationHelper {

    private NotificationHelper() {
        // Utility class
    }

    public static void createNotificationChannel(@NonNull Context context) {
        NotificationManager notificationManager = context.getSystemService(NotificationManager.class);
        if (notificationManager == null) {
            return;
        }
        NotificationChannel channel = new NotificationChannel(
                NotificationConstants.CHANNEL_ID,
                context.getString(R.string.notification_channel_name),
                NotificationManager.IMPORTANCE_HIGH
        );
        channel.setDescription(context.getString(R.string.notification_channel_description));
        notificationManager.createNotificationChannel(channel);
    }

    public static boolean hasNotificationPermission(@NonNull Context context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            return ContextCompat.checkSelfPermission(
                    context,
                    Manifest.permission.POST_NOTIFICATIONS
            ) == PackageManager.PERMISSION_GRANTED;
        }
        return true;
    }

    public static void showNotification(
            @NonNull Context context,
            int notificationId,
            @Nullable String rawMessage
    ) {
        NotificationManager notificationManager = context.getSystemService(NotificationManager.class);
        if (notificationManager == null || !hasNotificationPermission(context)) {
            return;
        }

        createNotificationChannel(context);

        String normalizedMessage = NotificationValidator.normalizeMessage(rawMessage);
        String message = normalizedMessage.isEmpty()
                ? context.getString(R.string.notification_default_message)
                : normalizedMessage;

        Intent openAppIntent = new Intent(context, MainActivity.class);
        openAppIntent.putExtra(NotificationConstants.EXTRA_NOTIFICATION_ID, notificationId);
        openAppIntent.setFlags(
                Intent.FLAG_ACTIVITY_NEW_TASK
                        | Intent.FLAG_ACTIVITY_CLEAR_TOP
                        | Intent.FLAG_ACTIVITY_SINGLE_TOP
        );
        PendingIntent contentPendingIntent = PendingIntent.getActivity(
                context,
                notificationId,
                openAppIntent,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
        );

        Intent deleteIntent = new Intent(context, NotificationDeleteReceiver.class);
        deleteIntent.putExtra(NotificationConstants.EXTRA_NOTIFICATION_ID, notificationId);
        PendingIntent deletePendingIntent = PendingIntent.getBroadcast(
                context,
                notificationId,
                deleteIntent,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
        );

        Notification notification = new NotificationCompat.Builder(context, NotificationConstants.CHANNEL_ID)
                .setSmallIcon(R.drawable.ic_notification)
                .setContentTitle(context.getString(R.string.notification_title))
                .setContentText(message)
                .setStyle(new NotificationCompat.BigTextStyle().bigText(message))
                .setCategory(NotificationCompat.CATEGORY_REMINDER)
                .setPriority(NotificationCompat.PRIORITY_HIGH)
                .setAutoCancel(true)
                .setTimeoutAfter(NotificationConstants.NOTIFICATION_TIMEOUT_MS)
                .setContentIntent(contentPendingIntent)
                .setDeleteIntent(deletePendingIntent)
                .build();

        notificationManager.notify(notificationId, notification);
    }

    public static void cancelNotification(@NonNull Context context, int notificationId) {
        if (notificationId == NotificationConstants.INVALID_NOTIFICATION_ID) {
            return;
        }
        NotificationManager notificationManager = context.getSystemService(NotificationManager.class);
        if (notificationManager != null) {
            notificationManager.cancel(notificationId);
        }
    }
}
