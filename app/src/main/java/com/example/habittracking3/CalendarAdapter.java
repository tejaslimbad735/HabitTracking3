package com.example.habittracking3;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.Map;

public class CalendarAdapter extends RecyclerView.Adapter<CalendarAdapter.CalendarViewHolder> {

    private final ArrayList<String> daysOfMonth;
    private final Map<String, Integer> habitHistory;
    private final String yearMonth; // format: "yyyy-MM"

    public CalendarAdapter(ArrayList<String> daysOfMonth, Map<String, Integer> habitHistory, String yearMonth) {
        this.daysOfMonth = daysOfMonth;
        this.habitHistory = habitHistory;
        this.yearMonth = yearMonth;
    }

    @NonNull
    @Override
    public CalendarViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_calendar_day, parent, false);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        int parentHeight = parent.getHeight();
        if (parentHeight > 0) {
            layoutParams.height = (int) (parentHeight / 6);
        } else {
            // Fallback for when parent height is not yet measured
            layoutParams.height = (int) (parent.getContext().getResources().getDisplayMetrics().heightPixels / 10);
        }
        return new CalendarViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CalendarViewHolder holder, int position) {
        String day = daysOfMonth.get(position);
        holder.dayText.setText(day);

        if (!day.isEmpty()) {
            String fullDate = String.format("%s-%02d", yearMonth, Integer.parseInt(day));
            Integer status = habitHistory.get(fullDate);

            if (status != null) {
                if (status == 1) {
                    holder.dayText.setBackgroundColor(Color.GREEN);
                    holder.dayText.setTextColor(Color.WHITE);
                } else if (status == 0) {
                    holder.dayText.setBackgroundColor(Color.RED);
                    holder.dayText.setTextColor(Color.WHITE);
                }
            } else {
                holder.dayText.setBackgroundColor(Color.TRANSPARENT);
                holder.dayText.setTextColor(Color.BLACK);
            }
        } else {
            holder.dayText.setBackgroundColor(Color.TRANSPARENT);
        }
    }

    @Override
    public int getItemCount() {
        return daysOfMonth.size();
    }

    public static class CalendarViewHolder extends RecyclerView.ViewHolder {
        public final TextView dayText;

        public CalendarViewHolder(@NonNull View itemView) {
            super(itemView);
            dayText = itemView.findViewById(R.id.textViewDay);
        }
    }
}
