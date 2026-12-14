# Подробное описание класса: BootReceiver

---

## 1. Общая информация
*   **Имя класса:** `BootReceiver`
*   **Тип:** `BroadcastReceiver` (`android:exported="false"`)
*   **Назначение:** Восстанавливает запланированные будильники после перезагрузки устройства (`ACTION_BOOT_COMPLETED`) или после выдачи пользователем разрешения на точные будильники (`ACTION_SCHEDULE_EXACT_ALARM_PERMISSION_STATE_CHANGED`).

---

## 2. Логика работы
Использует `goAsync()` и `AppExecutors.diskIO()`: удаляет просроченные записи из `DatabaseHelper`, получает все будущие напоминания и заново регистрирует их через `AlarmScheduler.scheduleAlarm(...)`.
