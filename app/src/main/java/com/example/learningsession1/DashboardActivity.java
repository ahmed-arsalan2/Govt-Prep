package com.example.learningsession1;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;
import com.example.learningsession1.utils.AnimationUtils;

/**
 * DashboardActivity
 *
 * Main hub of LearningSession1.
 *
 * - Toolbar with Search and Settings menu icons.
 * - Four navigation cards: Subjects, Mock Test, Notes, Progress.
 * - Toolbar fades in on entry via AnimationUtils.
 * - Card taps show scale-click feedback before navigating.
 */
public class DashboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        setupToolbar();
        setupCards();
    }

    // ── Toolbar ───────────────────────────────────────────────────────────────

    private void setupToolbar() {
        Toolbar toolbar = findViewById(R.id.dashboard_toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(R.string.app_name);
        }
        AnimationUtils.fadeIn(toolbar, 450);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.dashboard_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.action_search) {
            Toast.makeText(this, "Search", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.action_settings) {
            Toast.makeText(this, "Settings", Toast.LENGTH_SHORT).show();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    // ── Dashboard Cards ───────────────────────────────────────────────────────

    private void setupCards() {
        CardView cardSubjects = findViewById(R.id.card_subjects);
        CardView cardMock     = findViewById(R.id.card_mock_test);
        CardView cardNotes    = findViewById(R.id.card_notes);
        CardView cardProgress = findViewById(R.id.card_progress);

        cardSubjects.setOnClickListener(v ->
                AnimationUtils.scaleClick(v, () -> {
                    startActivity(new Intent(this, SubjectListActivity.class));
                    overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                }));

        cardMock.setOnClickListener(v ->
                AnimationUtils.scaleClick(v, () -> {
                    startActivity(new Intent(this, MockTestActivity.class));
                    overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                }));

        cardNotes.setOnClickListener(v ->
                AnimationUtils.scaleClick(v, () -> {
                    startActivity(new Intent(this, NotesActivity.class));
                    overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                }));

        cardProgress.setOnClickListener(v ->
                AnimationUtils.scaleClick(v, () ->
                        Toast.makeText(this, "Progress — Coming Soon!", Toast.LENGTH_SHORT).show()));
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
    }
}