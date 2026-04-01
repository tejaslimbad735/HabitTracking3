package com.example.habittracking3;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class DashboardAdapter extends RecyclerView.Adapter<DashboardAdapter.DashboardViewHolder> {

    private List<Habit> habitList;

    public DashboardAdapter(List<Habit> habitList) {
        this.habitList = habitList;
    }

    public void updateList(List<Habit> newList) {
        this.habitList = newList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public DashboardViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_habit_dashboard, parent, false);
        return new DashboardViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull DashboardViewHolder holder, int position) {
        Habit habit = habitList.get(position);
        holder.textViewHabitName.setText(habit.getName());
        
        int progress = 0;
        if (habit.getTargetGoal() > 0) {
            progress = (habit.getCompletedCount() * 100) / habit.getTargetGoal();
        }
        
        holder.progressBarHabit.setProgress(progress);
        holder.textViewPercentage.setText(progress + "%");
        holder.textViewProgressCount.setText(habit.getCompletedCount() + "/" + habit.getTargetGoal() + " completed");
    }

    @Override
    public int getItemCount() {
        return habitList.size();
    }

    static class DashboardViewHolder extends RecyclerView.ViewHolder {
        TextView textViewHabitName, textViewPercentage, textViewProgressCount;
        ProgressBar progressBarHabit;

        public DashboardViewHolder(@NonNull View itemView) {
            super(itemView);
            textViewHabitName = itemView.findViewById(R.id.textViewHabitName);
            textViewPercentage = itemView.findViewById(R.id.textViewPercentage);
            textViewProgressCount = itemView.findViewById(R.id.textViewProgressCount);
            progressBarHabit = itemView.findViewById(R.id.progressBarHabit);
        }
    }
}
