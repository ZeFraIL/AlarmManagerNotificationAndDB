# Detailed Class Description: NotificationAdapter

---

## 1. General Information
*   **Class Name:** `NotificationAdapter`
*   **Type:** `ListAdapter<NotificationItem, NotificationAdapter.ViewHolder>`
*   **Purpose:** Binds scheduled `NotificationItem` records to `item_notification.xml` in `RecyclerView` with `DiffUtil` updates, localized `DateUtils.formatDateTime` formatting, and per-item cancellation buttons.
