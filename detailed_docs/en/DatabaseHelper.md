# Detailed Class Description: DatabaseHelper

---

## 1. General Information
*   **Class Name:** `DatabaseHelper`
*   **Type:** Normal Class (extends `SQLiteOpenHelper`)
*   **Purpose:** This class manages the SQLite database. It creates the database, handles tables, and allows adding and deleting notification records.
*   **Interaction:** Called by `MainActivity` to save new notifications and by receivers to delete them.

---

## 2. Variables (Class Fields)
| Name | Type | Purpose | Usage |
| :--- | :--- | :--- | :--- |
| `DATABASE_NAME` | `String` | Name of the DB file. | Constructor. |
| `TABLE_NAME` | `String` | Name of the table. | SQL queries. |
| `COLUMN_MESSAGE` | `String` | Column for message text. | Data storage. |

---

## 3. Class Methods

### Method Name: `onCreate`
*   **Logic:** Executes `CREATE TABLE` SQL command to set up the storage structure.

---

## 8. Simplified Explanation
**In simple words:**
`DatabaseHelper` is like a librarian. They know exactly where each piece of information is stored in the bookshelf (the table). When you bring a new book (notification), they put it on the shelf.
