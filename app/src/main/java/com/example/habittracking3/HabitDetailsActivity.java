package com.example.habittracking3;

import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Locale;
import java.util.Map;

public class HabitDetailsActivity extends AppCompatActivity {

    private TextView monthYearText;
    private RecyclerView calendarRecyclerView;
    private Calendar selectedDate;
    private DatabaseHelper dbHelper;
    private int habitId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_habit_details);

        dbHelper = new DatabaseHelper(this);
        habitId = getIntent().getIntExtra("HABIT_ID", -1);
        String habitName = getIntent().getStringExtra("HABIT_NAME");

        initWidgets();
        selectedDate = Calendar.getInstance();
        setMonthView();

        Toolbar toolbar = findViewById(R.id.toolbarDetails);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Habit Progress");
        }
        toolbar.setNavigationOnClickListener(v -> getOnBackPressedDispatcher().onBackPressed());

        TextView textViewName = findViewById(R.id.textViewDetailHabitName);
        textViewName.setText(habitName);

        ImageButton prevBtn = findViewById(R.id.buttonPrevMonth);
        ImageButton nextBtn = findViewById(R.id.buttonNextMonth);

        prevBtn.setOnClickListener(v -> {
            selectedDate.add(Calendar.MONTH, -1);
            setMonthView();
        });

        nextBtn.setOnClickListener(v -> {
            selectedDate.add(Calendar.MONTH, 1);
            setMonthView();
        });
    }

    private void initWidgets() {
        calendarRecyclerView = findViewById(R.id.recyclerViewCalendar);
        monthYearText = findViewById(R.id.textViewMonthYear);
    }

    private void setMonthView() {
        monthYearText.setText(monthYearFromDate(selectedDate));
        ArrayList<String> daysInMonth = daysInMonthArray(selectedDate);

        Map<String, Integer> history = dbHelper.getHistoryForHabit(habitId);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM", Locale.getDefault());
        String yearMonth = sdf.format(selectedDate.getTime());

        CalendarAdapter calendarAdapter = new CalendarAdapter(daysInMonth, history, yearMonth);
        RecyclerView.LayoutManager layoutManager = new GridLayoutManager(getApplicationContext(), 7);
        calendarRecyclerView.setLayoutManager(layoutManager);
        calendarRecyclerView.setAdapter(calendarAdapter);
    }

    private ArrayList<String> daysInMonthArray(Calendar date) {
        ArrayList<String> daysInMonthArray = new ArrayList<>();
        Calendar calendar = (Calendar) date.clone();
        calendar.set(Calendar.DAY_OF_MONTH, 1);
        int daysInMonth = calendar.getActualMaximum(Calendar.DAY_OF_MONTH);
        int dayOfWeek = calendar.get(Calendar.DAY_OF_WEEK); // Sunday = 1, Monday = 2, ...

        // Adjust for Sunday being first column (index 0)
        int offset = dayOfWeek - 1;

        for (int i = 1; i <= 42; i++) {
            if (i <= offset || i > daysInMonth + offset) {
                daysInMonthArray.add("");
            } else {
                daysInMonthArray.add(String.valueOf(i - offset));
            }
        }
        return daysInMonthArray;
    }

    private String monthYearFromDate(Calendar date) {
        SimpleDateFormat sdf = new SimpleDateFormat("MMMM yyyy", Locale.getDefault());
        return sdf.format(date.getTime());
    }
}
