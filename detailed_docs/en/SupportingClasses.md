# Supporting Classes

*   **`NotificationItem`**: Immutable model (`id`, `message`, `triggerTime`) with `equals()` and `hashCode()`.
*   **`NotificationValidator`**: Trims text, validates non-empty message and future trigger time, and constructs zero-second timestamps.
*   **`NotificationConstants`**: Shared constants for channel ID, intent extras, invalid ID sentinel, and 10-minute notification timeout.
*   **`AppExecutors`**: Single-threaded `diskIO()` executor for SQLite operations and `mainThread()` executor for UI updates.
