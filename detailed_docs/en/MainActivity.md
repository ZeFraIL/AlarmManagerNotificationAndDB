# Detailed Class Description: MainActivity

---

## 1. General Information
*   **Class Name:** `MainActivity`
*   **Type:** Activity (`AppCompatActivity`)
*   **Purpose:** Main screen of the application. Handles reminder message input, date/time selection via `MaterialDatePicker` and `MaterialTimePicker`, runtime permission flows (`POST_NOTIFICATIONS`, `SCHEDULE_EXACT_ALARM`), Edge-to-Edge layout insets, and displaying/cancelling scheduled reminders.
*   **Interactions:**
    *   Uses `NotificationValidator` for message and time validation.
    *   Uses `DatabaseHelper` on `AppExecutors.diskIO()` to store, read, and delete reminders.
    *   Uses `AlarmScheduler` to schedule and cancel alarms.
    *   Uses `NotificationHelper` for channel initialization and permission checks.
    *   Displays scheduled items with `NotificationAdapter`.

---

## 2. Key Methods
*   `onCreate(Bundle)`: Enables `EdgeToEdge`, sets up `WindowInsets` (system bars, cutouts, IME), restores saved date/time state, initializes `RecyclerView`, and handles notification-tap intents.
*   `onNewIntent(Intent)` / `handleNotificationTapIntent(Intent)`: Cleans up the delivered notification from SQLite when the user taps it.
*   `onResume()`: Reloads scheduled reminders from SQLite.
*   `showDatePicker()` / `showTimePicker()`: Opens `MaterialDatePicker` (with `DateValidatorPointForward.now()` and UTC conversion) and `MaterialTimePicker` (respecting 12h/24h system setting).
*   `onScheduleButtonClicked()` / `saveAndScheduleNotification(...)`: Validates input, requests required permissions (with graceful exact-alarm fallback dialog), inserts into SQLite on a background thread, schedules via `AlarmScheduler`, and updates the UI with a `Snackbar`.
*   `cancelScheduledNotification(NotificationItem)`: Cancels the pending alarm and notification and deletes the record from SQLite.

---

## 3. Simplified Explanation
`MainActivity` is a modern assistant with a calendar and a task list. You enter a reminder and pick a date and time; it validates the input, requests system permissions when needed, records the task in `DatabaseHelper`, schedules an alarm via `AlarmScheduler`, and shows the upcoming reminder in a list where you can cancel it anytime.
