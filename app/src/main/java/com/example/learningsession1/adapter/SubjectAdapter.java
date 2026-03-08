package com.example.learningsession1.adapters;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.example.learningsession1.R;
import com.example.learningsession1.models.SubjectModel;
import java.util.List;

/**
 * SubjectAdapter
 *
 * Custom ArrayAdapter for the subject ListView.
 * Inflates item_subject_card.xml (CardView-based).
 * Uses the ViewHolder pattern to avoid redundant findViewById calls.
 */
public class SubjectAdapter extends ArrayAdapter<SubjectModel> {

    private final Context            context;
    private final List<SubjectModel> subjects;

    public SubjectAdapter(@NonNull Context context,
                          @NonNull List<SubjectModel> subjects) {
        super(context, 0, subjects);
        this.context  = context;
        this.subjects = subjects;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView,
                        @NonNull ViewGroup parent) {
        ViewHolder holder;

        if (convertView == null) {
            convertView = LayoutInflater.from(context)
                    .inflate(R.layout.item_subject_card, parent, false);
            holder = new ViewHolder(convertView);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        SubjectModel subject = subjects.get(position);

        holder.abbrev.setText(subject.getAbbreviation());
        holder.name.setText(subject.getName());
        holder.description.setText(subject.getDescription());
        holder.topicCount.setText("Topics: " + getTopicCount(subject.getName()));

        // Dynamically tint the badge with the subject's accent colour
        try {
            holder.abbrev.getBackground()
                    .setTint(Color.parseColor(subject.getColor()));
        } catch (Exception ignored) {
            // Fallback: leave default colour if parse fails
        }

        return convertView;
    }

    /** Returns a hardcoded topic count for each known subject. */
    private int getTopicCount(String name) {
        switch (name) {
            case "Indian Polity": case "History": return 8;
            default:                              return 6;
        }
    }

    // ── ViewHolder ────────────────────────────────────────────────────────────

    static class ViewHolder {
        final TextView abbrev;
        final TextView name;
        final TextView description;
        final TextView topicCount;

        ViewHolder(View view) {
            abbrev     = view.findViewById(R.id.subject_abbrev);
            name       = view.findViewById(R.id.subject_name);
            description = view.findViewById(R.id.subject_description);
            topicCount = view.findViewById(R.id.subject_topic_count);
        }
    }
}