package zeev.fraiman.alarmmanagernotificationanddb;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.TimePicker;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Calendar;

public class MainActivity extends AppCompatActivity {

    private Button setNotificationButton;
    private EditText notificationMessageEditText;
    private DatePicker datePicker;
    private TimePicker timePicker;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        setNotificationButton = findViewById(R.id.setNotificationButton);
        notificationMessageEditText = findViewById(R.id.notificationMessageEditText);
        datePicker = findViewById(R.id.datePicker);
        timePicker = findViewById(R.id.timePicker);

        setNotificationButton.setOnClickListener(v -> setNotification());
    }

    private void setNotification() {
        String message = notificationMessageEditText.getText().toString();

        int day = datePicker.getDayOfMonth();
        int month = datePicker.getMonth();
        int year = datePicker.getYear();
        int hour = timePicker.getCurrentHour();
        int minute = timePicker.getCurrentMinute();

        Calendar calendar = Calendar.getInstance();
        calendar.set(year, month, day, hour, minute, 0);
        long triggerTime = calendar.getTimeInMillis();

        DatabaseHelper dbHelper = new DatabaseHelper(this);
        int notificationId = dbHelper.insertNotification(message, triggerTime);

        Toast.makeText(this,
                "The message has been placed in the queue.",
                Toast.LENGTH_LONG).show();

        // AlarmManager for notifications
        Intent intent = new Intent(this, NotificationReceiver.class);
        intent.putExtra("notification_id", notificationId);
        intent.putExtra("message", message);

        PendingIntent pendingIntent = PendingIntent.getBroadcast(this,
                notificationId, intent, PendingIntent.FLAG_UPDATE_CURRENT);

        AlarmManager alarmManager = (AlarmManager) getSystemService(Context.ALARM_SERVICE);
        alarmManager.setExact(AlarmManager.RTC_WAKEUP, triggerTime, pendingIntent);
    }
}
