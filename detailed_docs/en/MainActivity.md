# Detailed Class Description: MainActivity

---

## 1. General Information
*   **Class Name:** `MainActivity`
*   **Type:** Activity
*   **Purpose:** This is the main screen of the application. It is responsible for user interaction: entering the message text, selecting the date and time, and starting the notification creation process.
*   **Interaction:** 
    *   Uses `DatabaseHelper` to save data to the database.
    *   Interacts with the system via `AlarmManager` to schedule tasks.
    *   Creates an `Intent` to communicate with `NotificationReceiver`.

---

## 2. Variables (Class Fields)
| Name | Type | Purpose | Usage |
| :--- | :--- | :--- | :--- |
| `setNotificationButton` | `Button` | Button to confirm notification creation. | In `onCreate` to set click listener. |
| `notificationMessageEditText` | `EditText` | Text field for entering the message. | In `setNotification` to get text. |
| `datePicker` | `DatePicker` | UI element for date selection. | In `setNotification` to get day, month, year. |
| `timePicker` | `TimePicker` | UI element for time selection. | In `setNotification` to get hours and minutes. |

---

## 3. Class Methods

### Method Name: `onCreate`
*   **Type:** `protected`
*   **Return Value:** `void`
*   **Parameters:** `Bundle savedInstanceState`
*   **Logic:** 
    1. Calls `super.onCreate`.
    2. Sets layout via `setContentView`.
    3. Links variables to UI elements using `findViewById`.
    4. Sets an `OnClickListener` for the button.
*   **When called:** Automatically by the system when the app starts.

### Method Name: `setNotification`
*   **Type:** `private`
*   **Return Value:** `void`
*   **Logic:**
    1. Reads text from `EditText`.
    2. Extracts values from `DatePicker` and `TimePicker`.
    3. Uses `Calendar` to convert time to milliseconds.
    4. Saves to database via `DatabaseHelper`.
    5. Sets a system alarm using `AlarmManager`.
*   **When called:** When the "Set notification" button is clicked.

---

## 8. Simplified Explanation
**In simple words:**
`MainActivity` is like a secretary. You give them a note and tell them when to remind you. The secretary writes it in a logbook (`DatabaseHelper`) and sets an alarm on the phone (`AlarmManager`). When the alarm rings, the task is performed.
