# Detailed Class Description: NotificationDeleteReceiver

---

## 1. General Information
*   **Class Name:** `NotificationDeleteReceiver`
*   **Type:** `BroadcastReceiver` (`android:exported="false"`)
*   **Purpose:** Invoked via the notification's `deleteIntent` when the user dismisses the notification or when the 10-minute system timeout expires. Cancels the notification and deletes the record from SQLite off the main thread.

---

## 2. Key Methods
*   `onReceive(Context, Intent)`: Validates `EXTRA_NOTIFICATION_ID`, cancels the notification through `NotificationHelper`, and uses `goAsync()` with `AppExecutors.diskIO()` to delete the database row safely.
