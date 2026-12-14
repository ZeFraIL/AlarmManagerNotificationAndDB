# 📱 תיעוד אפליקציית Android

---

## 🧾 מידע כללי
**שם הפרויקט:**
AlarmManagerNotificationAndDB

**מחבר:**
זאב פריימן (Zeev Fraiman)

**שפה:**
Java (Java 11)

**סביבת פיתוח:**
Android Studio

**גרסאות Android (minSdk / targetSdk):**
28 / 35

---

## 🎯 מטרת הפרויקט
אפליקציה מקומית לתזמון תזכורות לתאריך ושעה מדויקים, צפייה ברשימת תזכורות מתוזמנות, ביטולן, קבלת התראות מערכת אמינות ושחזור אוטומטי של התזכורות לאחר הפעלה מחדש של המכשיר.

---

## 📌 יכולות עיקריות
- הזנת הודעה עם אימות קלט (`NotificationValidator`) — טקסט לא ריק וזמן עתידי בלבד.
- בחירת תאריך ושעה באמצעות `MaterialDatePicker` ו-`MaterialTimePicker` עם התאמה לפורמט 12/24 שעות.
- שמירה במסד נתונים מקומי SQLite (`notifications.db`, גרסה `2`, `INTEGER PRIMARY KEY AUTOINCREMENT`) עם מיגרציה בטוחה מגרסה 1.
- הצגת רשימת תזכורות מתוזמנות ב-`RecyclerView` (`NotificationAdapter` + `DiffUtil`) ואפשרות ביטול בלחיצה.
- טיפול מלא בהרשאות Android 12–15: `POST_NOTIFICATIONS` ו-`SCHEDULE_EXACT_ALARM` עם fallback בטוח ל-`setAndAllowWhileIdle`.
- הסרה אוטומטית של ההתראה והרשומה ב-DB לאחר 10 דקות (`setTimeoutAfter` + `setDeleteIntent`) או בעת החלקה/לחיצה.
- שחזור אוטומטי של התזכורות לאחר הפעלה מחדש (`BootReceiver`).

---

## 🧠 ארכיטקטורה ואבטחה
- **רכיבים עיקריים:** `MainActivity`, `DatabaseHelper`, `AlarmScheduler`, `NotificationHelper`, `NotificationReceiver`, `NotificationDeleteReceiver`, `BootReceiver`, `NotificationAdapter`, `NotificationValidator`, `NotificationItem`, `AppExecutors`, `NotificationConstants`.
- **ריבוי תהליכונים:** כל פעולות SQLite מתבצעות מחוץ לתהליכון הראשי (`AppExecutors.diskIO()` ו-`goAsync()`).
- **עיצוב Material 3:** ערכות נושא Light/Dark, תמיכה ב-Edge-to-Edge (`WindowInsets`), אייקונים וקטוריים ולוקליזציה (EN/RU).
- **אבטחה:** כל ה-`BroadcastReceiver` מוגדרים עם `android:exported="false"`, וכל ה-`PendingIntent` משתמשים ב-`FLAG_IMMUTABLE`.

---

## 🧪 בדיקות
- **בדיקות יחידה:** `NotificationValidatorTest`.
- **בדיקות אינסטרומנטליות:** `DatabaseHelperInstrumentedTest`.

---

## 📚 תיעוד מפורט של המחלקות
ראו תיקיית [`detailed_docs/he/`](../detailed_docs/he/).
