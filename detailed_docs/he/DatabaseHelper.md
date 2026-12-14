# תיאור מפורט של המחלקה: DatabaseHelper

---

## 1. מידע כללי
*   **שם המחלקה:** `DatabaseHelper`
*   **סוג:** `SQLiteOpenHelper` (Singleton בטוח לריבוי תהליכונים)
*   **תפקיד:** ניהול מסד הנתונים המקומי `notifications.db` (גרסה `2`), כולל מיגרציה מגרסה 1 לגרסה 2 (`ID INTEGER PRIMARY KEY AUTOINCREMENT`), הוספה, קריאה, סינון ומחיקה של תזכורות.

---

## 2. מתודות עיקריות
*   `getInstance(Context)`: מחזירה מופע יחיד המבוסס על `ApplicationContext`.
*   `insertNotification(String, long)`: מוסיפה רשומה ומחזירה את המזהה המספרי שלה.
*   `deleteNotification(int)` / `deleteNotificationsBefore(long)`: מוחקות תזכורת לפי מזהה או מנקות תזכורות שפג תוקפן.
*   `getAllNotifications()` / `getFutureNotifications(long)`: מחזירות רשימת תזכורות ממוינות לפי זמן.
