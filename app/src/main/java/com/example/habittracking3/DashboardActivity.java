package com.example.habittracking3;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class DashboardActivity extends AppCompatActivity {

    private DatabaseHelper dbHelper;
    private RecyclerView rvHabits;
    private DashboardAdapter adapter;
    private TextView tvTotalHabits, tvCompletedToday, tvCurrentStreak, tvWeeklyProgress;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        dbHelper = new DatabaseHelper(this);
        initUI();
        loadDashboardData();
    }

    private void initUI() {
        Toolbar toolbar = findViewById(R.id.toolbarDashboard);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        tvTotalHabits = findViewById(R.id.tvTotalHabitsCount);
        tvCompletedToday = findViewById(R.id.tvCompletedTodayCount);
        tvCurrentStreak = findViewById(R.id.tvCurrentStreakCount);
        tvWeeklyProgress = findViewById(R.id.tvWeeklyProgressPercent);

        rvHabits = findViewById(R.id.rvDashboardHabits);
        rvHabits.setLayoutManager(new LinearLayoutManager(this));
    }

    private void loadDashboardData() {
        List<Habit> habitList = dbHelper.getAllHabits();
        
        // 1. Total Habits
        tvTotalHabits.setText(String.valueOf(habitList.size()));

        // 2. Completed Today
        int completedToday = 0;
        for (Habit habit : habitList) {
            if (habit.isCompleted()) {
                completedToday++;
            }
        }
        tvCompletedToday.setText(String.valueOf(completedToday));

        // 3. Current/Max Streak
        tvCurrentStreak.setText(String.valueOf(dbHelper.getMaxStreak()));

        // 4. Weekly Progress
        int totalTarget = 0;
        int totalCompleted = 0;
        for (Habit habit : habitList) {
            totalTarget += habit.getTargetGoal();
            totalCompleted += habit.getCompletedCount();
        }
        
        int weeklyProgress = 0;
        if (totalTarget > 0) {
            weeklyProgress = (totalCompleted * 100) / totalTarget;
        }
        tvWeeklyProgress.setText(weeklyProgress + "%");

        // Load RecyclerView
        if (adapter == null) {
            adapter = new DashboardAdapter(habitList);
            rvHabits.setAdapter(adapter);
        } else {
            adapter.updateList(habitList);
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        getOnBackPressedDispatcher().onBackPressed();
        return true;
    }
}
