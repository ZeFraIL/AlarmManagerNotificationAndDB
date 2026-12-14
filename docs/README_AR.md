# 📱 توثيق تطبيق أندرويد

---

## 🧾 معلومات عامة
**اسم المشروع:**
AlarmManagerNotificationAndDB

**المؤلف:**
زئيف فرايمان (Zeev Fraiman)

**اللغة:**
Java (Java 11)

**بيئة التطوير:**
Android Studio

**إصدارات أندرويد (minSdk / targetSdk):**
28 / 35

---

## 🎯 هدف المشروع
تطبيق محلي لجدولة التذكيرات في تاريخ ووقت محددين، وعرض قائمة التذكيرات المجدولة وإلغائها، وتلقي إشعارات موثوقة مع استعادة تلقائية للتنبيهات بعد إعادة تشغيل الجهاز.

---

## 📌 المزايا الرئيسية
- إدخال نص التذكير مع التحقق من صحة المدخلات (`NotificationValidator`) — نص غير فارغ ووقت مستقبلي فقط.
- اختيار التاريخ والوقت عبر `MaterialDatePicker` و`MaterialTimePicker` مع دعم تنسيق 12/24 ساعة.
- تخزين محلي في قاعدة بيانات SQLite (`notifications.db`، الإصدار `2`، `INTEGER PRIMARY KEY AUTOINCREMENT`) مع ترقية آمنة من الإصدار 1.
- عرض التذكيرات المجدولة في `RecyclerView` (`NotificationAdapter` + `DiffUtil`) مع إمكانية الإلغاء.
- معالجة كاملة لأذونات Android 12–15: `POST_NOTIFICATIONS` و`SCHEDULE_EXACT_ALARM` مع تراجع آمن إلى `setAndAllowWhileIdle`.
- إزالة تلقائية للإشعار والسجل من قاعدة البيانات بعد 10 دقائق (`setTimeoutAfter` + `setDeleteIntent`) أو عند المسح أو النقر.
- استعادة التذكيرات المستقبلية تلقائياً بعد إعادة تشغيل الجهاز (`BootReceiver`).

---

## 🧠 البنية والأمان
- **المكونات الأساسية:** `MainActivity`، `DatabaseHelper`، `AlarmScheduler`، `NotificationHelper`، `NotificationReceiver`، `NotificationDeleteReceiver`، `BootReceiver`، `NotificationAdapter`، `NotificationValidator`، `NotificationItem`، `AppExecutors`، `NotificationConstants`.
- **المعالجة في الخلفية:** جميع عمليات SQLite تعمل خارج الخيط الرئيسي عبر `AppExecutors.diskIO()` و`goAsync()`.
- **تصميم Material 3:** الوضع الفاتح والداكن، دعم Edge-to-Edge (`WindowInsets`)، أيقونات متجهة، ودعم اللغتين EN/RU.
- **الأمان:** جميع مستقبلات البث مضبوطة على `android:exported="false"`، وجميع `PendingIntent` تستخدم `FLAG_IMMUTABLE`.

---

## 🧪 الاختبارات
- **اختبارات الوحدة:** `NotificationValidatorTest`.
- **الاختبارات الآلية لقاعدة البيانات:** `DatabaseHelperInstrumentedTest`.

---

## 📚 التوثيق التفصيلي للفئات
راجع مجلد [`detailed_docs/ar/`](../detailed_docs/ar/).
