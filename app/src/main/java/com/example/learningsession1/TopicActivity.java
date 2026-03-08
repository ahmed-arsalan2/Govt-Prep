package com.example.learningsession1;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.ListView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * TopicActivity
 *
 * Receives a subject name from SubjectListActivity via Intent.
 * Shows a topic list driven by static data, with an
 * AutoCompleteTextView search bar for live topic filtering.
 * Tapping a topic passes a generated topicId to MockTestActivity.
 */
public class TopicActivity extends AppCompatActivity {

    public static final String EXTRA_TOPIC_ID   = "extra_topic_id";
    public static final String EXTRA_TOPIC_NAME = "extra_topic_name";

    private String              subjectName;
    private List<String>        topicList;
    private ArrayAdapter<String> listAdapter;
    private ListView            topicListView;

    // ── Static topic data (subject → topics) ─────────────────────────────────

    private static final Map<String, List<String>> TOPIC_MAP = new HashMap<>();
    static {
        List<String> gk = new ArrayList<>();
        gk.add("National Current Affairs");
        gk.add("International Events");
        gk.add("Sports & Awards");
        gk.add("Books & Authors");
        gk.add("Important Days");
        gk.add("Government Schemes");
        TOPIC_MAP.put("General Knowledge", gk);

        List<String> polity = new ArrayList<>();
        polity.add("Preamble of Constitution");
        polity.add("Fundamental Rights");
        polity.add("Directive Principles");
        polity.add("Parliament & Legislature");
        polity.add("President & Vice President");
        polity.add("Supreme Court");
        polity.add("Constitutional Amendments");
        polity.add("Elections & Voting");
        TOPIC_MAP.put("Indian Polity", polity);

        List<String> history = new ArrayList<>();
        history.add("Indus Valley Civilisation");
        history.add("Vedic Period");
        history.add("Maurya Empire");
        history.add("Gupta Empire");
        history.add("Mughal Empire");
        history.add("British Colonial Rule");
        history.add("Freedom Movement");
        history.add("Partition of India");
        TOPIC_MAP.put("History", history);

        List<String> geo = new ArrayList<>();
        geo.add("Physical Features of India");
        geo.add("Rivers & Lakes");
        geo.add("Climate & Monsoon");
        geo.add("Natural Vegetation");
        geo.add("Minerals & Industries");
        geo.add("Transport & Communication");
        TOPIC_MAP.put("Geography", geo);

        List<String> eco = new ArrayList<>();
        eco.add("Indian Economy Overview");
        eco.add("Five Year Plans");
        eco.add("Union Budget Basics");
        eco.add("Banking & RBI");
        eco.add("Taxation System");
        eco.add("International Trade");
        TOPIC_MAP.put("Economics", eco);

        List<String> sci = new ArrayList<>();
        sci.add("Inventions & Discoveries");
        sci.add("Human Body");
        sci.add("Space & ISRO");
        sci.add("Computer & IT");
        sci.add("Physics Laws");
        sci.add("Chemical Elements");
        TOPIC_MAP.put("Science & Technology", sci);

        List<String> reason = new ArrayList<>();
        reason.add("Analogies");
        reason.add("Coding-Decoding");
        reason.add("Series Completion");
        reason.add("Blood Relations");
        reason.add("Direction Sense");
        reason.add("Syllogism");
        TOPIC_MAP.put("Reasoning", reason);

        List<String> math = new ArrayList<>();
        math.add("Number System");
        math.add("Percentage");
        math.add("Profit & Loss");
        math.add("Simple & Compound Interest");
        math.add("Time & Work");
        math.add("Data Interpretation");
        TOPIC_MAP.put("Mathematics", math);

        List<String> eng = new ArrayList<>();
        eng.add("Reading Comprehension");
        eng.add("Error Spotting");
        eng.add("Fill in the Blanks");
        eng.add("Synonyms & Antonyms");
        eng.add("Sentence Rearrangement");
        eng.add("Idioms & Phrases");
        TOPIC_MAP.put("English Language", eng);

        List<String> env = new ArrayList<>();
        env.add("Ecosystem & Biosphere");
        env.add("Climate Change");
        env.add("Biodiversity");
        env.add("Pollution Types");
        env.add("Environmental Laws");
        env.add("Green Energy");
        TOPIC_MAP.put("Environment", env);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_topic);

        // Receive subject name — null-safe
        subjectName = getIntent().getStringExtra(SubjectListActivity.EXTRA_SUBJECT_NAME);
        if (subjectName == null || subjectName.trim().isEmpty()) {
            subjectName = "Subject";
        }

        setupToolbar();
        loadTopics();
        setupListView();
        setupAutoComplete();
    }

    // ── Toolbar ───────────────────────────────────────────────────────────────

    private void setupToolbar() {
        Toolbar toolbar = findViewById(R.id.topic_toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(subjectName);
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        TextView subjectLabel = findViewById(R.id.topic_subject_label);
        subjectLabel.setText(subjectName);
    }

    // ── Topic data ────────────────────────────────────────────────────────────

    private void loadTopics() {
        List<String> mapped = TOPIC_MAP.get(subjectName);
        topicList = (mapped != null) ? new ArrayList<>(mapped) : buildDefaultTopics();
    }

    private List<String> buildDefaultTopics() {
        List<String> d = new ArrayList<>();
        d.add("Introduction");
        d.add("Core Concepts");
        d.add("Advanced Topics");
        d.add("Practice Questions");
        return d;
    }

    // ── ListView ──────────────────────────────────────────────────────────────

    private void setupListView() {
        topicListView = findViewById(R.id.topic_list_view);
        listAdapter   = new ArrayAdapter<>(this,
                R.layout.item_topic_row, R.id.topic_row_text, topicList);
        topicListView.setAdapter(listAdapter);

        topicListView.setOnItemClickListener((parent, view, position, id) -> {
            String topicName = topicList.get(position);
            String prefix    = subjectName.length() >= 2
                    ? subjectName.substring(0, 2).toUpperCase()
                    : subjectName.toUpperCase();
            String topicId   = prefix + "_" + position;

            Intent intent = new Intent(this, MockTestActivity.class);
            intent.putExtra(EXTRA_TOPIC_ID,   topicId);
            intent.putExtra(EXTRA_TOPIC_NAME, topicName);
            intent.putExtra(SubjectListActivity.EXTRA_SUBJECT_NAME, subjectName);
            startActivity(intent);
            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
        });
    }

    // ── AutoCompleteTextView ──────────────────────────────────────────────────

    private void setupAutoComplete() {
        AutoCompleteTextView searchView = findViewById(R.id.topic_search);
        ArrayAdapter<String> acAdapter  = new ArrayAdapter<>(this,
                android.R.layout.simple_dropdown_item_1line, topicList);
        searchView.setAdapter(acAdapter);
        searchView.setThreshold(1);

        searchView.setOnItemClickListener((parent, view, pos, id) -> {
            String chosen = (String) parent.getItemAtPosition(pos);
            int idx = topicList.indexOf(chosen);
            if (idx >= 0) topicListView.smoothScrollToPosition(idx);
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