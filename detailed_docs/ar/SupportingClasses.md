# الفئات المساندة في المشروع

*   **`AlarmScheduler`**: جدولة وإلغاء التنبيهات عبر `AlarmManager` باستخدام `FLAG_IMMUTABLE` والتحقق من `canScheduleExactAlarms()` مع التراجع الآمن إلى `setAndAllowWhileIdle()`.
*   **`NotificationHelper`**: إنشاء قناة الإشعارات، والتحقق من إذن `POST_NOTIFICATIONS`، وبناء الإشعارات بأيقونة متجهة و`BigTextStyle` و`contentIntent` و`deleteIntent` و`setTimeoutAfter`.
*   **`BootReceiver`**: إعادة جدولة التذكيرات المستقبلية بعد إعادة تشغيل الجهاز (`ACTION_BOOT_COMPLETED`) أو عند منح إذن التنبيهات الدقيقة.
*   **`NotificationAdapter`**: محوّل `ListAdapter` مع `DiffUtil` لعرض قائمة التذكيرات المجدولة وإلغائها.
*   **`NotificationItem` / `NotificationValidator` / `NotificationConstants` / `AppExecutors`**: نموذج البيانات، والتحقق من المدخلات، والثوابت المشتركة، ومنفّذ الخلفية لعمليات SQLite.
