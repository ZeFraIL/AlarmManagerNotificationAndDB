package zeev.fraiman.alarmmanagernotificationanddb;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

public class NotificationReceiver extends BroadcastReceiver {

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

        String message = intent.getStringExtra(NotificationConstants.EXTRA_MESSAGE);
        NotificationHelper.showNotification(context, notificationId, message);
    }
}
