package com.example.habittracking3;

public class Habit {
    private int id;
    private String name;
    private boolean isCompleted;
    private int streak;
    private String lastCompletedDate;
    private int completedCount;
    private int targetGoal;
    private String reminderTime;
    private String priority; // High, Medium, Low
    private String color; // Hex color string
    private String notes;

    public Habit(int id, String name, boolean isCompleted, int streak, String lastCompletedDate, int completedCount, int targetGoal, String reminderTime, String priority, String color, String notes) {
        this.id = id;
        this.name = name;
        this.isCompleted = isCompleted;
        this.streak = streak;
        this.lastCompletedDate = lastCompletedDate;
        this.completedCount = completedCount;
        this.targetGoal = targetGoal;
        this.reminderTime = reminderTime;
        this.priority = priority;
        this.color = color;
        this.notes = notes;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isCompleted() {
        return isCompleted;
    }

    public void setCompleted(boolean completed) {
        isCompleted = completed;
    }

    public int getStreak() {
        return streak;
    }

    public void setStreak(int streak) {
        this.streak = streak;
    }

    public String getLastCompletedDate() {
        return lastCompletedDate;
    }

    public void setLastCompletedDate(String lastCompletedDate) {
        this.lastCompletedDate = lastCompletedDate;
    }

    public int getCompletedCount() {
        return completedCount;
    }

    public void setCompletedCount(int completedCount) {
        this.completedCount = completedCount;
    }

    public int getTargetGoal() {
        return targetGoal;
    }

    public void setTargetGoal(int targetGoal) {
        this.targetGoal = targetGoal;
    }

    public String getReminderTime() {
        return reminderTime;
    }

    public void setReminderTime(String reminderTime) {
        this.reminderTime = reminderTime;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }
}
