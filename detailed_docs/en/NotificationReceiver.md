# Detailed Class Description: NotificationReceiver

---

## 1. General Information
*   **Class Name:** `NotificationReceiver`
*   **Type:** `BroadcastReceiver` (`android:exported="false"`)
*   **Purpose:** Triggered by `AlarmManager` at the scheduled time and delegates notification creation and display to `NotificationHelper`.

---

## 2. Key Methods
*   `onReceive(Context, Intent)`: Validates `context`, `intent`, and `EXTRA_NOTIFICATION_ID`, then calls `NotificationHelper.showNotification(...)`. Automatic 10-minute expiration is handled reliably by the system via `setTimeoutAfter(...)` and `setDeleteIntent(...)`.
