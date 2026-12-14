# תיאור מפורט של המחלקה: NotificationDeleteReceiver

---

## 1. מידע כללי
*   **שם המחלקה:** `NotificationDeleteReceiver`
*   **סוג:** `BroadcastReceiver` (`android:exported="false"`)
*   **תפקיד:** מופעל דרך `deleteIntent` בעת החלקת ההתראה או בתום 10 דקות, מבטל את ההתראה ומוחק את הרשומה ממסד הנתונים ברקע באמצעות `goAsync()` ו-`AppExecutors.diskIO()`.
