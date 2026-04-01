package com.example.habittracking3;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class SuggestionsActivity extends AppCompatActivity {

    private DatabaseHelper dbHelper;
    private RecyclerView rvSuggestions;
    private SuggestionsAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_suggestions);

        dbHelper = new DatabaseHelper(this);
        initUI();
        loadSuggestions();
    }

    private void initUI() {
        Toolbar toolbar = findViewById(R.id.toolbarSuggestions);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        rvSuggestions = findViewById(R.id.rvSuggestions);
        rvSuggestions.setLayoutManager(new LinearLayoutManager(this));
    }

    private void loadSuggestions() {
        List<Suggestion> suggestions = new ArrayList<>();
        suggestions.add(new Suggestion("Drink 8 glasses of water", "Stay hydrated throughout the day.", android.R.drawable.ic_menu_edit));
        suggestions.add(new Suggestion("Exercise for 30 minutes", "Boost your energy and health.", android.R.drawable.ic_menu_edit));
        suggestions.add(new Suggestion("Read for 20 minutes", "Expand your knowledge and relax.", android.R.drawable.ic_menu_edit));
        suggestions.add(new Suggestion("Meditate for 10 minutes", "Clear your mind and reduce stress.", android.R.drawable.ic_menu_edit));
        suggestions.add(new Suggestion("Sleep early", "Get enough rest for a productive day.", android.R.drawable.ic_menu_edit));

        adapter = new SuggestionsAdapter(suggestions, suggestion -> {
            dbHelper.addHabit(suggestion.getTitle(), "", "");
            Toast.makeText(this, "Added: " + suggestion.getTitle(), Toast.LENGTH_SHORT).show();
        });
        rvSuggestions.setAdapter(adapter);
    }

    @Override
    public boolean onSupportNavigateUp() {
        getOnBackPressedDispatcher().onBackPressed();
        return true;
    }
}
