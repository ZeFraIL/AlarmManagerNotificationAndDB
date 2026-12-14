package zeev.fraiman.alarmmanagernotificationanddb;

import androidx.annotation.NonNull;

import java.util.Objects;

public final class NotificationItem {

    private final int id;
    @NonNull
    private final String message;
    private final long triggerTime;

    public NotificationItem(int id, @NonNull String message, long triggerTime) {
        this.id = id;
        this.message = message;
        this.triggerTime = triggerTime;
    }

    public int getId() {
        return id;
    }

    @NonNull
    public String getMessage() {
        return message;
    }

    public long getTriggerTime() {
        return triggerTime;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof NotificationItem)) return false;
        NotificationItem that = (NotificationItem) o;
        return id == that.id
                && triggerTime == that.triggerTime
                && message.equals(that.message);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, message, triggerTime);
    }
}
