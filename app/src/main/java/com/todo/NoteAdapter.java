package com.todo;

import android.content.Context;
import android.transition.Transition;
import android.transition.TransitionManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class NoteAdapter extends RecyclerView.Adapter<NoteAdapter.NoteViewHolder> {

    ArrayList<Note> notes = new ArrayList<>();
    Context context;
    ItemClick itemClick;
    ViewGroup parent;


    public NoteAdapter(ArrayList<Note> notes, Context context, ItemClick itemClick) {
        this.context = context;
        this.notes = notes;
        this.itemClick = itemClick;
    }
    @NonNull
    @Override
    public NoteViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.note_holder, parent, false);
        this.parent = parent;
        return new NoteViewHolder((TextView) view);
    }

    @Override
    public void onBindViewHolder(@NonNull NoteViewHolder holder, int position) {
        holder.title.setText(notes.get(position).getTitle());
        holder.description.setText(notes.get(position).getDescription());
    }

    @Override
    public int getItemCount() {
        return notes.size();
    }

    class NoteViewHolder extends RecyclerView.ViewHolder {
        TextView title;
        TextView description;
        ImageView imgEdit;
        public NoteViewHolder(@NonNull TextView itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.txt_note_name);
            description = itemView.findViewById(R.id.txt_note_description);
            imgEdit = itemView.findViewById(R.id.img_edit);
            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    if (description.getMaxLines() == 1 ) {
                        description.setMaxLines(Integer.MAX_VALUE);
                    } else {
                        description.setMaxLines(1);
                    }
                    TransitionManager.beginDelayedTransition(parent);

                }
            });
            imgEdit.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    itemClick.onClick(getAdapterPosition(), itemView);
                }
            });
        }
    }

    interface ItemClick {
        void onClick(int position, View view);
    }









}
