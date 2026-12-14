# Подробное описание класса: MainActivity

---

## 1. Общая информация
*   **Имя класса:** `MainActivity`
*   **Тип:** Activity (`AppCompatActivity`)
*   **Назначение:** Главный экран приложения. Отвечает за ввод текста напоминания, выбор даты и времени через `MaterialDatePicker` и `MaterialTimePicker`, проверку разрешений (`POST_NOTIFICATIONS`, `SCHEDULE_EXACT_ALARM`), отображение списка запланированных напоминаний и их отмену.
*   **Взаимодействие:**
    *   Использует `NotificationValidator` для проверки текста и времени.
    *   Использует `DatabaseHelper` (через `AppExecutors.diskIO()`) для сохранения, чтения и удаления записей.
    *   Использует `AlarmScheduler` для постановки и отмены будильников.
    *   Использует `NotificationHelper` для создания канала уведомлений и проверки разрешения на показ уведомлений.
    *   Отображает список через `NotificationAdapter`.

---

## 2. Основные поля класса
| Имя | Тип | Назначение |
| :--- | :--- | :--- |
| `rootView` | `View` | Корневой `CoordinatorLayout` для отображения `Snackbar` и обработки `WindowInsets`. |
| `messageInputLayout` | `TextInputLayout` | Обёртка поля ввода с отображением ошибок валидации. |
| `notificationMessageEditText` | `TextInputEditText` | Поле ввода текста напоминания. |
| `selectDateButton` / `selectTimeButton` | `MaterialButton` | Кнопки выбора даты и времени с локализованным отображением выбранного значения. |
| `emptyStateTextView` | `TextView` | Заглушка, отображаемая при пустом списке напоминаний. |
| `remindersRecyclerView` / `notificationAdapter` | `RecyclerView` / `NotificationAdapter` | Список запланированных напоминаний с кнопкой отмены для каждого элемента. |
| `selectedYear`, `selectedMonth`, `selectedDay`, `selectedHour`, `selectedMinute` | `int` | Выбранные пользователем дата и время, сохраняемые в `onSaveInstanceState`. |
| `notificationPermissionLauncher` / `exactAlarmSettingsLauncher` | `ActivityResultLauncher` | Запрос разрешения `POST_NOTIFICATIONS` (Android 13+) и переход к настройкам `SCHEDULE_EXACT_ALARM` (Android 12+). |

---

## 3. Основные методы класса

### `onCreate(Bundle savedInstanceState)`
Включает `EdgeToEdge.enable(this)`, устанавливает макет `activity_main`, создаёт канал уведомлений, применяет отступы `WindowInsets` (системные панели, вырез экрана и клавиатура), восстанавливает выбранное время, настраивает слушатели и `RecyclerView`, обрабатывает переход по нажатию на уведомление.

### `onNewIntent(Intent intent)` и `handleNotificationTapIntent(Intent intent)`
Обрабатывают открытие экрана по нажатию на уведомление: отменяют уведомление и удаляют соответствующую запись из SQLite в фоновом потоке.

### `onResume()`
Обновляет список запланированных напоминаний из БД, чтобы отразить уже показанные или удалённые уведомления.

### `showDatePicker()` и `showTimePicker()`
Открывают диалоги `MaterialDatePicker` (с ограничением `DateValidatorPointForward.now()` и корректной обработкой UTC) и `MaterialTimePicker` (с учётом системного 12/24-часового формата).

### `onScheduleButtonClicked()` и `saveAndScheduleNotification(String message, long triggerTime)`
1. Проверяют сообщение и время через `NotificationValidator.validate(...)`.
2. При необходимости запрашивают `POST_NOTIFICATIONS` и предлагают включить `SCHEDULE_EXACT_ALARM` (с возможностью отката на приблизительное время).
3. В фоновом потоке (`AppExecutors.diskIO()`) вставляют запись в SQLite, планируют будильник через `AlarmScheduler.scheduleAlarm(...)`, обновляют список и показывают подтверждающий `Snackbar`.

### `cancelScheduledNotification(NotificationItem item)`
Отменяет запланированный будильник через `AlarmScheduler.cancelAlarm(...)`, скрывает уведомление (если показано), удаляет запись из БД в фоне и обновляет список.

---

## 4. Упрощенное объяснение
`MainActivity` — это современный секретарь с календарём и списком задач. Вы диктуете ему напоминание, выбираете дату и время, а он проверяет, чтобы всё было заполнено корректно, спрашивает нужные разрешения у системы, записывает задачу в журнал (`DatabaseHelper`), ставит будильник (`AlarmScheduler`) и сразу показывает её в списке на экране, где её можно в любой момент отменить.
