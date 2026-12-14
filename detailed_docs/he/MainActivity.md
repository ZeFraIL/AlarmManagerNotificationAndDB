# תיאור מפורט של המחלקה: MainActivity

---

## 1. מידע כללי
*   **שם המחלקה:** `MainActivity`
*   **סוג:** Activity (`AppCompatActivity`)
*   **תפקיד:** המסך הראשי של האפליקציה. אחראי על הזנת טקסט התזכורת, בחירת תאריך ושעה באמצעות `MaterialDatePicker` ו-`MaterialTimePicker`, בקשת הרשאות (`POST_NOTIFICATIONS`, `SCHEDULE_EXACT_ALARM`), תמיכה ב-Edge-to-Edge והצגה או ביטול של תזכורות מתוזמנות.
*   **אינטראקציה:** משתמש ב-`NotificationValidator`, `DatabaseHelper` (דרך `AppExecutors.diskIO()`), `AlarmScheduler`, `NotificationHelper` ו-`NotificationAdapter`.

---

## 2. מתודות עיקריות
*   `onCreate(Bundle)`: מפעיל `EdgeToEdge`, מגדיר `WindowInsets`, משחזר את התאריך והשעה שנבחרו, מאתחל את ה-`RecyclerView` ומטפל בפתיחה מלחיצה על התראה.
*   `showDatePicker()` / `showTimePicker()`: פותחים דיאלוגים של Material 3 עם התאמה לפורמט 12/24 שעות וחסימת תאריכי עבר.
*   `onScheduleButtonClicked()` / `saveAndScheduleNotification(...)`: מאמתים קלט, מבקשים הרשאות, שומרים ב-SQLite ברקע, מתזמנים דרך `AlarmScheduler` ומציגים אישור ב-`Snackbar`.
*   `cancelScheduledNotification(NotificationItem)`: מבטל את ההתראה ב-`AlarmManager`, מסיר אותה מהמסך ומוחק אותה מ-SQLite.
