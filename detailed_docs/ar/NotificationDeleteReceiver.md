# وصف تفصيلي للفئة: NotificationDeleteReceiver

---

## 1. معلومات عامة
*   **اسم الفئة:** `NotificationDeleteReceiver`
*   **النوع:** `BroadcastReceiver` (`android:exported="false"`)
*   **الغرض:** يعمل عبر `deleteIntent` عند مسح الإشعار أو انتهاء مهلة 10 دقائق، فيلغي الإشعار ويحذف السجل من قاعدة البيانات في الخلفية باستخدام `goAsync()` و`AppExecutors.diskIO()`.
