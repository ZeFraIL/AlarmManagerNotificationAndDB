# מחלקות נוספות בפרויקט

*   **`AlarmScheduler`**: תזמון וביטול התראות ב-`AlarmManager` עם `FLAG_IMMUTABLE`, בדיקת `canScheduleExactAlarms()` ושימוש ב-`setExactAndAllowWhileIdle()` או fallback ל-`setAndAllowWhileIdle()`.
*   **`NotificationHelper`**: יצירת ערוץ התראות, בדיקת הרשאת `POST_NOTIFICATIONS`, הצגת התראה עם אייקון וקטורי, `BigTextStyle`, `contentIntent`, `deleteIntent` ו-`setTimeoutAfter`.
*   **`BootReceiver`**: שחזור תזכורות עתידיות מ-SQLite לאחר הפעלה מחדש של המכשיר (`ACTION_BOOT_COMPLETED`) או מתן הרשאת התראות מדויקות.
*   **`NotificationAdapter`**: מתאם `ListAdapter` עם `DiffUtil` להצגת התזכורות המתוזמנות ואפשרות ביטולן.
*   **`NotificationItem` / `NotificationValidator` / `NotificationConstants` / `AppExecutors`**: מודל נתונים, אימות קלט, קבועים משותפים ותהליכון רקע לפעולות DB.
