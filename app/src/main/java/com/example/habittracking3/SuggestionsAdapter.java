package com.example.habittracking3;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;

import java.util.List;

public class SuggestionsAdapter extends RecyclerView.Adapter<SuggestionsAdapter.SuggestionViewHolder> {

    private List<Suggestion> suggestionList;
    private OnAddClickListener addClickListener;

    public interface OnAddClickListener {
        void onAddClick(Suggestion suggestion);
    }

    public SuggestionsAdapter(List<Suggestion> suggestionList, OnAddClickListener addClickListener) {
        this.suggestionList = suggestionList;
        this.addClickListener = addClickListener;
    }

    @NonNull
    @Override
    public SuggestionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_suggestion, parent, false);
        return new SuggestionViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SuggestionViewHolder holder, int position) {
        Suggestion suggestion = suggestionList.get(position);
        holder.tvTitle.setText(suggestion.getTitle());
        holder.tvDescription.setText(suggestion.getDescription());
        holder.ivIcon.setImageResource(suggestion.getIconRes());

        holder.btnAdd.setOnClickListener(v -> {
            if (addClickListener != null) {
                addClickListener.onAddClick(suggestion);
            }
        });
    }

    @Override
    public int getItemCount() {
        return suggestionList.size();
    }

    static class SuggestionViewHolder extends RecyclerView.ViewHolder {
        ImageView ivIcon;
        TextView tvTitle, tvDescription;
        MaterialButton btnAdd;

        public SuggestionViewHolder(@NonNull View itemView) {
            super(itemView);
            ivIcon = itemView.findViewById(R.id.ivSuggestionIcon);
            tvTitle = itemView.findViewById(R.id.tvSuggestionTitle);
            tvDescription = itemView.findViewById(R.id.tvSuggestionDescription);
            btnAdd = itemView.findViewById(R.id.btnAddSuggestion);
        }
    }
}
