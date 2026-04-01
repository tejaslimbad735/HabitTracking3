package com.example.habittracking3;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.app.TimePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private HabitAdapter adapter;
    private DatabaseHelper dbHelper;

    private TextView textViewQuote, textViewTip, textViewLevelName, textViewLevelProgress;
    private ProgressBar progressBarLevel;
    private LinearLayout layoutBadges;

    private final String[] quotes = {
            "The secret of your future is hidden in your daily routine.",
            "It does not matter how slowly you go as long as you do not stop.",
            "Success is the sum of small efforts, repeated day in and day out.",
            "Habits are the compound interest of self-improvement.",
            "Don't wish it were easier, wish you were better."
    };

    private final String[] tips = {
            "Start small: It's easier to stick to a 5-minute habit than a 1-hour one.",
            "Consistency is key: Try to perform your habit at the same time every day.",
            "Habit stacking: Attach a new habit to an existing one (e.g., after I brush my teeth, I will meditate).",
            "Environment matters: Design your space to make good habits easy and bad habits hard.",
            "Don't break the chain: Try to get a streak going to build momentum."
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dbHelper = new DatabaseHelper(this);
        initUI();
        loadSmartFeatures();
        loadHabits();
    }

    private void initUI() {
        recyclerView = findViewById(R.id.recyclerViewHabits);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        textViewQuote = findViewById(R.id.textViewQuote);
        textViewTip = findViewById(R.id.textViewTip);
        textViewLevelName = findViewById(R.id.textViewLevelName);
        textViewLevelProgress = findViewById(R.id.textViewLevelProgress);
        progressBarLevel = findViewById(R.id.progressBarLevel);
        layoutBadges = findViewById(R.id.layoutBadges);

        ImageView ivSuggestions = findViewById(R.id.ivSuggestionsIcon);
        ivSuggestions.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SuggestionsActivity.class);
            startActivity(intent);
        });

        ImageView ivDarkMode = findViewById(R.id.ivDarkModeIcon);
        ivDarkMode.setOnClickListener(v -> {
            int currentMode = AppCompatDelegate.getDefaultNightMode();
            if (currentMode == AppCompatDelegate.MODE_NIGHT_YES) {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
                Toast.makeText(this, getString(R.string.light_mode_enabled), Toast.LENGTH_SHORT).show();
            } else {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
                Toast.makeText(this, getString(R.string.dark_mode_enabled), Toast.LENGTH_SHORT).show();
            }
        });

        ImageView ivDashboard = findViewById(R.id.ivDashboardIcon);
        ivDashboard.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, DashboardActivity.class);
            startActivity(intent);
        });

        FloatingActionButton fab = findViewById(R.id.fabAddHabit);
        fab.setOnClickListener(v -> showAddHabitDialog());
    }

    private void loadSmartFeatures() {
        // Load random quote and tip
        Random random = new Random();
        textViewQuote.setText(getString(R.string.quote_format, quotes[random.nextInt(quotes.length)]));
        textViewTip.setText(tips[random.nextInt(tips.length)]);

        updateLevelAndBadges();
    }

    private void updateLevelAndBadges() {
        int totalCompletions = dbHelper.getTotalCompletions();
        int maxStreak;
        maxStreak = dbHelper.getMaxStreak();

        // Level Logic
        String levelName;
        int nextLevelThreshold;
        int currentLevelBase;

        if (totalCompletions < 5) {
            levelName = getString(R.string.level_beginner);
            nextLevelThreshold = 5;
            currentLevelBase = 0;
        } else if (totalCompletions < 20) {
            levelName = getString(R.string.level_consistent);
            nextLevelThreshold = 20;
            currentLevelBase = 5;
        } else if (totalCompletions < 50) {
            levelName = getString(R.string.level_advanced);
            nextLevelThreshold = 50;
            currentLevelBase = 20;
        } else {
            levelName = getString(R.string.level_master);
            nextLevelThreshold = 100; // Arbitrary next goal
            currentLevelBase = 50;
        }

        textViewLevelName.setText(levelName);
        progressBarLevel.setMax(nextLevelThreshold - currentLevelBase);
        progressBarLevel.setProgress(totalCompletions - currentLevelBase);
        textViewLevelProgress.setText(getString(R.string.level_progress_format, totalCompletions, nextLevelThreshold));

        // Badges Logic
        layoutBadges.removeAllViews();
        if (maxStreak >= 7) addBadge(getString(R.string.badge_bronze), android.R.drawable.star_on);
        if (maxStreak >= 30) addBadge(getString(R.string.badge_silver), android.R.drawable.star_big_on);
        if (maxStreak >= 100) addBadge(getString(R.string.badge_gold), android.R.drawable.btn_star_big_on);
        
        if (layoutBadges.getChildCount() == 0) {
            TextView noBadge = new TextView(this);
            noBadge.setText(getString(R.string.keep_going_badges));
            layoutBadges.addView(noBadge);
        }
    }

    private void addBadge(String name, int iconRes) {
        LinearLayout badgeView = new LinearLayout(this);
        badgeView.setOrientation(LinearLayout.VERTICAL);
        badgeView.setPadding(16, 0, 16, 0);
        badgeView.setGravity(android.view.Gravity.CENTER);

        ImageView icon = new ImageView(this);
        icon.setImageResource(iconRes);
        icon.setLayoutParams(new LinearLayout.LayoutParams(100, 100));

        TextView label = new TextView(this);
        label.setText(name);
        label.setTextSize(10);
        label.setGravity(android.view.Gravity.CENTER);

        badgeView.addView(icon);
        badgeView.addView(label);
        layoutBadges.addView(badgeView);
    }

    private void loadHabits() {
        List<Habit> habitList = dbHelper.getAllHabits();
        if (adapter == null) {
            adapter = new HabitAdapter(habitList, this::openHabitDetails, this::showOptionsDialog, this::updateHabitStatus, this::openHabitNotes);
            recyclerView.setAdapter(adapter);
        } else {
            adapter.updateList(habitList);
        }
    }

    private void openHabitDetails(Habit habit) {
        Intent intent = new Intent(this, HabitDetailsActivity.class);
        intent.putExtra("HABIT_ID", habit.getId());
        intent.putExtra("HABIT_NAME", habit.getName());
        startActivity(intent);
    }

    private void openHabitNotes(Habit habit) {
        Intent intent = new Intent(this, NotesActivity.class);
        intent.putExtra("HABIT_ID", habit.getId());
        intent.putExtra("HABIT_NAME", habit.getName());
        startActivity(intent);
    }

    private void updateHabitStatus(Habit habit, boolean isCompleted) {
        dbHelper.updateHabitStatus(habit.getId(), isCompleted);
        loadHabits();
        updateLevelAndBadges();
    }

    private void showOptionsDialog(Habit habit) {
        String[] options = {getString(R.string.edit_habit), getString(R.string.delete_habit), getString(R.string.cancel)};
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(getString(R.string.habit_options));
        builder.setItems(options, (dialog, which) -> {
            switch (which) {
                case 0: // Rename/Edit
                    showEditHabitDialog(habit);
                    break;
                case 1: // Delete
                    showDeleteConfirmationDialog(habit);
                    break;
                case 2: // Cancel
                    dialog.dismiss();
                    break;
            }
        });
        builder.show();
    }

    private void showEditHabitDialog(Habit habit) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(getString(R.string.edit_habit));

        View view = LayoutInflater.from(this).inflate(R.layout.dialog_edit_habit, null);
        EditText input = view.findViewById(R.id.editTextHabitName);
        EditText notesInput = view.findViewById(R.id.editTextHabitNotes);
        TextView tvReminder = view.findViewById(R.id.textViewReminderTime);
        ImageView ivSetReminder = view.findViewById(R.id.imageViewSetReminder);

        input.setText(habit.getName());
        notesInput.setText(habit.getNotes());
        if (habit.getReminderTime() != null && !habit.getReminderTime().isEmpty()) {
            tvReminder.setText(getString(R.string.reminder_format, habit.getReminderTime()));
        } else {
            tvReminder.setText(getString(R.string.no_reminder));
        }

        final String[] selectedTime = {habit.getReminderTime()};

        ivSetReminder.setOnClickListener(v -> {
            Calendar currentTime = Calendar.getInstance();
            int hour = currentTime.get(Calendar.HOUR_OF_DAY);
            int minute = currentTime.get(Calendar.MINUTE);
            TimePickerDialog mTimePicker;
            mTimePicker = new TimePickerDialog(MainActivity.this, (timePicker, selectedHour, selectedMinute) -> {
                selectedTime[0] = String.format(Locale.getDefault(), "%02d:%02d", selectedHour, selectedMinute);
                tvReminder.setText(getString(R.string.reminder_format, selectedTime[0]));
            }, hour, minute, true);
            mTimePicker.setTitle("Select Reminder Time");
            mTimePicker.show();
        });

        builder.setView(view);

        builder.setPositiveButton(getString(R.string.update), (dialog, which) -> {
            String newName = input.getText().toString().trim();
            String newNotes = notesInput.getText().toString().trim();
            if (!newName.isEmpty()) {
                dbHelper.updateHabit(habit.getId(), newName, newNotes);
                dbHelper.updateReminder(habit.getId(), selectedTime[0]);
                
                if (selectedTime[0] != null && !selectedTime[0].isEmpty()) {
                    scheduleNotification(habit.getId(), newName, selectedTime[0]);
                } else {
                    cancelNotification(habit.getId());
                }
                
                loadHabits();
                Toast.makeText(this, getString(R.string.habit_updated), Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, getString(R.string.name_empty_error), Toast.LENGTH_SHORT).show();
            }
        });
        builder.setNegativeButton(getString(R.string.cancel), (dialog, which) -> dialog.cancel());

        builder.show();
    }

    private void showDeleteConfirmationDialog(Habit habit) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(getString(R.string.delete_habit));
        builder.setMessage(getString(R.string.delete_confirmation, habit.getName()));
        builder.setPositiveButton(getString(R.string.delete_habit), (dialog, which) -> {
            cancelNotification(habit.getId());
            dbHelper.deleteHabit(habit.getId());
            loadHabits();
            updateLevelAndBadges();
            Toast.makeText(this, getString(R.string.habit_deleted), Toast.LENGTH_SHORT).show();
        });
        builder.setNegativeButton(getString(R.string.cancel), (dialog, which) -> dialog.dismiss());
        builder.show();
    }

    private void showAddHabitDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(getString(R.string.add_new_habit));

        View view = LayoutInflater.from(this).inflate(R.layout.dialog_edit_habit, null);
        EditText input = view.findViewById(R.id.editTextHabitName);
        EditText notesInput = view.findViewById(R.id.editTextHabitNotes);
        TextView tvReminder = view.findViewById(R.id.textViewReminderTime);
        ImageView ivSetReminder = view.findViewById(R.id.imageViewSetReminder);

        final String[] selectedTime = {""};

        ivSetReminder.setOnClickListener(v -> {
            Calendar currentTime = Calendar.getInstance();
            int hour = currentTime.get(Calendar.HOUR_OF_DAY);
            int minute = currentTime.get(Calendar.MINUTE);
            TimePickerDialog mTimePicker;
            mTimePicker = new TimePickerDialog(MainActivity.this, (timePicker, selectedHour, selectedMinute) -> {
                selectedTime[0] = String.format(Locale.getDefault(), "%02d:%02d", selectedHour, selectedMinute);
                tvReminder.setText(getString(R.string.reminder_format, selectedTime[0]));
            }, hour, minute, true);
            mTimePicker.setTitle("Select Reminder Time");
            mTimePicker.show();
        });

        builder.setView(view);

        builder.setPositiveButton(getString(R.string.add), (dialog, which) -> {
            String name = input.getText().toString().trim();
            String notes = notesInput.getText().toString().trim();
            if (!name.isEmpty()) {
                long id = dbHelper.addHabit(name, selectedTime[0], notes);
                if (selectedTime[0] != null && !selectedTime[0].isEmpty()) {
                    scheduleNotification((int)id, name, selectedTime[0]);
                }
                loadHabits();
            } else {
                Toast.makeText(this, getString(R.string.name_empty_error), Toast.LENGTH_SHORT).show();
            }
        });
        builder.setNegativeButton(getString(R.string.cancel), (dialog, which) -> dialog.cancel());

        builder.show();
    }

    private void scheduleNotification(int id, String name, String time) {
        String[] timeParts = time.split(":");
        int hour = Integer.parseInt(timeParts[0]);
        int minute = Integer.parseInt(timeParts[1]);

        Calendar calendar = Calendar.getInstance();
        calendar.set(Calendar.HOUR_OF_DAY, hour);
        calendar.set(Calendar.MINUTE, minute);
        calendar.set(Calendar.SECOND, 0);

        if (calendar.before(Calendar.getInstance())) {
            calendar.add(Calendar.DATE, 1);
        }

        Intent intent = new Intent(this, ReminderBroadcast.class);
        intent.putExtra("HABIT_NAME", name);
        intent.putExtra("HABIT_ID", id);
        
        PendingIntent pendingIntent = PendingIntent.getBroadcast(this, id, intent, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
        AlarmManager alarmManager = (AlarmManager) getSystemService(ALARM_SERVICE);

        if (alarmManager != null) {
            alarmManager.setRepeating(AlarmManager.RTC_WAKEUP, calendar.getTimeInMillis(), AlarmManager.INTERVAL_DAY, pendingIntent);
        }
    }

    private void cancelNotification(int id) {
        Intent intent = new Intent(this, ReminderBroadcast.class);
        PendingIntent pendingIntent = PendingIntent.getBroadcast(this, id, intent, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
        AlarmManager alarmManager = (AlarmManager) getSystemService(ALARM_SERVICE);
        if (alarmManager != null) {
            alarmManager.cancel(pendingIntent);
        }
    }
}
