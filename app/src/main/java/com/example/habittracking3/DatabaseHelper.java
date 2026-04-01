package com.example.habittracking3;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "habits.db";
    private static final int DATABASE_VERSION = 11; // Incremented for reliable upgrade
    
    private static final String TABLE_HABITS = "habits";
    private static final String COLUMN_ID = "id";
    private static final String COLUMN_NAME = "name";
    private static final String COLUMN_COMPLETED = "completed";
    private static final String COLUMN_STREAK = "streak";
    private static final String COLUMN_LAST_DATE = "last_date";
    private static final String COLUMN_COMPLETED_COUNT = "completed_count";
    private static final String COLUMN_TARGET_GOAL = "target_goal";
    private static final String COLUMN_REMINDER = "reminder_time";
    private static final String COLUMN_PRIORITY = "priority";
    private static final String COLUMN_COLOR = "color";
    private static final String COLUMN_HABIT_NOTES = "habit_notes";

    // History Table
    private static final String TABLE_HISTORY = "habit_history";
    private static final String COLUMN_HIST_ID = "id";
    private static final String COLUMN_HIST_HABIT_ID = "habit_id";
    private static final String COLUMN_HIST_DATE = "date";
    private static final String COLUMN_HIST_STATUS = "status";

    // Notes Table (History of notes)
    private static final String TABLE_NOTES = "habit_notes_history";
    private static final String COLUMN_NOTE_ID = "id";
    private static final String COLUMN_NOTE_HABIT_ID = "habit_id";
    private static final String COLUMN_NOTE_TEXT = "note_text";
    private static final String COLUMN_NOTE_DATE = "note_date";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createHabitsTable = "CREATE TABLE IF NOT EXISTS " + TABLE_HABITS + " (" +
                COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_NAME + " TEXT, " +
                COLUMN_COMPLETED + " INTEGER DEFAULT 0, " +
                COLUMN_STREAK + " INTEGER DEFAULT 0, " +
                COLUMN_LAST_DATE + " TEXT, " +
                COLUMN_COMPLETED_COUNT + " INTEGER DEFAULT 0, " +
                COLUMN_TARGET_GOAL + " INTEGER DEFAULT 7, " +
                COLUMN_REMINDER + " TEXT, " +
                COLUMN_PRIORITY + " TEXT, " +
                COLUMN_COLOR + " TEXT, " +
                COLUMN_HABIT_NOTES + " TEXT)";
        db.execSQL(createHabitsTable);

        String createHistoryTable = "CREATE TABLE IF NOT EXISTS " + TABLE_HISTORY + " (" +
                COLUMN_HIST_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_HIST_HABIT_ID + " INTEGER, " +
                COLUMN_HIST_DATE + " TEXT, " +
                COLUMN_HIST_STATUS + " INTEGER)";
        db.execSQL(createHistoryTable);

        String createNotesTable = "CREATE TABLE IF NOT EXISTS " + TABLE_NOTES + " (" +
                COLUMN_NOTE_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_NOTE_HABIT_ID + " INTEGER, " +
                COLUMN_NOTE_TEXT + " TEXT, " +
                COLUMN_NOTE_DATE + " TEXT)";
        db.execSQL(createNotesTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        if (oldVersion < 2) {
            try { db.execSQL("ALTER TABLE " + TABLE_HABITS + " ADD COLUMN " + COLUMN_COMPLETED + " INTEGER DEFAULT 0"); } catch (Exception ignored) {}
        }
        if (oldVersion < 3) {
            try { db.execSQL("ALTER TABLE " + TABLE_HABITS + " ADD COLUMN " + COLUMN_STREAK + " INTEGER DEFAULT 0"); } catch (Exception ignored) {}
            try { db.execSQL("ALTER TABLE " + TABLE_HABITS + " ADD COLUMN " + COLUMN_LAST_DATE + " TEXT"); } catch (Exception ignored) {}
        }
        if (oldVersion < 4) {
            try { db.execSQL("ALTER TABLE " + TABLE_HABITS + " ADD COLUMN " + COLUMN_COMPLETED_COUNT + " INTEGER DEFAULT 0"); } catch (Exception ignored) {}
            try { db.execSQL("ALTER TABLE " + TABLE_HABITS + " ADD COLUMN " + COLUMN_TARGET_GOAL + " INTEGER DEFAULT 7"); } catch (Exception ignored) {}
        }
        if (oldVersion < 5) {
            db.execSQL("CREATE TABLE IF NOT EXISTS " + TABLE_HISTORY + " (" +
                    COLUMN_HIST_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    COLUMN_HIST_HABIT_ID + " INTEGER, " +
                    COLUMN_HIST_DATE + " TEXT, " +
                    COLUMN_HIST_STATUS + " INTEGER)");
        }
        if (oldVersion < 6) {
            try { db.execSQL("ALTER TABLE " + TABLE_HABITS + " ADD COLUMN " + COLUMN_REMINDER + " TEXT"); } catch (Exception ignored) {}
        }
        if (oldVersion < 7) {
            try { db.execSQL("ALTER TABLE " + TABLE_HABITS + " ADD COLUMN " + COLUMN_PRIORITY + " TEXT DEFAULT 'Medium'"); } catch (Exception ignored) {}
            try { db.execSQL("ALTER TABLE " + TABLE_HABITS + " ADD COLUMN " + COLUMN_COLOR + " TEXT DEFAULT '#000000'"); } catch (Exception ignored) {}
        }
        if (oldVersion < 9) {
            try { db.execSQL("ALTER TABLE " + TABLE_HABITS + " ADD COLUMN " + COLUMN_HABIT_NOTES + " TEXT"); } catch (Exception ignored) {}
        }
        if (oldVersion < 11) {
            db.execSQL("CREATE TABLE IF NOT EXISTS " + TABLE_NOTES + " (" +
                    COLUMN_NOTE_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    COLUMN_NOTE_HABIT_ID + " INTEGER, " +
                    COLUMN_NOTE_TEXT + " TEXT, " +
                    COLUMN_NOTE_DATE + " TEXT)");
        }
    }

    public long addHabit(String name, String reminderTime, String notes) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_NAME, name);
        values.put(COLUMN_REMINDER, reminderTime);
        values.put(COLUMN_HABIT_NOTES, notes);
        long id = db.insert(TABLE_HABITS, null, values);
        db.close();
        return id;
    }

    public List<Habit> getAllHabits() {
        List<Habit> habitList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_HABITS, null);
        String today = getTodayDate();
        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(0);
                String name = cursor.getString(1);
                String lastDate = cursor.getString(4);
                boolean isCompletedToday = today.equals(lastDate);
                int streak = cursor.getInt(3);
                int completedCount = cursor.getInt(5);
                int targetGoal = cursor.getInt(6);
                String reminder = cursor.getString(7);
                String priority = cursor.getString(8);
                String color = cursor.getString(9);
                String notes = cursor.getString(10);
                habitList.add(new Habit(id, name, isCompletedToday, streak, lastDate, completedCount, targetGoal, reminder, priority, color, notes));
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return habitList;
    }

    public void updateHabitStatus(int id, boolean isCompleted) {
        SQLiteDatabase db = this.getWritableDatabase();
        String today = getTodayDate();
        
        Cursor cursor = db.rawQuery("SELECT " + COLUMN_STREAK + ", " + COLUMN_LAST_DATE + ", " + COLUMN_COMPLETED_COUNT + " FROM " + TABLE_HABITS + " WHERE " + COLUMN_ID + " = ?", new String[]{String.valueOf(id)});
        int streak = 0;
        String lastDate = "";
        int completedCount = 0;
        if (cursor.moveToFirst()) {
            streak = cursor.getInt(0);
            lastDate = cursor.getString(1);
            completedCount = cursor.getInt(2);
        }
        cursor.close();

        ContentValues values = new ContentValues();
        if (isCompleted) {
            if (isYesterday(lastDate)) streak++;
            else if (!today.equals(lastDate)) streak = 1;
            completedCount++;
            values.put(COLUMN_STREAK, streak);
            values.put(COLUMN_LAST_DATE, today);
            values.put(COLUMN_COMPLETED, 1);
            values.put(COLUMN_COMPLETED_COUNT, completedCount);
            logHistory(id, today, 1);
        } else {
            if (completedCount > 0) completedCount--;
            values.put(COLUMN_COMPLETED, 0);
            values.put(COLUMN_COMPLETED_COUNT, completedCount);
            logHistory(id, today, 0);
        }

        db.update(TABLE_HABITS, values, COLUMN_ID + "=?", new String[]{String.valueOf(id)});
        db.close();
    }

    public void updateReminder(int id, String reminderTime) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_REMINDER, reminderTime);
        db.update(TABLE_HABITS, values, COLUMN_ID + "=?", new String[]{String.valueOf(id)});
        db.close();
    }

    private void logHistory(int habitId, String date, int status) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_HIST_HABIT_ID, habitId);
        values.put(COLUMN_HIST_DATE, date);
        values.put(COLUMN_HIST_STATUS, status);

        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_HISTORY + " WHERE " + COLUMN_HIST_HABIT_ID + "=? AND " + COLUMN_HIST_DATE + "=?", new String[]{String.valueOf(habitId), date});
        if (cursor.getCount() > 0) {
            db.update(TABLE_HISTORY, values, COLUMN_HIST_HABIT_ID + "=? AND " + COLUMN_HIST_DATE + "=?", new String[]{String.valueOf(habitId), date});
        } else {
            db.insert(TABLE_HISTORY, null, values);
        }
        cursor.close();
    }

    public Map<String, Integer> getHistoryForHabit(int habitId) {
        Map<String, Integer> history = new HashMap<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT " + COLUMN_HIST_DATE + ", " + COLUMN_HIST_STATUS + " FROM " + TABLE_HISTORY + " WHERE " + COLUMN_HIST_HABIT_ID + "=?", new String[]{String.valueOf(habitId)});
        if (cursor.moveToFirst()) {
            do {
                history.put(cursor.getString(0), cursor.getInt(1));
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return history;
    }

    public void updateHabit(int id, String newName, String newNotes) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_NAME, newName);
        values.put(COLUMN_HABIT_NOTES, newNotes);
        db.update(TABLE_HABITS, values, COLUMN_ID + "=?", new String[]{String.valueOf(id)});
        db.close();
    }

    public void deleteHabit(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_HABITS, COLUMN_ID + "=?", new String[]{String.valueOf(id)});
        db.delete(TABLE_HISTORY, COLUMN_HIST_HABIT_ID + "=?", new String[]{String.valueOf(id)});
        // Ensure table exists before deleting to avoid crash if upgrade failed
        db.execSQL("CREATE TABLE IF NOT EXISTS " + TABLE_NOTES + " (" +
                COLUMN_NOTE_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_NOTE_HABIT_ID + " INTEGER, " +
                COLUMN_NOTE_TEXT + " TEXT, " +
                COLUMN_NOTE_DATE + " TEXT)");
        db.delete(TABLE_NOTES, COLUMN_NOTE_HABIT_ID + "=?", new String[]{String.valueOf(id)});
        db.close();
    }

    public int getTotalCompletions() {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT SUM(" + COLUMN_COMPLETED_COUNT + ") FROM " + TABLE_HABITS, null);
        int total = 0;
        if (cursor.moveToFirst()) {
            total = cursor.getInt(0);
        }
        cursor.close();
        db.close();
        return total;
    }

    public int getMaxStreak() {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT MAX(" + COLUMN_STREAK + ") FROM " + TABLE_HABITS, null);
        int max = 0;
        if (cursor.moveToFirst()) {
            max = cursor.getInt(0);
        }
        cursor.close();
        db.close();
        return max;
    }

    // Notes Methods (History of notes)
    public void addNoteHistory(int habitId, String noteText, String date) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_NOTE_HABIT_ID, habitId);
        values.put(COLUMN_NOTE_TEXT, noteText);
        values.put(COLUMN_NOTE_DATE, date);
        db.insert(TABLE_NOTES, null, values);
        db.close();
    }

    public List<HabitNote> getNotesHistoryForHabit(int habitId) {
        List<HabitNote> notes = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        // Ensure table exists
        db.execSQL("CREATE TABLE IF NOT EXISTS " + TABLE_NOTES + " (" +
                COLUMN_NOTE_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_NOTE_HABIT_ID + " INTEGER, " +
                COLUMN_NOTE_TEXT + " TEXT, " +
                COLUMN_NOTE_DATE + " TEXT)");
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_NOTES + " WHERE " + COLUMN_NOTE_HABIT_ID + "=? ORDER BY " + COLUMN_NOTE_DATE + " DESC", new String[]{String.valueOf(habitId)});
        if (cursor.moveToFirst()) {
            do {
                notes.add(new HabitNote(cursor.getInt(0), cursor.getInt(1), cursor.getString(2), cursor.getString(3)));
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return notes;
    }

    public void updateNoteHistory(int noteId, String newText) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_NOTE_TEXT, newText);
        db.update(TABLE_NOTES, values, COLUMN_NOTE_ID + "=?", new String[]{String.valueOf(noteId)});
        db.close();
    }

    public void deleteNoteHistory(int noteId) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_NOTES, COLUMN_NOTE_ID + "=?", new String[]{String.valueOf(noteId)});
        db.close();
    }

    private String getTodayDate() {
        return new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());
    }

    private boolean isYesterday(String dateString) {
        if (dateString == null || dateString.isEmpty()) return false;
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
            sdf.parse(dateString); // Validation only
            Calendar cal = Calendar.getInstance();
            cal.add(Calendar.DATE, -1);
            String yesterday = sdf.format(cal.getTime());
            return dateString.equals(yesterday);
        } catch (Exception e) {
            return false;
        }
    }
}
