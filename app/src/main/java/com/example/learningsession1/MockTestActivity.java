package com.example.learningsession1;

import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.example.learningsession1.utils.AnimationUtils;
import java.util.ArrayList;
import java.util.List;

/**
 * MockTestActivity
 *
 * Receives topicId and topicName via Intent.
 * Provides a difficulty Spinner (Easy / Medium / Hard).
 * Runs a 5-question MCQ quiz with live score.
 */
public class MockTestActivity extends AppCompatActivity {

    // ── Intent keys ───────────────────────────────────────────────────────────
    public static final String EXTRA_TOPIC_ID   = "extra_topic_id";
    public static final String EXTRA_TOPIC_NAME = "extra_topic_name";

    // ── State ─────────────────────────────────────────────────────────────────
    private String         topicId;
    private String         topicName;
    private String         difficulty      = "Easy";
    private int            currentQuestion = 0;
    private int            score           = 0;
    private List<Question> questions;

    // ── Views ─────────────────────────────────────────────────────────────────
    private TextView   tvTopic;
    private TextView   tvCounter;
    private TextView   tvScore;
    private TextView   tvQuestion;
    private RadioGroup rgOptions;
    private Button     btnNext;

    // ─────────────────────────────────────────────────────────────────────────
    //  Question model
    // ─────────────────────────────────────────────────────────────────────────

    private static class Question {
        final String   text;
        final String[] options;
        final int      correctIndex;
        Question(String text, String[] options, int correctIndex) {
            this.text         = text;
            this.options      = options;
            this.correctIndex = correctIndex;
        }
    }

    // ─────────────────────────────────────────────────────────────────────────
    //  Lifecycle
    // ─────────────────────────────────────────────────────────────────────────

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mock_test);

        // Receive extras — null-safe
        topicId   = getIntent().getStringExtra(TopicActivity.EXTRA_TOPIC_ID);
        topicName = getIntent().getStringExtra(TopicActivity.EXTRA_TOPIC_NAME);
        if (topicId   == null || topicId.trim().isEmpty())   topicId   = "GENERAL";
        if (topicName == null || topicName.trim().isEmpty()) topicName = "General Quiz";

        setupToolbar();
        bindViews();
        setupSpinner();
        buildQuestions();
        renderQuestion();
    }

    // ── Setup ─────────────────────────────────────────────────────────────────

    private void setupToolbar() {
        Toolbar toolbar = findViewById(R.id.mock_toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Mock Test");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
    }

    private void bindViews() {
        tvTopic    = findViewById(R.id.mock_topic_label);
        tvCounter  = findViewById(R.id.question_counter);
        tvScore    = findViewById(R.id.score_label);
        tvQuestion = findViewById(R.id.question_text);
        rgOptions  = findViewById(R.id.options_group);
        btnNext    = findViewById(R.id.btn_next);

        tvTopic.setText(topicName);
        btnNext.setOnClickListener(v ->
                AnimationUtils.scaleClick(v, this::evaluateAndAdvance));
    }

    private void setupSpinner() {
        Spinner spinner = findViewById(R.id.difficulty_spinner);
        final String[] levels = {"Easy", "Medium", "Hard"};

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this, R.layout.spinner_item, levels);
        adapter.setDropDownViewResource(R.layout.spinner_dropdown_item);
        spinner.setAdapter(adapter);

        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view,
                                       int position, long id) {
                difficulty      = levels[position];
                currentQuestion = 0;
                score           = 0;
                buildQuestions();
                renderQuestion();
                updateScore();
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) { /* no-op */ }
        });
    }

    // ── Questions ─────────────────────────────────────────────────────────────

    private void buildQuestions() {
        questions = new ArrayList<>();
        switch (difficulty) {
            case "Medium":
                questions.add(new Question(
                        "Which Article abolishes untouchability?",
                        new String[]{"Article 14","Article 17","Article 21","Article 32"}, 1));
                questions.add(new Question(
                        "Who presides over the Rajya Sabha?",
                        new String[]{"President","Speaker","Vice President","Prime Minister"}, 2));
                questions.add(new Question(
                        "Which amendment lowered the voting age to 18?",
                        new String[]{"42nd","44th","61st","73rd"}, 2));
                questions.add(new Question(
                        "NITI Aayog replaced which body in 2015?",
                        new String[]{"RBI","Planning Commission","Finance Commission","CBI"}, 1));
                questions.add(new Question(
                        "The Preamble was amended in which year?",
                        new String[]{"1976","1952","1966","1971"}, 0));
                break;
            case "Hard":
                questions.add(new Question(
                        "Anti-defection law is in which Schedule?",
                        new String[]{"Eighth","Ninth","Tenth","Eleventh"}, 2));
                questions.add(new Question(
                        "Article 356 relates to?",
                        new String[]{"President's Rule","Emergency","Finance","Citizenship"}, 0));
                questions.add(new Question(
                        "Concurrent List is in which Schedule?",
                        new String[]{"Fifth","Sixth","Seventh","Eighth"}, 2));
                questions.add(new Question(
                        "Who appoints the Chief Election Commissioner?",
                        new String[]{"PM","President","Vice President","Speaker"}, 1));
                questions.add(new Question(
                        "'You may have the body' — which writ?",
                        new String[]{"Mandamus","Certiorari","Habeas Corpus","Quo Warranto"}, 2));
                break;
            default: // Easy
                questions.add(new Question(
                        "Who is the Father of the Nation of India?",
                        new String[]{"Jawaharlal Nehru","Mahatma Gandhi","B.R. Ambedkar","Sardar Patel"}, 1));
                questions.add(new Question(
                        "Capital of India?",
                        new String[]{"Mumbai","Chennai","New Delhi","Kolkata"}, 2));
                questions.add(new Question(
                        "How many states does India have (2024)?",
                        new String[]{"28","29","30","31"}, 0));
                questions.add(new Question(
                        "Longest river in India?",
                        new String[]{"Yamuna","Godavari","Ganga","Brahmaputra"}, 2));
                questions.add(new Question(
                        "Indian Constitution came into effect on?",
                        new String[]{"15 Aug 1947","26 Jan 1950","2 Oct 1952","1 Dec 1949"}, 1));
                break;
        }
    }

    private void renderQuestion() {
        if (questions == null || questions.isEmpty()) return;
        if (currentQuestion >= questions.size()) { showResult(); return; }

        Question q = questions.get(currentQuestion);
        tvQuestion.setText(q.text);
        rgOptions.clearCheck();
        rgOptions.setVisibility(View.VISIBLE);
        btnNext.setVisibility(View.VISIBLE);

        int[] ids = {R.id.option_a, R.id.option_b, R.id.option_c, R.id.option_d};
        for (int i = 0; i < ids.length && i < q.options.length; i++) {
            RadioButton rb = findViewById(ids[i]);
            rb.setText(q.options[i]);
            rb.setEnabled(true);
        }
        tvCounter.setText("Q " + (currentQuestion + 1) + " / " + questions.size());
        btnNext.setText(currentQuestion == questions.size() - 1 ? "Finish" : "Next  →");
    }

    private void evaluateAndAdvance() {
        int checkedId = rgOptions.getCheckedRadioButtonId();
        if (checkedId == -1) {
            Toast.makeText(this, "Please select an answer", Toast.LENGTH_SHORT).show();
            return;
        }
        int[] ids = {R.id.option_a, R.id.option_b, R.id.option_c, R.id.option_d};
        int selected = -1;
        for (int i = 0; i < ids.length; i++) {
            if (checkedId == ids[i]) { selected = i; break; }
        }
        Question q = questions.get(currentQuestion);
        if (selected == q.correctIndex) {
            score++;
            Toast.makeText(this, "✓  Correct!", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this,
                    "✗  Correct answer: " + q.options[q.correctIndex],
                    Toast.LENGTH_SHORT).show();
        }
        updateScore();
        currentQuestion++;
        renderQuestion();
    }

    private void updateScore() {
        tvScore.setText("Score: " + score);
    }

    private void showResult() {
        tvQuestion.setText("Quiz Complete! 🎉\n\nYou scored "
                + score + " out of " + questions.size());
        rgOptions.setVisibility(View.GONE);
        btnNext.setVisibility(View.GONE);
        tvCounter.setText("Finished");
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