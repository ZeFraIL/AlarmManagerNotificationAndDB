# وصف تفصيلي للفئة: NotificationReceiver

---

## 1. معلومات عامة
*   **اسم الفئة:** `NotificationReceiver`
*   **النوع:** `BroadcastReceiver` (`android:exported="false"`)
*   **الغرض:** يستقبل إشارة `AlarmManager` في الوقت المحدد ويفوّض عرض الإشعار إلى `NotificationHelper`. يتم الحذف التلقائي بعد 10 دقائق بشكل موثوق عبر النظام باستخدام `setTimeoutAfter(...)` و`setDeleteIntent(...)`.
