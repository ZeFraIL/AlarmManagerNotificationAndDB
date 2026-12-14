# Detailed Class Description: AlarmScheduler

---

## 1. General Information
*   **Class Name:** `AlarmScheduler`
*   **Type:** Final utility class
*   **Purpose:** Centralizes `AlarmManager` scheduling and cancellation for Android 12–15 compliance.

---

## 2. Key Methods
*   `canScheduleExactAlarms(Context)`: Checks `AlarmManager.canScheduleExactAlarms()` on API 31+.
*   `scheduleAlarm(Context, NotificationItem)`: Builds an immutable `PendingIntent` (`FLAG_UPDATE_CURRENT | FLAG_IMMUTABLE`) and calls `setExactAndAllowWhileIdle(...)` when permitted, or falls back gracefully to `setAndAllowWhileIdle(...)`.
*   `cancelAlarm(Context, int)`: Cancels any existing `PendingIntent` (`FLAG_NO_CREATE | FLAG_IMMUTABLE`).
