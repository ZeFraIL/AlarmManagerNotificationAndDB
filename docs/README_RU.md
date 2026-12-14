# 📱 Документация Android-приложения

---

## 🧾 Общая информация
**Название проекта:**
AlarmManagerNotificationAndDB

**Автор(ы):**
Зеев Фрайман (Zeev Fraiman)

**Язык:**
Java (Java 11)

**Среда разработки:**
Android Studio

**Версия Android (minSdk / targetSdk):**
28 / 35

---

## 🎯 Цель проекта
- **Какую задачу решает приложение:** Позволяет пользователю планировать персональные напоминания на точную дату и время, просматривать список активных напоминаний, отменять их и гарантированно получать системные уведомления (включая восстановление после перезагрузки устройства).
- **Целевая аудитория:** Пользователи Android 9–15, которым нужен простой и надёжный локальный планировщик напоминаний без облачных зависимостей.

---

## 📌 Требования к приложению
### Функциональные требования
- Ввод текста напоминания с валидацией (непустой текст, время строго в будущем).
- Выбор даты и времени через диалоги Material 3 (`MaterialDatePicker` и `MaterialTimePicker`) с учётом системного 12/24-часового формата.
- Сохранение напоминаний в локальную БД SQLite (`notifications.db`, v2) и отображение списка запланированных задач в `RecyclerView` с возможностью отмены.
- Запрос runtime-разрешения `POST_NOTIFICATIONS` (Android 13+) и обработка разрешения `SCHEDULE_EXACT_ALARM` (Android 12–15) с безопасным откатом на приблизительное время.
- Срабатывание уведомления в назначенное время (`setExactAndAllowWhileIdle`), переход в приложение по нажатию и автоматическое удаление уведомления и записи в БД через 10 минут (`setTimeoutAfter` + `setDeleteIntent`) или при смахивании.
- Автоматическое восстановление запланированных будильников после перезагрузки устройства (`BootReceiver`).

### Нефункциональные требования
- **Производительность:** Все операции с SQLite выполняются вне главного потока (`AppExecutors.diskIO()` и `BroadcastReceiver.goAsync()`).
- **Удобство использования:** Адаптивный интерфейс Material 3 (Light/Dark), Edge-to-Edge с обработкой `WindowInsets` (системные панели, вырез экрана, клавиатура), локализация EN/RU.
- **Безопасность:** Все внутренние `BroadcastReceiver` защищены атрибутом `android:exported="false"`, все `PendingIntent` используют `FLAG_IMMUTABLE`.

---

## 🧠 Общая архитектура
- **Основные компоненты системы:**
  - `MainActivity`: Экран создания и управления напоминаниями, разрешения, Edge-to-Edge, `MaterialDatePicker` / `MaterialTimePicker`, `RecyclerView`.
  - `NotificationAdapter` / `NotificationItem`: Адаптер `ListAdapter` с `DiffUtil` и модель данных.
  - `NotificationValidator`: Валидация сообщения и времени.
  - `DatabaseHelper`: Потокобезопасный синглтон `SQLiteOpenHelper` (v2, `INTEGER PRIMARY KEY AUTOINCREMENT`, транзакционная миграция v1 → v2).
  - `AlarmScheduler`: Централизованное планирование (`setExactAndAllowWhileIdle` / `setAndAllowWhileIdle`) и отмена будильников.
  - `NotificationHelper`: Канал уведомлений, проверка `POST_NOTIFICATIONS`, векторная иконка, `BigTextStyle`, `contentIntent`, `deleteIntent`, `setTimeoutAfter`.
  - `NotificationReceiver`: Обработка сигнала от `AlarmManager`.
  - `NotificationDeleteReceiver`: Удаление уведомления и записи в БД при смахивании или таймауте.
  - `BootReceiver`: Восстановление будущих будильников после перезагрузки и при выдаче разрешения на точные будильники.
  - `AppExecutors` / `NotificationConstants`: Фоновый исполнитель БД и общие константы.

---

## 🔄 Схема работы приложения
1. Пользователь вводит текст и выбирает дату и время в `MainActivity`.
2. `NotificationValidator` проверяет корректность ввода; при необходимости запрашиваются `POST_NOTIFICATIONS` и `SCHEDULE_EXACT_ALARM`.
3. В фоновом потоке (`AppExecutors.diskIO()`) `DatabaseHelper` сохраняет запись и возвращает её `ID`, а `AlarmScheduler` регистрирует будильник с `FLAG_IMMUTABLE`.
4. В назначенное время `AlarmManager` запускает `NotificationReceiver`, который через `NotificationHelper` показывает уведомление.
5. При нажатии на уведомление (`MainActivity`), смахивании или истечении 10-минутного таймаута (`NotificationDeleteReceiver`) запись удаляется из SQLite.
6. После перезагрузки устройства `BootReceiver` очищает просроченные записи и перерегистрирует все будущие будильники.

---

## 🎨 UI/UX дизайн
- Тема Material 3 (`Theme.Material3.DayNight.NoActionBar`) с настроенными светлой и тёмной палитрами.
- `CoordinatorLayout` + `MaterialToolbar` + `NestedScrollView` — экран корректно прокручивается на любых диагоналях и при повороте экрана.
- Карточка создания напоминания (`MaterialCardView`, `TextInputLayout` с отображением ошибок, кнопки даты и времени) + список запланированных напоминаний с кнопкой отмены.
- Все строки вынесены в `res/values/strings.xml` и `res/values-ru/strings.xml`, все иконки — векторные (`VectorDrawable`).

---

## ⚙️ Работа с потоками и данными
- **Потоки:** `AppExecutors.diskIO()` для чтения/записи/удаления в SQLite, `AppExecutors.mainThread()` для обновления UI, `goAsync()` в `NotificationDeleteReceiver` и `BootReceiver`.
- **Данные:** Локальная БД SQLite `notifications.db` (версия 2, таблица `mNotifications`: `ID INTEGER PRIMARY KEY AUTOINCREMENT`, `mMessage TEXT NOT NULL`, `mTime INTEGER NOT NULL`).

---

## 🔐 Безопасность
- Все `BroadcastReceiver` объявлены с `android:exported="false"`.
- Все `PendingIntent` создаются с `PendingIntent.FLAG_IMMUTABLE`.
- Сеть не используется — данные хранятся исключительно локально в песочнице приложения.

---

## 🧪 Тестирование
- **Юнит-тесты:** `NotificationValidatorTest` (нормализация текста, пустое сообщение, время в прошлом, валидные данные, обнуление секунд/мс, равенство `NotificationItem`).
- **Инструментальные тесты:** `DatabaseHelperInstrumentedTest` (вставка и точное удаление по `ID`, фильтрация будущих и очистка прошлых записей).
- **Статический анализ:** Проверка через `:app:lintDebug` и `:app:testDebugUnitTest`.

---

## 📚 Подробная документация классов
См. каталог [`detailed_docs/ru/`](../detailed_docs/ru/).
