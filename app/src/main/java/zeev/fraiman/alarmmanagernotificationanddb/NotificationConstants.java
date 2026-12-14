package zeev.fraiman.alarmmanagernotificationanddb;

public final class NotificationConstants {

    public static final String CHANNEL_ID = "scheduled_notifications_channel";
    public static final String EXTRA_NOTIFICATION_ID = "notification_id";
    public static final String EXTRA_MESSAGE = "message";

    public static final int INVALID_NOTIFICATION_ID = -1;
    public static final long NOTIFICATION_TIMEOUT_MS = 10 * 60 * 1000L; // 10 minutes

    private NotificationConstants() {
        // Utility class
    }
}
