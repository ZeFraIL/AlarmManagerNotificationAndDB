# Вспомогательные классы проекта

*   **`NotificationItem`**: Неизменяемая модель напоминания (`id`, `message`, `triggerTime`) с реализованными `equals()` и `hashCode()` для `DiffUtil` и тестов.
*   **`NotificationValidator`**: Нормализация текста (`normalizeMessage`), валидация непустого текста и времени в будущем (`validate`), формирование timestamp с обнулёнными секундами и миллисекундами (`buildTriggerTimeMillis`).
*   **`NotificationConstants`**: Единый набор констант для ID канала, ключей `Intent` (`EXTRA_NOTIFICATION_ID`, `EXTRA_MESSAGE`), `INVALID_NOTIFICATION_ID` и таймаута `NOTIFICATION_TIMEOUT_MS` (10 минут).
*   **`AppExecutors`**: Общий однопоточный `ExecutorService` (`diskIO()`) для операций с SQLite вне главного потока и исполнитель главного потока (`mainThread()`).
