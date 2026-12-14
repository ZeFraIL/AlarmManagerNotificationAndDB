package zeev.fraiman.alarmmanagernotificationanddb;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.Calendar;

public final class NotificationValidator {

    public enum ValidationError {
        NONE,
        EMPTY_MESSAGE,
        TIME_IN_PAST
    }

    private NotificationValidator() {
        // Utility class
    }

    @NonNull
    public static String normalizeMessage(@Nullable String rawMessage) {
        return rawMessage == null ? "" : rawMessage.trim();
    }

    @NonNull
    public static ValidationError validate(@Nullable String rawMessage, long triggerTimeMillis, long nowMillis) {
        if (normalizeMessage(rawMessage).isEmpty()) {
            return ValidationError.EMPTY_MESSAGE;
        }
        if (triggerTimeMillis <= nowMillis) {
            return ValidationError.TIME_IN_PAST;
        }
        return ValidationError.NONE;
    }

    public static long buildTriggerTimeMillis(int year, int month, int dayOfMonth, int hourOfDay, int minute) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(Calendar.YEAR, year);
        calendar.set(Calendar.MONTH, month);
        calendar.set(Calendar.DAY_OF_MONTH, dayOfMonth);
        calendar.set(Calendar.HOUR_OF_DAY, hourOfDay);
        calendar.set(Calendar.MINUTE, minute);
        calendar.set(Calendar.SECOND, 0);
        calendar.set(Calendar.MILLISECOND, 0);
        return calendar.getTimeInMillis();
    }
}
