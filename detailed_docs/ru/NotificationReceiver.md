# Подробное описание класса: NotificationReceiver

---

## 1. Общая информация
*   **Имя класса:** `NotificationReceiver`
*   **Тип:** `BroadcastReceiver` (`android:exported="false"`)
*   **Назначение:** Получает сигнал от `AlarmManager` в назначенное время и передаёт отображение уведомления в `NotificationHelper`.
*   **Взаимодействие:** Запускается `AlarmManager`, делегирует показ уведомления классу `NotificationHelper`.

---

## 2. Методы класса

### `onReceive(Context context, Intent intent)`
1. Проверяет `context` и `intent` на `null`.
2. Извлекает `EXTRA_NOTIFICATION_ID` и проверяет, что ID валидный.
3. Извлекает текст `EXTRA_MESSAGE`.
4. Вызывает `NotificationHelper.showNotification(context, notificationId, message)`.
5. Автоматическое удаление через 10 минут обеспечивается системным `setTimeoutAfter(...)` и `setDeleteIntent(...)` (без ненадёжного `Handler.postDelayed`).

---

## 3. Упрощенное объяснение
`NotificationReceiver` — это дежурный, которого будит система точно в назначенную минуту. Он проверяет данные и сразу просит `NotificationHelper` вывести уведомление на экран.
