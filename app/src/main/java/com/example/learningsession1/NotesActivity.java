package com.example.learningsession1;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.learningsession1.adapters.NotesAdapter;
import com.example.learningsession1.models.NoteModel;
import com.example.learningsession1.utils.AnimationUtils;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/**
 * NotesActivity
 *
 * Full CRUD notes manager using RecyclerView.
 *
 * Add    : FAB → AlertDialog (title / content / category).
 * Update : Edit button on card → AlertDialog pre-filled.
 * Delete : Swipe left or right using ItemTouchHelper,
 *          or tap the delete button on the card.
 *
 * Animations:
 *   - DefaultItemAnimator for add/remove transitions.
 *   - item_slide_in.xml stagger via LayoutAnimationController.
 */
public class NotesActivity extends AppCompatActivity
        implements NotesAdapter.NoteActionListener {

    private RecyclerView    recyclerView;
    private NotesAdapter    adapter;
    private List<NoteModel> noteList;
    private View            emptyView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notes);

        setupToolbar();
        setupRecyclerView();
        attachSwipeToDelete();
        setupFab();
        loadSampleNotes();
    }

    // ── Toolbar ───────────────────────────────────────────────────────────────

    private void setupToolbar() {
        Toolbar toolbar = findViewById(R.id.notes_toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("My Notes");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
    }

    // ── RecyclerView ──────────────────────────────────────────────────────────

    private void setupRecyclerView() {
        noteList     = new ArrayList<>();
        emptyView    = findViewById(R.id.notes_empty_view);
        recyclerView = findViewById(R.id.notes_recycler_view);

        adapter = new NotesAdapter(this, noteList, this);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setItemAnimator(new DefaultItemAnimator());
        recyclerView.setAdapter(adapter);
        recyclerView.setLayoutAnimation(AnimationUtils.slideInLayoutAnimation(this));
    }

    // ── Swipe to delete ───────────────────────────────────────────────────────

    private void attachSwipeToDelete() {
        ItemTouchHelper.SimpleCallback callback =
                new ItemTouchHelper.SimpleCallback(0,
                        ItemTouchHelper.LEFT | ItemTouchHelper.RIGHT) {

                    @Override
                    public boolean onMove(RecyclerView rv,
                                          RecyclerView.ViewHolder vh,
                                          RecyclerView.ViewHolder target) {
                        return false; // No drag-to-reorder needed
                    }

                    @Override
                    public void onSwiped(RecyclerView.ViewHolder vh, int direction) {
                        int pos = vh.getAdapterPosition();
                        noteList.remove(pos);
                        adapter.notifyItemRemoved(pos);
                        checkEmpty();
                        Toast.makeText(NotesActivity.this,
                                "Note deleted", Toast.LENGTH_SHORT).show();
                    }
                };
        new ItemTouchHelper(callback).attachToRecyclerView(recyclerView);
    }

    // ── FAB ───────────────────────────────────────────────────────────────────

    private void setupFab() {
        FloatingActionButton fab = findViewById(R.id.fab_add_note);
        fab.setOnClickListener(v -> openAddDialog());
    }

    // ── Sample data ───────────────────────────────────────────────────────────

    private void loadSampleNotes() {
        noteList.add(new NoteModel("1", "Indian Polity Key Points",
                "Article 370 abrogated 2019. India has 28 states & 8 UTs.",
                now(), "Polity"));
        noteList.add(new NoteModel("2", "Important Dates",
                "Independence: 15 Aug 1947.  Republic Day: 26 Jan 1950.",
                now(), "History"));
        noteList.add(new NoteModel("3", "Economics Basics",
                "GDP = Gross Domestic Product. India is 5th largest economy.",
                now(), "Economics"));
        adapter.notifyDataSetChanged();
        checkEmpty();
    }

    // ── Add dialog ────────────────────────────────────────────────────────────

    private void openAddDialog() {
        View dialogView  = getLayoutInflater().inflate(R.layout.dialog_note, null);
        EditText etTitle    = dialogView.findViewById(R.id.et_note_title);
        EditText etContent  = dialogView.findViewById(R.id.et_note_content);
        EditText etCategory = dialogView.findViewById(R.id.et_note_category);

        new AlertDialog.Builder(this)
                .setTitle("Add Note")
                .setView(dialogView)
                .setPositiveButton("Save", (dialog, which) -> {
                    String title    = etTitle.getText().toString().trim();
                    String content  = etContent.getText().toString().trim();
                    String category = etCategory.getText().toString().trim();
                    if (TextUtils.isEmpty(title)) {
                        Toast.makeText(this, "Title is required",
                                Toast.LENGTH_SHORT).show();
                        return;
                    }
                    if (category.isEmpty()) category = "General";
                    NoteModel note = new NoteModel(
                            String.valueOf(System.currentTimeMillis()),
                            title, content, now(), category);
                    noteList.add(0, note);
                    adapter.notifyItemInserted(0);
                    recyclerView.scrollToPosition(0);
                    checkEmpty();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    // ── Edit callback (from adapter) ──────────────────────────────────────────

    @Override
    public void onEditNote(int position) {
        NoteModel note = noteList.get(position);
        View dialogView  = getLayoutInflater().inflate(R.layout.dialog_note, null);
        EditText etTitle    = dialogView.findViewById(R.id.et_note_title);
        EditText etContent  = dialogView.findViewById(R.id.et_note_content);
        EditText etCategory = dialogView.findViewById(R.id.et_note_category);

        etTitle.setText(note.getTitle());
        etContent.setText(note.getContent());
        etCategory.setText(note.getCategory());

        new AlertDialog.Builder(this)
                .setTitle("Edit Note")
                .setView(dialogView)
                .setPositiveButton("Update", (dialog, which) -> {
                    String title = etTitle.getText().toString().trim();
                    if (TextUtils.isEmpty(title)) {
                        Toast.makeText(this, "Title is required",
                                Toast.LENGTH_SHORT).show();
                        return;
                    }
                    note.setTitle(title);
                    note.setContent(etContent.getText().toString().trim());
                    String cat = etCategory.getText().toString().trim();
                    note.setCategory(cat.isEmpty() ? "General" : cat);
                    note.setTimestamp(now());
                    adapter.notifyItemChanged(position);
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    // ── Delete callback (from adapter) ────────────────────────────────────────

    @Override
    public void onDeleteNote(int position) {
        noteList.remove(position);
        adapter.notifyItemRemoved(position);
        checkEmpty();
        Toast.makeText(this, "Note deleted", Toast.LENGTH_SHORT).show();
    }

    // ── Helpers ───────────────────────────────────────────────────────────────

    private void checkEmpty() {
        boolean empty = noteList.isEmpty();
        emptyView.setVisibility(empty ? View.VISIBLE : View.GONE);
        recyclerView.setVisibility(empty ? View.GONE : View.VISIBLE);
    }

    private String now() {
        return new SimpleDateFormat("dd MMM yyyy, hh:mm a",
                Locale.getDefault()).format(new Date());
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) { onBackPressed(); return true; }
        return super.onOptionsItemSelected(item);
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
    }
}