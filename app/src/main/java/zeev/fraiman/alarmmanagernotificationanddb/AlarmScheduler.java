package zeev.fraiman.alarmmanagernotificationanddb;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;

import androidx.annotation.NonNull;

public final class AlarmScheduler {

    public enum ScheduleResult {
        EXACT,
        INEXACT_FALLBACK,
        FAILED
    }

    private AlarmScheduler() {
        // Utility class
    }

    public static boolean canScheduleExactAlarms(@NonNull Context context) {
        AlarmManager alarmManager = context.getSystemService(AlarmManager.class);
        if (alarmManager == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            return alarmManager.canScheduleExactAlarms();
        }
        return true;
    }

    @NonNull
    public static ScheduleResult scheduleAlarm(@NonNull Context context, @NonNull NotificationItem item) {
        AlarmManager alarmManager = context.getSystemService(AlarmManager.class);
        if (alarmManager == null || item.getId() == NotificationConstants.INVALID_NOTIFICATION_ID) {
            return ScheduleResult.FAILED;
        }

        Intent intent = new Intent(context, NotificationReceiver.class);
        intent.putExtra(NotificationConstants.EXTRA_NOTIFICATION_ID, item.getId());
        intent.putExtra(NotificationConstants.EXTRA_MESSAGE, item.getMessage());

        PendingIntent pendingIntent = PendingIntent.getBroadcast(
                context,
                item.getId(),
                intent,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
        );

        if (canScheduleExactAlarms(context)) {
            try {
                alarmManager.setExactAndAllowWhileIdle(
                        AlarmManager.RTC_WAKEUP,
                        item.getTriggerTime(),
                        pendingIntent
                );
                return ScheduleResult.EXACT;
            } catch (SecurityException ignored) {
                // Fall back to inexact alarm if exact alarm permission was revoked concurrently
            }
        }

        alarmManager.setAndAllowWhileIdle(
                AlarmManager.RTC_WAKEUP,
                item.getTriggerTime(),
                pendingIntent
        );
        return ScheduleResult.INEXACT_FALLBACK;
    }

    public static void cancelAlarm(@NonNull Context context, int notificationId) {
        if (notificationId == NotificationConstants.INVALID_NOTIFICATION_ID) {
            return;
        }
        AlarmManager alarmManager = context.getSystemService(AlarmManager.class);
        if (alarmManager == null) {
            return;
        }

        Intent intent = new Intent(context, NotificationReceiver.class);
        PendingIntent pendingIntent = PendingIntent.getBroadcast(
                context,
                notificationId,
                intent,
                PendingIntent.FLAG_NO_CREATE | PendingIntent.FLAG_IMMUTABLE
        );
        if (pendingIntent != null) {
            alarmManager.cancel(pendingIntent);
            pendingIntent.cancel();
        }
    }
}
