package zeev.fraiman.alarmmanagernotificationanddb;

import org.junit.Test;

import java.util.Calendar;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;

public class NotificationValidatorTest {

    @Test
    public void normalizeMessage_trimsWhitespaceAndHandlesNull() {
        assertEquals("", NotificationValidator.normalizeMessage(null));
        assertEquals("", NotificationValidator.normalizeMessage("   \t\n  "));
        assertEquals("Buy milk", NotificationValidator.normalizeMessage("  Buy milk  "));
    }

    @Test
    public void validate_returnsEmptyMessageError_whenBlankOrNull() {
        long now = 1_000_000L;
        long future = now + 60_000L;

        assertEquals(
                NotificationValidator.ValidationError.EMPTY_MESSAGE,
                NotificationValidator.validate(null, future, now)
        );
        assertEquals(
                NotificationValidator.ValidationError.EMPTY_MESSAGE,
                NotificationValidator.validate("   ", future, now)
        );
    }

    @Test
    public void validate_returnsTimeInPastError_whenNotStrictlyInFuture() {
        long now = 1_000_000L;

        assertEquals(
                NotificationValidator.ValidationError.TIME_IN_PAST,
                NotificationValidator.validate("Meeting", now, now)
        );
        assertEquals(
                NotificationValidator.ValidationError.TIME_IN_PAST,
                NotificationValidator.validate("Meeting", now - 1_000L, now)
        );
    }

    @Test
    public void validate_returnsNone_whenValidMessageAndFutureTime() {
        long now = 1_000_000L;
        long future = now + 60_000L;

        assertEquals(
                NotificationValidator.ValidationError.NONE,
                NotificationValidator.validate("Call doctor", future, now)
        );
    }

    @Test
    public void buildTriggerTimeMillis_zeroesSecondsAndMilliseconds() {
        long millis = NotificationValidator.buildTriggerTimeMillis(2027, Calendar.MARCH, 15, 14, 30);

        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(millis);

        assertEquals(2027, calendar.get(Calendar.YEAR));
        assertEquals(Calendar.MARCH, calendar.get(Calendar.MONTH));
        assertEquals(15, calendar.get(Calendar.DAY_OF_MONTH));
        assertEquals(14, calendar.get(Calendar.HOUR_OF_DAY));
        assertEquals(30, calendar.get(Calendar.MINUTE));
        assertEquals(0, calendar.get(Calendar.SECOND));
        assertEquals(0, calendar.get(Calendar.MILLISECOND));
    }

    @Test
    public void notificationItem_equalityAndHashCode() {
        NotificationItem first = new NotificationItem(1, "Test", 12345L);
        NotificationItem same = new NotificationItem(1, "Test", 12345L);
        NotificationItem different = new NotificationItem(2, "Test", 12345L);

        assertEquals(first, same);
        assertEquals(first.hashCode(), same.hashCode());
        assertNotEquals(first, different);
    }
}
