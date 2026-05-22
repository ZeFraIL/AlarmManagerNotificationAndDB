# Detailed Class Description: NotificationReceiver

---

## 1. General Information
*   **Class Name:** `NotificationReceiver`
*   **Type:** BroadcastReceiver
*   **Purpose:** This class is a "listener". it waits for a signal from the system that it's time for an alarm. Once triggered, it displays a notification to the user.
*   **Interaction:** Receives signals from `AlarmManager` and uses `NotificationManager` to show push notifications.

---

## 3. Class Methods

### Method Name: `onReceive`
*   **Logic:**
    1. Extracts message data from the intent.
    2. Creates a `NotificationChannel` (required for Android 8.0+).
    3. Builds and displays the notification.
    4. Starts a `Handler` to delete the notification after 10 minutes.

---

## 8. Simplified Explanation
**In simple words:**
`NotificationReceiver` is like a sentry. He sleeps until the alarm rings. When it rings, he wakes up, writes your message on the bulletin board (the screen), and erases it after a while.
