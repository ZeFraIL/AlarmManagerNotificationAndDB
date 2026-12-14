# 📱 Android Application Documentation

---

## 🧾 General Information
**Project Name:**
AlarmManagerNotificationAndDB

**Author:**
Zeev Fraiman

**Language:**
Java (Java 11)

**IDE:**
Android Studio

**Android SDK (minSdk / targetSdk):**
28 / 35

---

## 🎯 Project Goal
- **Problem solved:** Allows users to schedule personal reminders for an exact date and time, view and cancel scheduled reminders, and reliably receive notifications even across device reboots.
- **Target audience:** Android 9–15 users looking for a simple, offline-first reminder scheduler.

---

## 📌 Requirements
### Functional Requirements
- Reminder message input with validation (non-empty text, strictly future timestamp).
- Material 3 date and time selection (`MaterialDatePicker` and `MaterialTimePicker`) respecting the system 12h/24h clock setting.
- Persistent storage in local SQLite (`notifications.db`, v2) and a live `RecyclerView` list of scheduled reminders with per-item cancellation.
- Runtime `POST_NOTIFICATIONS` permission request (Android 13+) and `SCHEDULE_EXACT_ALARM` permission handling (Android 12–15) with graceful fallback to approximate alarms.
- Exact delivery via `setExactAndAllowWhileIdle`, tap-to-open navigation, and automatic 10-minute expiration (`setTimeoutAfter` + `setDeleteIntent`) or swipe-to-dismiss database cleanup.
- Automatic rescheduling after device reboot (`BootReceiver`).

### Non-Functional Requirements
- **Performance:** All SQLite operations execute off the main thread (`AppExecutors.diskIO()` and `BroadcastReceiver.goAsync()`).
- **Usability:** Material 3 Light/Dark themes, Android 15 Edge-to-Edge `WindowInsets` handling (system bars, cutouts, IME), EN/RU localization.
- **Security:** Internal `BroadcastReceiver` components use `android:exported="false"`, and all `PendingIntent` instances use `FLAG_IMMUTABLE`.

---

## 🧠 Architecture Overview
- `MainActivity`: Reminder creation & list UI, permissions, Edge-to-Edge insets, Material pickers.
- `NotificationAdapter` / `NotificationItem`: `ListAdapter` with `DiffUtil` and immutable model.
- `NotificationValidator`: Input normalization and validation.
- `DatabaseHelper`: Thread-safe singleton `SQLiteOpenHelper` (v2, `INTEGER PRIMARY KEY AUTOINCREMENT`, transactional v1 → v2 migration).
- `AlarmScheduler`: Centralized `AlarmManager` scheduling (`setExactAndAllowWhileIdle` / `setAndAllowWhileIdle`) and cancellation.
- `NotificationHelper`: Channel setup, `POST_NOTIFICATIONS` checks, vector small icon, `BigTextStyle`, `contentIntent`, `deleteIntent`, `setTimeoutAfter`.
- `NotificationReceiver`: Handles alarm triggers and displays notifications.
- `NotificationDeleteReceiver`: Cleans up dismissed/expired notifications from SQLite asynchronously.
- `BootReceiver`: Restores future alarms after `ACTION_BOOT_COMPLETED` and exact alarm permission grants.
- `AppExecutors` / `NotificationConstants`: Background executor and shared constants.

---

## 🔄 Workflow
1. User enters a message and picks a date and time in `MainActivity`.
2. `NotificationValidator` validates the input; `POST_NOTIFICATIONS` and `SCHEDULE_EXACT_ALARM` are checked/requested if needed.
3. On `AppExecutors.diskIO()`, `DatabaseHelper` inserts the reminder and `AlarmScheduler` schedules an immutable `PendingIntent`.
4. At trigger time, `AlarmManager` invokes `NotificationReceiver` → `NotificationHelper.showNotification(...)`.
5. When tapped (`MainActivity`), swiped away, or expired after 10 minutes (`NotificationDeleteReceiver`), the SQLite record is removed.
6. After reboot, `BootReceiver` deletes expired rows and reschedules all future alarms.

---

## 🧪 Testing
- **Unit tests:** `NotificationValidatorTest` (message trimming, blank/past validation, zeroed seconds/ms, `NotificationItem` equality).
- **Instrumented tests:** `DatabaseHelperInstrumentedTest` (insert/delete by ID, future query and expired cleanup).
- **Verification:** `:app:assembleDebug`, `:app:testDebugUnitTest`, `:app:lintDebug`.

---

## 📚 Detailed Class Documentation
See [`detailed_docs/en/`](../detailed_docs/en/).
