package zeev.fraiman.alarmmanagernotificationanddb;

import android.app.AlarmManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;

import java.util.List;

public class BootReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {
        if (context == null || intent == null) {
            return;
        }

        String action = intent.getAction();
        boolean isBootCompleted = Intent.ACTION_BOOT_COMPLETED.equals(action);
        boolean isExactAlarmStateChanged = Build.VERSION.SDK_INT >= Build.VERSION_CODES.S
                && AlarmManager.ACTION_SCHEDULE_EXACT_ALARM_PERMISSION_STATE_CHANGED.equals(action);

        if (!isBootCompleted && !isExactAlarmStateChanged) {
            return;
        }

        Context appContext = context.getApplicationContext();
        PendingResult pendingResult = goAsync();
        AppExecutors.diskIO().execute(() -> {
            try {
                DatabaseHelper dbHelper = DatabaseHelper.getInstance(appContext);
                long now = System.currentTimeMillis();
                dbHelper.deleteNotificationsBefore(now);
                List<NotificationItem> futureItems = dbHelper.getFutureNotifications(now);
                for (NotificationItem item : futureItems) {
                    AlarmScheduler.scheduleAlarm(appContext, item);
                }
            } finally {
                pendingResult.finish();
            }
        });
    }
}
