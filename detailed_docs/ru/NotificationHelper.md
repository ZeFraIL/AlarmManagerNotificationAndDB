# Подробное описание класса: NotificationHelper

---

## 1. Общая информация
*   **Имя класса:** `NotificationHelper`
*   **Тип:** Утилитарный класс (`final`)
*   **Назначение:** Управление каналом уведомлений, проверка runtime-разрешения `POST_NOTIFICATIONS`, построение и отмена системных уведомлений.

---

## 2. Методы класса
*   `createNotificationChannel(Context)`: Создаёт канал с высоким приоритетом (`IMPORTANCE_HIGH`) и локализованными именем и описанием.
*   `hasNotificationPermission(Context)`: Проверяет `Manifest.permission.POST_NOTIFICATIONS` на Android 13+ (API 33+).
*   `showNotification(Context, int notificationId, String rawMessage)`: Строит уведомление с векторной иконкой `R.drawable.ic_notification`, `BigTextStyle`, `setContentIntent` (открытие `MainActivity`), `setDeleteIntent` (`NotificationDeleteReceiver`) и системным автоудалением через 10 минут (`setTimeoutAfter`).
*   `cancelNotification(Context, int notificationId)`: Безопасно скрывает уведомление из шторки.
