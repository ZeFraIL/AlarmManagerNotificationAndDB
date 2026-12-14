# وصف تفصيلي للفئة: MainActivity

---

## 1. معلومات عامة
*   **اسم الفئة:** `MainActivity`
*   **النوع:** Activity (`AppCompatActivity`)
*   **الغرض:** الشاشة الرئيسية للتطبيق. تدير إدخال نص التذكير، واختيار التاريخ والوقت عبر `MaterialDatePicker` و`MaterialTimePicker`، وطلب الأذونات (`POST_NOTIFICATIONS`, `SCHEDULE_EXACT_ALARM`)، ودعم Edge-to-Edge، وعرض التذكيرات المجدولة وإلغائها.
*   **التفاعل:** تستخدم `NotificationValidator` و`DatabaseHelper` (عبر `AppExecutors.diskIO()`) و`AlarmScheduler` و`NotificationHelper` و`NotificationAdapter`.

---

## 2. الوظائف الرئيسية
*   `onCreate(Bundle)`: تفعل `EdgeToEdge` وتضبط `WindowInsets` وتستعيد التاريخ والوقت وتهيئ `RecyclerView` وتعالج فتح التطبيق من الإشعار.
*   `showDatePicker()` / `showTimePicker()`: تفتح منتقي التاريخ والوقت بنمط Material 3 مع دعم تنسيق 12/24 ساعة ومنع التواريخ الماضية.
*   `onScheduleButtonClicked()` / `saveAndScheduleNotification(...)`: تتحقق من المدخلات وتطلب الأذونات وتحفظ في SQLite في الخلفية وتجدول التنبيه عبر `AlarmScheduler`.
*   `cancelScheduledNotification(NotificationItem)`: تلغي التنبيه والإشعار وتحذف السجل من قاعدة البيانات.
