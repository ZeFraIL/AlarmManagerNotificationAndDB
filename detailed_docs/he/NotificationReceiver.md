# תיאור מפורט של המחלקה: NotificationReceiver

---

## 1. מידע כללי
*   **שם המחלקה:** `NotificationReceiver`
*   **סוג:** `BroadcastReceiver` (`android:exported="false"`)
*   **תפקיד:** מופעל על ידי `AlarmManager` בזמן המתוזמן ומעביר את בניית והצגת ההתראה ל-`NotificationHelper`. ההסרה האוטומטית לאחר 10 דקות מתבצעת בצורה אמינה באמצעות `setTimeoutAfter(...)` ו-`setDeleteIntent(...)`.
