# Подробное описание класса: DatabaseHelper

---

## 1. Общая информация
*   **Имя класса:** `DatabaseHelper`
*   **Тип:** Наследник `SQLiteOpenHelper` (потокобезопасный синглтон)
*   **Назначение:** Управляет локальной базой данных SQLite (`notifications.db`, версия `2`), включая создание таблицы, миграцию со схемы v1 на v2, добавление, чтение и удаление напоминаний.
*   **Взаимодействие:** Используется из `MainActivity`, `NotificationDeleteReceiver` и `BootReceiver` в фоновом потоке `AppExecutors.diskIO()`.

---

## 2. Схема таблицы (`mNotifications`)
| Колонка | SQL-тип | Назначение |
| :--- | :--- | :--- |
| `ID` | `INTEGER PRIMARY KEY AUTOINCREMENT` | Уникальный целочисленный идентификатор (совпадает с `rowid`). |
| `mMessage` | `TEXT NOT NULL` | Текст напоминания. |
| `mTime` | `INTEGER NOT NULL` | Время срабатывания в миллисекундах (epoch millis). |

---

## 3. Основные методы класса
*   `getInstance(Context context)`: Возвращает единственный экземпляр `DatabaseHelper`, привязанный к `ApplicationContext`.
*   `onCreate(SQLiteDatabase db)`: Создаёт таблицу `mNotifications`.
*   `onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion)`: Выполняет транзакционную миграцию с версии `1` (`ID TEXT PRIMARY KEY`) на версию `2` (`ID INTEGER PRIMARY KEY AUTOINCREMENT`) с сохранением существующих записей.
*   `insertNotification(String message, long time)`: Вставляет запись и возвращает её `int` ID (или `NotificationConstants.INVALID_NOTIFICATION_ID` при ошибке).
*   `deleteNotification(int id)`: Удаляет запись по целочисленному `ID` и возвращает `true`, если строка была удалена.
*   `deleteNotificationsBefore(long timeMillis)`: Удаляет просроченные записи (используется при восстановлении после перезагрузки).
*   `getAllNotifications()`: Возвращает все записи, отсортированные по `mTime ASC`.
*   `getFutureNotifications(long currentTimeMillis)`: Возвращает только будущие напоминания для перерегистрации будильников в `BootReceiver`.

---

## 4. Упрощенное объяснение
`DatabaseHelper` — это аккуратный библиотекарь. Каждой новой задаче он присваивает собственный порядковый номер (`AUTOINCREMENT`), чтобы позже её можно было безошибочно найти, показать в списке, восстановить после перезагрузки телефона или удалить.
