package zeev.fraiman.alarmmanagernotificationanddb;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

public class NotificationDeleteReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {
        if (context == null || intent == null) {
            return;
        }

        int notificationId = intent.getIntExtra(
                NotificationConstants.EXTRA_NOTIFICATION_ID,
                NotificationConstants.INVALID_NOTIFICATION_ID
        );
        if (notificationId == NotificationConstants.INVALID_NOTIFICATION_ID) {
            return;
        }

        NotificationHelper.cancelNotification(context, notificationId);

        Context appContext = context.getApplicationContext();
        PendingResult pendingResult = goAsync();
        AppExecutors.diskIO().execute(() -> {
            try {
                DatabaseHelper.getInstance(appContext).deleteNotification(notificationId);
            } finally {
                pendingResult.finish();
            }
        });
    }
}
