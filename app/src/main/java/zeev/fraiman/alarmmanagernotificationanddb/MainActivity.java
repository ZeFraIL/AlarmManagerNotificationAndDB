package zeev.fraiman.alarmmanagernotificationanddb;

import android.Manifest;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.text.Editable;
import android.text.TextWatcher;
import android.text.format.DateFormat;
import android.text.format.DateUtils;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.datepicker.CalendarConstraints;
import com.google.android.material.datepicker.DateValidatorPointForward;
import com.google.android.material.datepicker.MaterialDatePicker;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.google.android.material.timepicker.MaterialTimePicker;
import com.google.android.material.timepicker.TimeFormat;

import java.util.Calendar;
import java.util.List;
import java.util.TimeZone;

public class MainActivity extends AppCompatActivity {

    private static final String STATE_YEAR = "state_year";
    private static final String STATE_MONTH = "state_month";
    private static final String STATE_DAY = "state_day";
    private static final String STATE_HOUR = "state_hour";
    private static final String STATE_MINUTE = "state_minute";
    private static final int DEFAULT_OFFSET_MINUTES = 5;

    private View rootView;
    private TextInputLayout messageInputLayout;
    private TextInputEditText notificationMessageEditText;
    private MaterialButton selectDateButton;
    private MaterialButton selectTimeButton;
    private TextView emptyStateTextView;
    private RecyclerView remindersRecyclerView;
    private NotificationAdapter notificationAdapter;

    private int selectedYear;
    private int selectedMonth;
    private int selectedDay;
    private int selectedHour;
    private int selectedMinute;

    @Nullable
    private String pendingMessage;
    private long pendingTriggerTime = -1L;

    private final ActivityResultLauncher<String> notificationPermissionLauncher =
            registerForActivityResult(new ActivityResultContracts.RequestPermission(), isGranted -> {
                if (isGranted) {
                    continuePendingSchedule();
                } else {
                    clearPendingSchedule();
                    showSnackbar(getString(R.string.permission_notifications_denied));
                }
            });

    private final ActivityResultLauncher<Intent> exactAlarmSettingsLauncher =
            registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
                if (pendingMessage != null && pendingTriggerTime > 0L) {
                    String message = pendingMessage;
                    long triggerTime = pendingTriggerTime;
                    clearPendingSchedule();
                    saveAndScheduleNotification(message, triggerTime);
                }
            });

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        EdgeToEdge.enable(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        NotificationHelper.createNotificationChannel(this);

        bindViews();
        applyWindowInsets();
        restoreOrInitDateTime(savedInstanceState);
        setupListeners();
        setupRecyclerView();
        updateDateTimeButtons();
        handleNotificationTapIntent(getIntent());
    }

    @Override
    protected void onNewIntent(@NonNull Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        handleNotificationTapIntent(intent);
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadScheduledNotifications();
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt(STATE_YEAR, selectedYear);
        outState.putInt(STATE_MONTH, selectedMonth);
        outState.putInt(STATE_DAY, selectedDay);
        outState.putInt(STATE_HOUR, selectedHour);
        outState.putInt(STATE_MINUTE, selectedMinute);
    }

    private void bindViews() {
        rootView = findViewById(R.id.main);
        messageInputLayout = findViewById(R.id.messageInputLayout);
        notificationMessageEditText = findViewById(R.id.notificationMessageEditText);
        selectDateButton = findViewById(R.id.selectDateButton);
        selectTimeButton = findViewById(R.id.selectTimeButton);
        emptyStateTextView = findViewById(R.id.emptyStateTextView);
        remindersRecyclerView = findViewById(R.id.remindersRecyclerView);
    }

    private void applyWindowInsets() {
        AppBarLayout appBarLayout = findViewById(R.id.appBarLayout);
        NestedScrollView scrollView = findViewById(R.id.scrollView);

        final int appBarTop = appBarLayout.getPaddingTop();
        final int appBarLeft = appBarLayout.getPaddingLeft();
        final int appBarRight = appBarLayout.getPaddingRight();

        final int scrollLeft = scrollView.getPaddingLeft();
        final int scrollRight = scrollView.getPaddingRight();
        final int scrollBottom = scrollView.getPaddingBottom();

        ViewCompat.setOnApplyWindowInsetsListener(rootView, (v, windowInsets) -> {
            Insets systemAndCutout = windowInsets.getInsets(
                    WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout()
            );
            Insets ime = windowInsets.getInsets(WindowInsetsCompat.Type.ime());

            appBarLayout.setPadding(
                    appBarLeft + systemAndCutout.left,
                    appBarTop + systemAndCutout.top,
                    appBarRight + systemAndCutout.right,
                    appBarLayout.getPaddingBottom()
            );
            scrollView.setPadding(
                    scrollLeft + systemAndCutout.left,
                    scrollView.getPaddingTop(),
                    scrollRight + systemAndCutout.right,
                    scrollBottom + Math.max(systemAndCutout.bottom, ime.bottom)
            );
            return windowInsets;
        });
    }

    private void restoreOrInitDateTime(@Nullable Bundle savedInstanceState) {
        if (savedInstanceState != null && savedInstanceState.containsKey(STATE_YEAR)) {
            selectedYear = savedInstanceState.getInt(STATE_YEAR);
            selectedMonth = savedInstanceState.getInt(STATE_MONTH);
            selectedDay = savedInstanceState.getInt(STATE_DAY);
            selectedHour = savedInstanceState.getInt(STATE_HOUR);
            selectedMinute = savedInstanceState.getInt(STATE_MINUTE);
        } else {
            resetDateTimeToDefault();
        }
    }

    private void resetDateTimeToDefault() {
        Calendar defaultCalendar = Calendar.getInstance();
        defaultCalendar.add(Calendar.MINUTE, DEFAULT_OFFSET_MINUTES);
        selectedYear = defaultCalendar.get(Calendar.YEAR);
        selectedMonth = defaultCalendar.get(Calendar.MONTH);
        selectedDay = defaultCalendar.get(Calendar.DAY_OF_MONTH);
        selectedHour = defaultCalendar.get(Calendar.HOUR_OF_DAY);
        selectedMinute = defaultCalendar.get(Calendar.MINUTE);
    }

    private void setupListeners() {
        MaterialButton setNotificationButton = findViewById(R.id.setNotificationButton);
        setNotificationButton.setOnClickListener(v -> onScheduleButtonClicked());

        selectDateButton.setOnClickListener(v -> showDatePicker());
        selectTimeButton.setOnClickListener(v -> showTimePicker());

        notificationMessageEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                // No-op
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (messageInputLayout.getError() != null) {
                    messageInputLayout.setError(null);
                }
            }

            @Override
            public void afterTextChanged(Editable s) {
                // No-op
            }
        });
    }

    private void setupRecyclerView() {
        notificationAdapter = new NotificationAdapter(this::cancelScheduledNotification);
        remindersRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        remindersRecyclerView.setAdapter(notificationAdapter);
    }

    private void showDatePicker() {
        Calendar utcSelection = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        utcSelection.clear();
        utcSelection.set(selectedYear, selectedMonth, selectedDay);

        CalendarConstraints constraints = new CalendarConstraints.Builder()
                .setValidator(DateValidatorPointForward.now())
                .build();

        MaterialDatePicker<Long> datePicker = MaterialDatePicker.Builder.datePicker()
                .setTitleText(R.string.date_picker_title)
                .setSelection(utcSelection.getTimeInMillis())
                .setCalendarConstraints(constraints)
                .build();

        datePicker.addOnPositiveButtonClickListener(selectionUtcMillis -> {
            Calendar chosen = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
            chosen.setTimeInMillis(selectionUtcMillis);
            selectedYear = chosen.get(Calendar.YEAR);
            selectedMonth = chosen.get(Calendar.MONTH);
            selectedDay = chosen.get(Calendar.DAY_OF_MONTH);
            updateDateTimeButtons();
        });

        datePicker.show(getSupportFragmentManager(), "material_date_picker");
    }

    private void showTimePicker() {
        int clockFormat = DateFormat.is24HourFormat(this)
                ? TimeFormat.CLOCK_24H
                : TimeFormat.CLOCK_12H;

        MaterialTimePicker timePicker = new MaterialTimePicker.Builder()
                .setTimeFormat(clockFormat)
                .setHour(selectedHour)
                .setMinute(selectedMinute)
                .setTitleText(R.string.time_picker_title)
                .build();

        timePicker.addOnPositiveButtonClickListener(v -> {
            selectedHour = timePicker.getHour();
            selectedMinute = timePicker.getMinute();
            updateDateTimeButtons();
        });

        timePicker.show(getSupportFragmentManager(), "material_time_picker");
    }

    private void updateDateTimeButtons() {
        long selectedMillis = NotificationValidator.buildTriggerTimeMillis(
                selectedYear,
                selectedMonth,
                selectedDay,
                selectedHour,
                selectedMinute
        );

        String formattedDate = DateUtils.formatDateTime(
                this,
                selectedMillis,
                DateUtils.FORMAT_SHOW_DATE | DateUtils.FORMAT_ABBREV_MONTH | DateUtils.FORMAT_SHOW_YEAR
        );
        String formattedTime = DateUtils.formatDateTime(
                this,
                selectedMillis,
                DateUtils.FORMAT_SHOW_TIME
        );

        selectDateButton.setText(formattedDate);
        selectTimeButton.setText(formattedTime);
    }

    private void onScheduleButtonClicked() {
        Editable editable = notificationMessageEditText.getText();
        String rawMessage = editable != null ? editable.toString() : "";
        String message = NotificationValidator.normalizeMessage(rawMessage);

        long triggerTime = NotificationValidator.buildTriggerTimeMillis(
                selectedYear,
                selectedMonth,
                selectedDay,
                selectedHour,
                selectedMinute
        );

        NotificationValidator.ValidationError validationError =
                NotificationValidator.validate(message, triggerTime, System.currentTimeMillis());

        if (validationError == NotificationValidator.ValidationError.EMPTY_MESSAGE) {
            messageInputLayout.setError(getString(R.string.error_empty_message));
            return;
        }
        messageInputLayout.setError(null);

        if (validationError == NotificationValidator.ValidationError.TIME_IN_PAST) {
            showSnackbar(getString(R.string.error_time_in_past));
            return;
        }

        pendingMessage = message;
        pendingTriggerTime = triggerTime;

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU
                && !NotificationHelper.hasNotificationPermission(this)) {
            notificationPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS);
            return;
        }

        continuePendingSchedule();
    }

    private void continuePendingSchedule() {
        if (pendingMessage == null || pendingTriggerTime <= 0L) {
            return;
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S
                && !AlarmScheduler.canScheduleExactAlarms(this)) {
            showExactAlarmPermissionDialog();
            return;
        }

        String message = pendingMessage;
        long triggerTime = pendingTriggerTime;
        clearPendingSchedule();
        saveAndScheduleNotification(message, triggerTime);
    }

    private void showExactAlarmPermissionDialog() {
        new MaterialAlertDialogBuilder(this)
                .setTitle(R.string.exact_alarm_dialog_title)
                .setMessage(R.string.exact_alarm_dialog_message)
                .setPositiveButton(R.string.open_settings, (dialog, which) -> {
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                        Intent intent = new Intent(Settings.ACTION_REQUEST_SCHEDULE_EXACT_ALARM);
                        intent.setData(Uri.parse("package:" + getPackageName()));
                        exactAlarmSettingsLauncher.launch(intent);
                    }
                })
                .setNegativeButton(R.string.use_approximate_time, (dialog, which) -> {
                    if (pendingMessage != null && pendingTriggerTime > 0L) {
                        String message = pendingMessage;
                        long triggerTime = pendingTriggerTime;
                        clearPendingSchedule();
                        saveAndScheduleNotification(message, triggerTime);
                    }
                })
                .setOnCancelListener(dialog -> clearPendingSchedule())
                .show();
    }

    private void saveAndScheduleNotification(@NonNull String message, long triggerTime) {
        if (triggerTime <= System.currentTimeMillis()) {
            showSnackbar(getString(R.string.error_time_in_past));
            return;
        }

        AppExecutors.diskIO().execute(() -> {
            DatabaseHelper dbHelper = DatabaseHelper.getInstance(this);
            int notificationId = dbHelper.insertNotification(message, triggerTime);
            if (notificationId == NotificationConstants.INVALID_NOTIFICATION_ID) {
                AppExecutors.mainThread().execute(() ->
                        showSnackbar(getString(R.string.error_save_failed)));
                return;
            }

            NotificationItem item = new NotificationItem(notificationId, message, triggerTime);
            AlarmScheduler.ScheduleResult scheduleResult = AlarmScheduler.scheduleAlarm(this, item);
            if (scheduleResult == AlarmScheduler.ScheduleResult.FAILED) {
                dbHelper.deleteNotification(notificationId);
                AppExecutors.mainThread().execute(() ->
                        showSnackbar(getString(R.string.error_save_failed)));
                return;
            }

            List<NotificationItem> updatedItems = dbHelper.getAllNotifications();
            AppExecutors.mainThread().execute(() -> {
                if (isFinishing() || isDestroyed()) {
                    return;
                }
                notificationMessageEditText.setText("");
                resetDateTimeToDefault();
                updateDateTimeButtons();
                renderNotifications(updatedItems);

                String formattedDateTime = DateUtils.formatDateTime(
                        this,
                        triggerTime,
                        DateUtils.FORMAT_SHOW_DATE
                                | DateUtils.FORMAT_SHOW_TIME
                                | DateUtils.FORMAT_ABBREV_MONTH
                );
                int messageRes = scheduleResult == AlarmScheduler.ScheduleResult.EXACT
                        ? R.string.reminder_scheduled_exact
                        : R.string.reminder_scheduled_inexact;
                showSnackbar(getString(messageRes, formattedDateTime));
            });
        });
    }

    private void cancelScheduledNotification(@NonNull NotificationItem item) {
        AlarmScheduler.cancelAlarm(this, item.getId());
        NotificationHelper.cancelNotification(this, item.getId());

        AppExecutors.diskIO().execute(() -> {
            DatabaseHelper dbHelper = DatabaseHelper.getInstance(this);
            dbHelper.deleteNotification(item.getId());
            List<NotificationItem> updatedItems = dbHelper.getAllNotifications();
            AppExecutors.mainThread().execute(() -> {
                if (isFinishing() || isDestroyed()) {
                    return;
                }
                renderNotifications(updatedItems);
                showSnackbar(getString(R.string.reminder_cancelled));
            });
        });
    }

    private void handleNotificationTapIntent(@Nullable Intent intent) {
        if (intent == null) {
            return;
        }
        int notificationId = intent.getIntExtra(
                NotificationConstants.EXTRA_NOTIFICATION_ID,
                NotificationConstants.INVALID_NOTIFICATION_ID
        );
        if (notificationId == NotificationConstants.INVALID_NOTIFICATION_ID) {
            return;
        }

        intent.removeExtra(NotificationConstants.EXTRA_NOTIFICATION_ID);
        NotificationHelper.cancelNotification(this, notificationId);

        AppExecutors.diskIO().execute(() -> {
            DatabaseHelper dbHelper = DatabaseHelper.getInstance(this);
            dbHelper.deleteNotification(notificationId);
            List<NotificationItem> updatedItems = dbHelper.getAllNotifications();
            AppExecutors.mainThread().execute(() -> {
                if (!isFinishing() && !isDestroyed()) {
                    renderNotifications(updatedItems);
                }
            });
        });
    }

    private void loadScheduledNotifications() {
        AppExecutors.diskIO().execute(() -> {
            DatabaseHelper dbHelper = DatabaseHelper.getInstance(this);
            List<NotificationItem> items = dbHelper.getAllNotifications();
            AppExecutors.mainThread().execute(() -> {
                if (!isFinishing() && !isDestroyed()) {
                    renderNotifications(items);
                }
            });
        });
    }

    private void renderNotifications(@NonNull List<NotificationItem> items) {
        notificationAdapter.submitList(items);
        boolean isEmpty = items.isEmpty();
        emptyStateTextView.setVisibility(isEmpty ? View.VISIBLE : View.GONE);
        remindersRecyclerView.setVisibility(isEmpty ? View.GONE : View.VISIBLE);
    }

    private void clearPendingSchedule() {
        pendingMessage = null;
        pendingTriggerTime = -1L;
    }

    private void showSnackbar(@NonNull String text) {
        Snackbar.make(rootView, text, Snackbar.LENGTH_LONG).show();
    }
}
