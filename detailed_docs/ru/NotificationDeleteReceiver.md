# Подробное описание класса: NotificationDeleteReceiver

---

## 1. Общая информация
*   **Имя класса:** `NotificationDeleteReceiver`
*   **Тип:** `BroadcastReceiver` (`android:exported="false"`)
*   **Назначение:** Срабатывает как `deleteIntent` уведомления (когда пользователь смахивает уведомление или истекает 10-минутный системный таймаут `setTimeoutAfter`), отменяет уведомление и удаляет запись из базы данных.
*   **Взаимодействие:** Вызывается системой Android, использует `NotificationHelper`, `AppExecutors.diskIO()` и `DatabaseHelper`.

---

## 2. Методы класса

### `onReceive(Context context, Intent intent)`
1. Проверяет `context`, `intent` и валидность `EXTRA_NOTIFICATION_ID`.
2. Вызывает `NotificationHelper.cancelNotification(context, notificationId)`.
3. Использует `goAsync()` и `AppExecutors.diskIO()`, чтобы безопасно удалить запись из SQLite в фоновом потоке, завершая работу через `pendingResult.finish()` в блоке `finally`.

---

## 3. Упрощенное объяснение
`NotificationDeleteReceiver` — это автоматический уборщик. Как только вы смахнули уведомление или прошло 10 минут, он аккуратно стирает соответствующую запись из базы данных в фоне, не тормозя телефон.
