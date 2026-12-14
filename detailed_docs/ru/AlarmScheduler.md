# Подробное описание класса: AlarmScheduler

---

## 1. Общая информация
*   **Имя класса:** `AlarmScheduler`
*   **Тип:** Утилитарный класс (`final`)
*   **Назначение:** Централизованное планирование и отмена будильников через `AlarmManager` с учётом ограничений Android 12–15.

---

## 2. Методы класса
*   `canScheduleExactAlarms(Context)`: На Android 12+ (API 31+) проверяет `alarmManager.canScheduleExactAlarms()`, на более ранних версиях возвращает `true`.
*   `scheduleAlarm(Context, NotificationItem)`: Создаёт `PendingIntent` с флагами `FLAG_UPDATE_CURRENT | FLAG_IMMUTABLE`. Если разрешение на точные будильники выдано, вызывает `setExactAndAllowWhileIdle(...)` и возвращает `ScheduleResult.EXACT`; иначе безопасно переключается на `setAndAllowWhileIdle(...)` и возвращает `ScheduleResult.INEXACT_FALLBACK`.
*   `cancelAlarm(Context, int notificationId)`: Находит существующий `PendingIntent` (`FLAG_NO_CREATE | FLAG_IMMUTABLE`) и отменяет будильник в `AlarmManager`.
