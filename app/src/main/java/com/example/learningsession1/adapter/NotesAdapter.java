package com.example.learningsession1.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.learningsession1.R;
import com.example.learningsession1.models.NoteModel;
import java.util.List;

/**
 * NotesAdapter
 *
 * RecyclerView adapter for the notes CRUD screen.
 * Delegates edit and delete events to NoteActionListener
 * (implemented by NotesActivity).
 */
public class NotesAdapter extends RecyclerView.Adapter<NotesAdapter.NoteViewHolder> {

    // ── Listener interface ────────────────────────────────────────────────────

    public interface NoteActionListener {
        /** Called when the user taps the edit button on a note card. */
        void onEditNote(int position);
        /** Called when the user taps the delete button on a note card. */
        void onDeleteNote(int position);
    }

    // ── Fields ────────────────────────────────────────────────────────────────

    private final Context            context;
    private final List<NoteModel>    noteList;
    private final NoteActionListener listener;

    /** Rotating palette for category badge tints. */
    private static final int[] BADGE_COLORS = {
            0xFF1565C0, 0xFF6A1B9A, 0xFFBF360C,
            0xFF2E7D32, 0xFFE65100, 0xFF00838F
    };

    // ── Constructor ───────────────────────────────────────────────────────────

    public NotesAdapter(@NonNull Context context,
                        @NonNull List<NoteModel> noteList,
                        @NonNull NoteActionListener listener) {
        this.context  = context;
        this.noteList = noteList;
        this.listener = listener;
    }

    // ── RecyclerView.Adapter overrides ────────────────────────────────────────

    @NonNull
    @Override
    public NoteViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_note_card, parent, false);
        return new NoteViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull NoteViewHolder holder, int position) {
        NoteModel note = noteList.get(position);

        holder.title.setText(note.getTitle());
        holder.content.setText(note.getContent());
        holder.timestamp.setText(note.getTimestamp());
        holder.category.setText(note.getCategory());

        // Tint the category badge with a colour derived from the category string
        int colorIndex = Math.abs(note.getCategory().hashCode()) % BADGE_COLORS.length;
        holder.category.getBackground().setTint(BADGE_COLORS[colorIndex]);

        // Edit button
        holder.btnEdit.setOnClickListener(v -> {
            int pos = holder.getAdapterPosition();
            if (pos != RecyclerView.NO_ID) listener.onEditNote(pos);
        });

        // Delete button
        holder.btnDelete.setOnClickListener(v -> {
            int pos = holder.getAdapterPosition();
            if (pos != RecyclerView.NO_ID) listener.onDeleteNote(pos);
        });
    }

    @Override
    public int getItemCount() {
        return noteList.size();
    }

    // ── ViewHolder ────────────────────────────────────────────────────────────

    static class NoteViewHolder extends RecyclerView.ViewHolder {
        final TextView    title;
        final TextView    content;
        final TextView    timestamp;
        final TextView    category;
        final ImageButton btnEdit;
        final ImageButton btnDelete;

        NoteViewHolder(@NonNull View itemView) {
            super(itemView);
            title     = itemView.findViewById(R.id.note_title);
            content   = itemView.findViewById(R.id.note_content);
            timestamp = itemView.findViewById(R.id.note_timestamp);
            category  = itemView.findViewById(R.id.note_category);
            btnEdit   = itemView.findViewById(R.id.btn_edit_note);
            btnDelete = itemView.findViewById(R.id.btn_delete_note);
        }
    }
}