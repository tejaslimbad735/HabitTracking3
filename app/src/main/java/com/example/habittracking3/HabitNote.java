package com.example.habittracking3;

public class HabitNote {
    private int id;
    private int habitId;
    private String noteText;
    private String noteDate;

    public HabitNote(int id, int habitId, String noteText, String noteDate) {
        this.id = id;
        this.habitId = habitId;
        this.noteText = noteText;
        this.noteDate = noteDate;
    }

    public int getId() {
        return id;
    }

    public int getHabitId() {
        return habitId;
    }

    public String getNoteText() {
        return noteText;
    }

    public void setNoteText(String noteText) {
        this.noteText = noteText;
    }

    public String getNoteDate() {
        return noteDate;
    }
}
