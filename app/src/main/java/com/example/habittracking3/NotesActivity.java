package com.example.habittracking3;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class NotesActivity extends AppCompatActivity {

    private DatabaseHelper dbHelper;
    private RecyclerView rvNotes;
    private NotesAdapter adapter;
    private int habitId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notes);

        dbHelper = new DatabaseHelper(this);
        habitId = getIntent().getIntExtra("HABIT_ID", -1);
        String habitName = getIntent().getStringExtra("HABIT_NAME");

        if (habitId == -1) {
            Toast.makeText(this, getString(R.string.error_habit_not_found), Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        initUI(habitName);
        loadNotes();
    }

    private void initUI(String habitName) {
        Toolbar toolbar = findViewById(R.id.toolbarNotes);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle(getString(R.string.habit_notes_title, habitName));
        }

        rvNotes = findViewById(R.id.rvNotes);
        rvNotes.setLayoutManager(new LinearLayoutManager(this));

        FloatingActionButton fab = findViewById(R.id.fabAddNote);
        fab.setOnClickListener(v -> showAddNoteDialog());
    }

    private void loadNotes() {
        List<HabitNote> notes = dbHelper.getNotesHistoryForHabit(habitId);
        if (adapter == null) {
            adapter = new NotesAdapter(notes, new NotesAdapter.OnNoteClickListener() {
                @Override
                public void onEditClick(HabitNote note) {
                    showEditNoteDialog(note);
                }

                @Override
                public void onDeleteClick(HabitNote note) {
                    dbHelper.deleteNoteHistory(note.getId());
                    loadNotes();
                    Toast.makeText(NotesActivity.this, getString(R.string.note_deleted), Toast.LENGTH_SHORT).show();
                }
            });
            rvNotes.setAdapter(adapter);
        } else {
            adapter.updateList(notes);
        }
    }

    private void showAddNoteDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(getString(R.string.add_note));

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(50, 20, 50, 20);

        final TextView tvDate = new TextView(this);
        final String[] selectedDate = {new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date())};
        tvDate.setText(getString(R.string.date_label, selectedDate[0]));
        tvDate.setPadding(0, 10, 0, 20);
        tvDate.setOnClickListener(v -> {
            Calendar calendar = Calendar.getInstance();
            DatePickerDialog datePickerDialog = new DatePickerDialog(this, (view, year, month, dayOfMonth) -> {
                selectedDate[0] = String.format(Locale.getDefault(), "%04d-%02d-%02d", year, month + 1, dayOfMonth);
                tvDate.setText(getString(R.string.date_label, selectedDate[0]));
            }, calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH));
            datePickerDialog.show();
        });

        EditText input = new EditText(this);
        input.setHint(getString(R.string.note_hint));
        
        layout.addView(tvDate);
        layout.addView(input);
        builder.setView(layout);

        builder.setPositiveButton(getString(R.string.add), (dialog, which) -> {
            String text = input.getText().toString().trim();
            if (!text.isEmpty()) {
                dbHelper.addNoteHistory(habitId, text, selectedDate[0]);
                loadNotes();
            }
        });
        builder.setNegativeButton(getString(R.string.cancel), null);
        builder.show();
    }

    private void showEditNoteDialog(HabitNote note) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(getString(R.string.edit_note));
        EditText input = new EditText(this);
        input.setText(note.getNoteText());
        builder.setView(input);

        builder.setPositiveButton(getString(R.string.update), (dialog, which) -> {
            String text = input.getText().toString().trim();
            if (!text.isEmpty()) {
                dbHelper.updateNoteHistory(note.getId(), text);
                loadNotes();
            }
        });
        builder.setNegativeButton(getString(R.string.cancel), null);
        builder.show();
    }

    @Override
    public boolean onSupportNavigateUp() {
        getOnBackPressedDispatcher().onBackPressed();
        return true;
    }
}
