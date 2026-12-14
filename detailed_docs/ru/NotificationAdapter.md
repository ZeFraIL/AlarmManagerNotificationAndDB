# Подробное описание класса: NotificationAdapter

---

## 1. Общая информация
*   **Имя класса:** `NotificationAdapter`
*   **Тип:** `ListAdapter<NotificationItem, NotificationAdapter.ViewHolder>`
*   **Назначение:** Отображает список запланированных напоминаний в `RecyclerView` с плавными обновлениями через `DiffUtil`, локализованным форматированием даты и времени (`DateUtils.formatDateTime`) и кнопкой отмены напоминания.
