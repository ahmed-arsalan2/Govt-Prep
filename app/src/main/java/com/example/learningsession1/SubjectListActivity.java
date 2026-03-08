package com.example.learningsession1;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.example.learningsession1.adapters.SubjectAdapter;
import com.example.learningsession1.models.SubjectModel;
import java.util.ArrayList;
import java.util.List;

/**
 * SubjectListActivity
 *
 * Displays exam subjects inside a CardView-based ListView.
 * Tapping a row passes the subject name to TopicActivity via Intent.
 */
public class SubjectListActivity extends AppCompatActivity {

    /** Intent key for the selected subject name. */
    public static final String EXTRA_SUBJECT_NAME = "extra_subject_name";

    private ListView           listView;
    private SubjectAdapter     adapter;
    private List<SubjectModel> subjectList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_subject_list);

        setupToolbar();
        buildSubjectData();
        setupListView();
    }

    // ── Toolbar ───────────────────────────────────────────────────────────────

    private void setupToolbar() {
        Toolbar toolbar = findViewById(R.id.subject_toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Subjects");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
    }

    // ── Subject data ──────────────────────────────────────────────────────────

    private void buildSubjectData() {
        subjectList = new ArrayList<>();
        subjectList.add(new SubjectModel("General Knowledge",
                "Current affairs, history & geography", "GK", "#1565C0"));
        subjectList.add(new SubjectModel("Indian Polity",
                "Constitution, governance & amendments", "IP", "#6A1B9A"));
        subjectList.add(new SubjectModel("History",
                "Ancient, medieval & modern India",      "HI", "#BF360C"));
        subjectList.add(new SubjectModel("Geography",
                "Physical, human & economic geography",  "GE", "#2E7D32"));
        subjectList.add(new SubjectModel("Economics",
                "Macro/micro economics, budgets & schemes","EC","#E65100"));
        subjectList.add(new SubjectModel("Science & Technology",
                "Physics, chemistry, biology & tech",   "ST", "#00838F"));
        subjectList.add(new SubjectModel("Reasoning",
                "Verbal and non-verbal reasoning",      "RE", "#4527A0"));
        subjectList.add(new SubjectModel("Mathematics",
                "Arithmetic, algebra & data interpretation","MA","#283593"));
        subjectList.add(new SubjectModel("English Language",
                "Grammar, comprehension & vocabulary",  "EN", "#00695C"));
        subjectList.add(new SubjectModel("Environment",
                "Ecology, climate change & biodiversity","EV","#558B2F"));
    }

    // ── ListView ──────────────────────────────────────────────────────────────

    private void setupListView() {
        listView = findViewById(R.id.subject_list_view);
        adapter  = new SubjectAdapter(this, subjectList);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener((parent, view, position, id) -> {
            SubjectModel selected = subjectList.get(position);
            Intent intent = new Intent(this, TopicActivity.class);
            intent.putExtra(EXTRA_SUBJECT_NAME, selected.getName());
            startActivity(intent);
            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
        });
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            onBackPressed();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
    }
}