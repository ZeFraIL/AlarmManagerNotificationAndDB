# Detailed Class Description: BootReceiver

---

## 1. General Information
*   **Class Name:** `BootReceiver`
*   **Type:** `BroadcastReceiver` (`android:exported="false"`)
*   **Purpose:** Restores scheduled alarms after device reboot (`ACTION_BOOT_COMPLETED`) and reschedules alarms when exact alarm permission is granted (`ACTION_SCHEDULE_EXACT_ALARM_PERMISSION_STATE_CHANGED`), using `goAsync()` and `AppExecutors.diskIO()`.
