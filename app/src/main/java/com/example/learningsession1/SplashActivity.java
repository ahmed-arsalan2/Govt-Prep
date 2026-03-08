package com.example.learningsession1;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

/**
 * SplashActivity
 *
 * Entry point of the LearningSession1 application.
 *
 * - Displays a full-screen splash with logo, title, and tagline.
 * - Runs a property-based scale + fade animation on the logo.
 * - Automatically navigates to DashboardActivity after 2 seconds.
 * - Back navigation is completely disabled.
 */
public class SplashActivity extends AppCompatActivity {

    /** Delay before navigating to the Dashboard (milliseconds). */
    private static final int SPLASH_DELAY_MS = 2000;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Remove the status bar for a full-screen effect
        getWindow().setFlags(
                WindowManager.LayoutParams.FLAG_FULLSCREEN,
                WindowManager.LayoutParams.FLAG_FULLSCREEN
        );

        setContentView(R.layout.activity_splash);

        // Bind views
        ImageView logoView    = findViewById(R.id.splash_logo);
        TextView  titleView   = findViewById(R.id.splash_title);
        TextView  taglineView = findViewById(R.id.splash_tagline);

        // Run entrance animation
        runSplashAnimation(logoView, titleView, taglineView);

        // Schedule navigation to Dashboard
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            startActivity(new Intent(SplashActivity.this, DashboardActivity.class));
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
        }, SPLASH_DELAY_MS);
    }

    /**
     * Builds and plays the splash entrance AnimatorSet.
     *
     * Logo    : scaleX/scaleY 0.2 → 1.0, alpha 0 → 1  (700 ms)
     * Title   : translationY 60 → 0, alpha 0 → 1       (500 ms, start 550 ms)
     * Tagline : alpha 0 → 1                             (500 ms, start 900 ms)
     */
    private void runSplashAnimation(ImageView logo, TextView title, TextView tagline) {

        // ── Logo ──────────────────────────────────────────────────────────────
        logo.setScaleX(0.2f);
        logo.setScaleY(0.2f);
        logo.setAlpha(0f);
        ObjectAnimator logoSX = ObjectAnimator.ofFloat(logo, "scaleX", 0.2f, 1f);
        ObjectAnimator logoSY = ObjectAnimator.ofFloat(logo, "scaleY", 0.2f, 1f);
        ObjectAnimator logoA  = ObjectAnimator.ofFloat(logo, "alpha",  0f,   1f);
        logoSX.setDuration(700);
        logoSY.setDuration(700);
        logoA.setDuration(700);

        // ── Title ─────────────────────────────────────────────────────────────
        title.setTranslationY(60f);
        title.setAlpha(0f);
        ObjectAnimator titleTY = ObjectAnimator.ofFloat(title, "translationY", 60f, 0f);
        ObjectAnimator titleA  = ObjectAnimator.ofFloat(title, "alpha", 0f, 1f);
        titleTY.setDuration(500);
        titleA.setDuration(500);
        titleTY.setStartDelay(550);
        titleA.setStartDelay(550);

        // ── Tagline ───────────────────────────────────────────────────────────
        tagline.setAlpha(0f);
        ObjectAnimator taglineA = ObjectAnimator.ofFloat(tagline, "alpha", 0f, 1f);
        taglineA.setDuration(500);
        taglineA.setStartDelay(900);

        // ── Play all together ─────────────────────────────────────────────────
        AnimatorSet animSet = new AnimatorSet();
        animSet.playTogether(logoSX, logoSY, logoA, titleTY, titleA, taglineA);
        animSet.start();
    }

    /** Back navigation disabled on splash. */
    @Override
    public void onBackPressed() {
        // Intentionally empty.
    }
}