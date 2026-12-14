# Detailed Class Description: DatabaseHelper

---

## 1. General Information
*   **Class Name:** `DatabaseHelper`
*   **Type:** `SQLiteOpenHelper` (thread-safe singleton)
*   **Purpose:** Manages the local SQLite database (`notifications.db`, version `2`), including table creation, v1-to-v2 schema migration, insertion, querying, and deletion of reminders.

---

## 2. Schema (`mNotifications`)
| Column | SQL Type | Purpose |
| :--- | :--- | :--- |
| `ID` | `INTEGER PRIMARY KEY AUTOINCREMENT` | Unique integer identifier matching SQLite `rowid`. |
| `mMessage` | `TEXT NOT NULL` | Reminder text. |
| `mTime` | `INTEGER NOT NULL` | Trigger time in epoch milliseconds. |

---

## 3. Key Methods
*   `getInstance(Context)`: Returns the singleton instance backed by `ApplicationContext`.
*   `onUpgrade(SQLiteDatabase, int, int)`: Migrates v1 (`TEXT PRIMARY KEY`) to v2 (`INTEGER PRIMARY KEY AUTOINCREMENT`) inside a transaction without losing rows.
*   `insertNotification(String, long)`: Inserts a reminder and returns its integer `ID` (or `INVALID_NOTIFICATION_ID` on failure).
*   `deleteNotification(int)`: Deletes a reminder by its integer `ID`.
*   `deleteNotificationsBefore(long)`: Cleans up expired reminders.
*   `getAllNotifications()` / `getFutureNotifications(long)`: Queries reminders ordered by `mTime ASC`.
