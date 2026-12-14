# وصف تفصيلي للفئة: DatabaseHelper

---

## 1. معلومات عامة
*   **اسم الفئة:** `DatabaseHelper`
*   **النوع:** `SQLiteOpenHelper` (نمط Singleton آمن للخيوط المتعددة)
*   **الغرض:** إدارة قاعدة بيانات SQLite المحلية `notifications.db` (الإصدار `2`)، بما في ذلك الترقية الآمنة من الإصدار 1 إلى 2 (`ID INTEGER PRIMARY KEY AUTOINCREMENT`)، والإدراج والقراءة والتصفية والحذف.

---

## 2. الوظائف الرئيسية
*   `getInstance(Context)`: تعيد النسخة الوحيدة المرتبطة بـ `ApplicationContext`.
*   `insertNotification(String, long)`: تضيف تذكيراً وتعيد معرفه الرقمي الصحيح.
*   `deleteNotification(int)` / `deleteNotificationsBefore(long)`: تحذف سجل التذكير بالمعرف أو تنظف التذكيرات المنتهية.
*   `getAllNotifications()` / `getFutureNotifications(long)`: تسترجع التذكيرات مرتبة حسب الوقت.
