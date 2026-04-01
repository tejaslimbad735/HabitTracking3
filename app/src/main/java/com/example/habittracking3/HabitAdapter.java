package com.example.habittracking3;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class HabitAdapter extends RecyclerView.Adapter<HabitAdapter.HabitViewHolder> {

    private List<Habit> habitList;
    private OnItemClickListener clickListener;
    private OnItemLongClickListener longClickListener;
    private OnStatusChangeListener statusChangeListener;
    private OnNotesClickListener notesClickListener;

    public interface OnItemClickListener {
        void onItemClick(Habit habit);
    }

    public interface OnItemLongClickListener {
        void onItemLongClick(Habit habit);
    }

    public interface OnStatusChangeListener {
        void onStatusChange(Habit habit, boolean isCompleted);
    }

    public interface OnNotesClickListener {
        void onNotesClick(Habit habit);
    }

    public HabitAdapter(List<Habit> habitList, OnItemClickListener clickListener, OnItemLongClickListener longClickListener, OnStatusChangeListener statusChangeListener, OnNotesClickListener notesClickListener) {
        this.habitList = habitList;
        this.clickListener = clickListener;
        this.longClickListener = longClickListener;
        this.statusChangeListener = statusChangeListener;
        this.notesClickListener = notesClickListener;
    }

    @NonNull
    @Override
    public HabitViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_habit, parent, false);
        return new HabitViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull HabitViewHolder holder, int position) {
        Habit habit = habitList.get(position);
        holder.textViewHabitName.setText(habit.getName());
        holder.textViewStreak.setText(holder.itemView.getContext().getString(R.string.streak_format, habit.getStreak()));

        if (habit.getNotes() != null && !habit.getNotes().isEmpty()) {
            holder.textViewHabitNotesDisplay.setText(habit.getNotes());
            holder.textViewHabitNotesDisplay.setVisibility(View.VISIBLE);
        } else {
            holder.textViewHabitNotesDisplay.setVisibility(View.GONE);
        }
        
        if (habit.getReminderTime() != null && !habit.getReminderTime().isEmpty()) {
            holder.textViewReminder.setText(holder.itemView.getContext().getString(R.string.reminder_icon_format, habit.getReminderTime()));
            holder.textViewReminder.setVisibility(View.VISIBLE);
        } else {
            holder.textViewReminder.setVisibility(View.GONE);
        }
        
        // Progress Bar logic
        holder.progressBar.setMax(habit.getTargetGoal());
        holder.progressBar.setProgress(habit.getCompletedCount());
        holder.textViewProgress.setText(holder.itemView.getContext().getString(R.string.progress_days_format, habit.getCompletedCount(), habit.getTargetGoal()));

        holder.checkBoxStatus.setOnCheckedChangeListener(null);
        holder.checkBoxStatus.setChecked(habit.isCompleted());

        holder.itemView.setOnClickListener(v -> {
            if (clickListener != null) {
                clickListener.onItemClick(habit);
            }
        });

        holder.itemView.setOnLongClickListener(v -> {
            if (longClickListener != null) {
                longClickListener.onItemLongClick(habit);
            }
            return true;
        });

        holder.checkBoxStatus.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (statusChangeListener != null) {
                statusChangeListener.onStatusChange(habit, isChecked);
            }
        });

        holder.ivNotes.setOnClickListener(v -> {
            if (notesClickListener != null) {
                notesClickListener.onNotesClick(habit);
            }
        });
    }

    @Override
    public int getItemCount() {
        return habitList.size();
    }

    public void updateList(List<Habit> newList) {
        this.habitList = newList;
        notifyDataSetChanged();
    }

    static class HabitViewHolder extends RecyclerView.ViewHolder {
        TextView textViewHabitName;
        TextView textViewHabitNotesDisplay;
        TextView textViewStreak;
        TextView textViewProgress;
        TextView textViewReminder;
        ProgressBar progressBar;
        CheckBox checkBoxStatus;
        ImageView ivNotes;

        public HabitViewHolder(@NonNull View itemView) {
            super(itemView);
            textViewHabitName = itemView.findViewById(R.id.textViewHabitName);
            textViewHabitNotesDisplay = itemView.findViewById(R.id.textViewHabitNotesDisplay);
            textViewStreak = itemView.findViewById(R.id.textViewStreak);
            textViewProgress = itemView.findViewById(R.id.textViewProgress);
            textViewReminder = itemView.findViewById(R.id.textViewReminder);
            progressBar = itemView.findViewById(R.id.progressBarHabit);
            checkBoxStatus = itemView.findViewById(R.id.checkBoxHabitStatus);
            ivNotes = itemView.findViewById(R.id.ivHabitNotes);
        }
    }
}
