# 📱 Android Application Documentation (Level 10/10)

---

## 🧾 General Information
**Project Name:**
AlarmManagerNotificationAndDB

**Author(s):**
Zeev Fraiman

**Date:**
May 2024

**Language:**
Java

**Development Environment:**
Android Studio

**Android Version (minSdk / targetSdk):**
28 / 35

---

## 🎯 Project Goal
- **Problem Solved:** The app allows users to schedule personalized notifications for a specific date and time, ensuring important tasks or reminders are not missed even if the app is closed.
- **Importance:** Reliable reminders are a core feature for personal productivity and time management.
- **Target Audience:** General Android users who need a simple tool for time-based reminders.

---

## 📌 Application Requirements
### Functional Requirements
- User can input a text message.
- User can select a specific date and time using pickers.
- Application saves scheduled notifications to a local database.
- Application triggers a system notification at the exact scheduled time.
- Notifications are automatically removed from the database after a certain period or upon dismissal.

### Non-functional Requirements
- **Performance:** Fast UI response and minimal background resource usage.
- **Usability:** Simple, intuitive interface with standard Android pickers.
- **Reliability:** Notifications trigger exactly at the set time using `AlarmManager`.

---

## 🧠 General Architecture
- **Approach:**
  - Classic Android Architecture (Activity, BroadcastReceivers, and SQLite).
- **Why this approach:**
  - Given the project size, a full MVVM would be over-engineering. This approach provides direct control over system services like `AlarmManager` and `NotificationManager`.
- **Core Components:**
  - `MainActivity`: UI and logic for scheduling.
  - `DatabaseHelper`: SQLite management.
  - `NotificationReceiver`: Handles the alarm event.
  - `NotificationDeleteReceiver`: Handles cleanup.

---

## 🧩 UML Diagram
`[MainActivity] -> [DatabaseHelper]`
`[MainActivity] -> [AlarmManager] -> [NotificationReceiver]`
`[NotificationReceiver] -> [DatabaseHelper]`
`[NotificationDeleteReceiver] -> [DatabaseHelper]`

---

## 📦 Package Structure
- **zeev.fraiman.alarmmanagernotificationanddb:** Contains all logic and UI classes.
- **Why this structure:** Keeps the project simple and readable for a single-module application.
- **Scaling:** For future growth, components can be separated into `ui`, `data`, and `receiver` packages.

---

## 🧩 Detailed Class Description
### 📌 Class: MainActivity
- **Role:** Entry point and user interface.
- **Responsibility:** Captures user input (message, date, time) and initiates the scheduling process.
- **Main Methods:**
  - `onCreate()`: Initializes UI components.
  - `setNotification()`: Saves data to DB and schedules the alarm via `AlarmManager`.
- **Interaction:** Uses `DatabaseHelper` to persist data and `AlarmManager` to register intents.

### 📌 Class: DatabaseHelper
- **Role:** Data Layer.
- **Responsibility:** Manages the SQLite database for storing notification details.
- **Methods:** `insertNotification()`, `deleteNotification()`.

### 📌 Class: NotificationReceiver
- **Role:** Background Handler.
- **Responsibility:** Triggered by `AlarmManager`. Displays the notification and schedules a delayed cleanup.

---

## 🔄 Application Workflow
1. User enters text and selects time.
2. `MainActivity` saves the record to SQLite and sets an exact alarm.
3. At the designated time, the system wakes up `NotificationReceiver`.
4. `NotificationReceiver` shows a system notification.
5. After 10 minutes (or via manual action), the notification is canceled and deleted from the DB.

---

## 🎨 UI/UX Analysis
- **Design Philosophy:** Minimalist and functional.
- **Principles Used:**
  - **Simplicity:** One screen for all actions.
  - **Logic:** Top-to-bottom flow (Message -> Date -> Time -> Action).
- **Improvements:** Add a list view to see and cancel pending notifications.

---

## ⚙️ Threading
- **Used:**
  - `Handler` (Main Looper) for delayed deletion.
- **Why:** `Handler.postDelayed` is a lightweight way to schedule a UI-related or database cleanup task after a short delay.
- **Prevention:**
  - **ANR:** Database operations are small; for larger data, moving to a background thread/Executors would be necessary.
  - **Leaks:** Short-lived receivers prevent memory leaks.

---

## 💾 Data Management
- **Storage:** Local SQLite database (`notifications.db`).
- **Why:** Persistence ensures reminders aren't lost if the device reboots (though `RECEIVE_BOOT_COMPLETED` would need to be implemented for full persistence).
- **Integrity:** Primary keys based on timestamps ensure uniqueness.

---

## 🌐 Network
- **Status:** Not used (Offline app).

---

## 🔐 Security
- **Data:** Only local notification messages.
- **Protection:** Standard Android sandbox (data is private to the app).

---

## 🧪 Testing
- **Types:** Manual functional testing.
- **Verification:** Testing alarm triggers at specific times, database insertion/deletion, and notification display.

---

## 🐞 Error Handling
- **Scenarios:** Handled missing permissions (implicitly) and notification channel requirements for Android 8.0+.
- **Reaction:** User feedback via Toasts.

---

## ⚡ Performance
- **Optimizations:** Minimal layout hierarchy.
- **Bottlenecks:** None identified for current scale.

---

## 🚀 Expansion Possibilities
- Add a list of active notifications.
- Support for recurring notifications (Daily, Weekly).
- Integration with Google Calendar.
- Support for re-scheduling after device reboot.

---

## 📊 Project Self-Assessment
| Criterion | Score (1–10) |
| :--- | :--- |
| Architecture | 8 |
| Code | 9 |
| UI/UX | 7 |
| Reliability | 10 |
| **Total Level** | **8.5** |

---

## 🏁 Conclusion
- **Success:** Reliable notification delivery.
- **Challenge:** Precise timing across different Android versions.
- **Skills Acquired:** Deep understanding of `AlarmManager`, `PendingIntent`, and local persistence.

---

## 📎 Appendices
- **Screenshots:** [Attached in repository]
- **Repository:** [GitHub Link]
