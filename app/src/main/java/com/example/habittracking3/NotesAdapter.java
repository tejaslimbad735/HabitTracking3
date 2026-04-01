package com.example.habittracking3;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class NotesAdapter extends RecyclerView.Adapter<NotesAdapter.NoteViewHolder> {

    private List<HabitNote> noteList;
    private OnNoteClickListener listener;

    public interface OnNoteClickListener {
        void onEditClick(HabitNote note);
        void onDeleteClick(HabitNote note);
    }

    public NotesAdapter(List<HabitNote> noteList, OnNoteClickListener listener) {
        this.noteList = noteList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public NoteViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_note, parent, false);
        return new NoteViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull NoteViewHolder holder, int position) {
        HabitNote note = noteList.get(position);
        holder.tvDate.setText(note.getNoteDate());
        holder.tvText.setText(note.getNoteText());

        holder.ivEdit.setOnClickListener(v -> listener.onEditClick(note));
        holder.ivDelete.setOnClickListener(v -> listener.onDeleteClick(note));
    }

    @Override
    public int getItemCount() {
        return noteList.size();
    }

    public void updateList(List<HabitNote> newList) {
        this.noteList = newList;
        notifyDataSetChanged();
    }

    static class NoteViewHolder extends RecyclerView.ViewHolder {
        TextView tvDate, tvText;
        ImageView ivEdit, ivDelete;

        public NoteViewHolder(@NonNull View itemView) {
            super(itemView);
            tvDate = itemView.findViewById(R.id.tvNoteDate);
            tvText = itemView.findViewById(R.id.tvNoteText);
            ivEdit = itemView.findViewById(R.id.ivEditNote);
            ivDelete = itemView.findViewById(R.id.ivDeleteNote);
        }
    }
}
