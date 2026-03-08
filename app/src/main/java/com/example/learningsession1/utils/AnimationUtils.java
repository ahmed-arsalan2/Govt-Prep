package com.example.learningsession1.utils;

import android.content.Context;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.LayoutAnimationController;
import androidx.recyclerview.widget.RecyclerView;
import com.example.learningsession1.R;

/**
 * AnimationUtils
 *
 * Centralised, reusable animation helper methods.
 * All methods are static; this class should never be instantiated.
 *
 * Methods:
 *   fadeIn()                - Fades a view to full opacity.
 *   fadeOut()               - Fades a view to transparent, then hides it.
 *   scaleClick()            - Brief scale-down/up "press" feedback on any view.
 *   slideInFromRight()      - Translates a view in from the right.
 *   slideInFromBottom()     - Translates a view up from below.
 *   pulse()                 - Quick pulse scale on a view (badge highlight).
 *   slideInLayoutAnimation()- LayoutAnimationController for RecyclerView stagger.
 *   runLayoutAnimation()    - Re-triggers the stagger on an existing RecyclerView.
 */
public class AnimationUtils {

    /** Private constructor — utility class, never instantiated. */
    private AnimationUtils() {}

    // ─────────────────────────────────────────────────────────────────────────
    //  View-level animations
    // ─────────────────────────────────────────────────────────────────────────

    /**
     * Fades a view in from alpha 0 to 1 over [durationMs] milliseconds.
     * Ensures the view is VISIBLE before animating.
     */
    public static void fadeIn(View view, int durationMs) {
        view.setAlpha(0f);
        view.setVisibility(View.VISIBLE);
        view.animate()
                .alpha(1f)
                .setDuration(durationMs)
                .start();
    }

    /**
     * Fades a view out to alpha 0, then sets visibility to GONE.
     */
    public static void fadeOut(View view, int durationMs) {
        view.animate()
                .alpha(0f)
                .setDuration(durationMs)
                .withEndAction(() -> view.setVisibility(View.GONE))
                .start();
    }

    /**
     * Provides brief scale-down (0.93) → scale-up (1.0) press feedback on
     * any view. Executes [onComplete] after the animation finishes.
     *
     * Typical use: card or button tap feedback before starting a new Activity.
     */
    public static void scaleClick(View view, Runnable onComplete) {
        view.animate()
                .scaleX(0.93f)
                .scaleY(0.93f)
                .setDuration(80)
                .withEndAction(() ->
                        view.animate()
                                .scaleX(1f)
                                .scaleY(1f)
                                .setDuration(80)
                                .withEndAction(onComplete)
                                .start()
                )
                .start();
    }

    /**
     * Slides a view in from the right (translateX 300 → 0) + fades in.
     */
    public static void slideInFromRight(View view, int durationMs) {
        view.setTranslationX(300f);
        view.setAlpha(0f);
        view.animate()
                .translationX(0f)
                .alpha(1f)
                .setDuration(durationMs)
                .start();
    }

    /**
     * Slides a view in from the bottom (translateY 200 → 0) + fades in.
     */
    public static void slideInFromBottom(View view, int durationMs) {
        view.setTranslationY(200f);
        view.setAlpha(0f);
        view.animate()
                .translationY(0f)
                .alpha(1f)
                .setDuration(durationMs)
                .start();
    }

    /**
     * Quick pulse: scale 1 → 1.12 → 1. Useful for score/badge highlights.
     */
    public static void pulse(View view) {
        view.animate()
                .scaleX(1.12f)
                .scaleY(1.12f)
                .setDuration(140)
                .withEndAction(() ->
                        view.animate()
                                .scaleX(1f)
                                .scaleY(1f)
                                .setDuration(140)
                                .start()
                )
                .start();
    }

    // ─────────────────────────────────────────────────────────────────────────
    //  RecyclerView layout animation
    // ─────────────────────────────────────────────────────────────────────────

    /**
     * Creates a LayoutAnimationController that staggers item_slide_in.xml
     * across RecyclerView children (offset = 15 % per item).
     *
     * Usage: recyclerView.setLayoutAnimation(AnimationUtils.slideInLayoutAnimation(context));
     */
    public static LayoutAnimationController slideInLayoutAnimation(Context context) {
        Animation animation = android.view.animation.AnimationUtils
                .loadAnimation(context, R.anim.item_slide_in);
        return new LayoutAnimationController(animation, 0.15f);
    }

    /**
     * Re-triggers the slide-in stagger on an already-displayed RecyclerView.
     * Useful after adding the first item to an empty list.
     */
    public static void runLayoutAnimation(RecyclerView recyclerView, Context context) {
        recyclerView.setLayoutAnimation(slideInLayoutAnimation(context));
        if (recyclerView.getAdapter() != null) {
            recyclerView.getAdapter().notifyDataSetChanged();
        }
        recyclerView.scheduleLayoutAnimation();
    }
}