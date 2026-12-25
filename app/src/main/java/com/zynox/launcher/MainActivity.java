
package com.zynox.launcher;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.animation.ObjectAnimator;
import android.animation.AnimatorSet;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {

    private int purple = Color.rgb(170, 105, 255);
    private int white = Color.WHITE;
    private int muted = Color.rgb(180, 175, 205);

    private TextView logo;
    private TextView playButton;
    private AnimatorSet pulseAnimator;
    private boolean activityDestroyed = false;

    private int dp(float value) {
        return (int) (value * getResources()
                .getDisplayMetrics().density + 0.5f);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().setStatusBarColor(Color.rgb(10, 7, 23));
        getWindow().setNavigationBarColor(Color.rgb(10, 7, 23));

        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        scroll.setBackground(makeGradient(
                Color.rgb(9, 6, 23),
                Color.rgb(40, 15, 75),
                Color.rgb(12, 9, 30)
        ));

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(20), dp(24), dp(20), dp(24));
        root.setGravity(Gravity.CENTER_HORIZONTAL);

        scroll.addView(root);

        TextView top = text(
                "THE NEXT GENERATION LAUNCHER",
                11, purple, true
        );
        top.setLetterSpacing(0.15f);
        root.addView(top);

        logo = text("ZYNOX", 48, white, true);
        logo.setTypeface(Typeface.create(
                "sans-serif-black", Typeface.BOLD
        ));
        logo.setPadding(0, dp(22), 0, 0);
        root.addView(logo);

        TextView subtitle = text(
                "MINECRAFT JAVA EDITION",
                13, purple, true
        );
        subtitle.setLetterSpacing(0.16f);
        subtitle.setPadding(0, 0, 0, dp(22));
        root.addView(subtitle);

        TextView banner = text(
                "ENTER A WORLD WITHOUT LIMITS",
                16, white, true
        );
        banner.setPadding(
                dp(12), dp(42), dp(12), dp(42)
        );
        banner.setBackground(makeCard(
                Color.argb(125, 75, 35, 125),
                24,
                Color.argb(180, 160, 95, 255)
        ));
        addMargin(root, banner, 0, 8, 0, 18);

        LinearLayout profile = card();
        profile.addView(text(
                "PLAYER PROFILE", 11, purple, true
        ));
        profile.addView(text(
                "Guest Player", 21, white, true
        ));
        profile.addView(text(
                "Offline profile  •  Not connected",
                12, muted, false
        ));
        root.addView(profile);

        LinearLayout version = card();
        version.addView(text(
                "SELECTED VERSION", 11, purple, true
        ));
        version.addView(text(
                "Minecraft 1.12.2", 20, white, true
        ));
        version.addView(text(
                "Version manager coming soon",
                12, muted, false
        ));
        addMargin(root, version, 0, 10, 0, 0);

        playButton = text("▶     PLAY", 21, white, true);
        playButton.setTypeface(null, Typeface.BOLD);
        playButton.setPadding(
                dp(10), dp(19), dp(10), dp(19)
        );
        playButton.setBackground(makeCard(
                Color.rgb(135, 65, 235),
                24,
                Color.rgb(205, 155, 255)
        ));

        playButton.setOnClickListener(v -> {
            tap(v);
            Toast.makeText(
                    this,
                    "Minecraft setup is coming soon!",
                    Toast.LENGTH_LONG
            ).show();
        });

        addMargin(root, playButton, 0, 24, 0, 22);

        TextView quick = text(
                "QUICK ACCESS", 13, muted, true
        );
        quick.setGravity(Gravity.START);
        root.addView(quick);

        LinearLayout row1 = new LinearLayout(this);
        row1.setOrientation(LinearLayout.HORIZONTAL);
        row1.addView(tile("DOWNLOAD", "Game files"));
        row1.addView(tile("SETTINGS", "Preferences"));
        addMargin(root, row1, 0, 12, 0, 0);

        LinearLayout row2 = new LinearLayout(this);
        row2.setOrientation(LinearLayout.HORIZONTAL);
        row2.addView(tile("ACCOUNTS", "Profiles"));
        row2.addView(tile("ABOUT", "Zynox info"));
        addMargin(root, row2, 0, 10, 0, 0);

        TextView footer = text(
                "ZYNOX LAUNCHER  •  VERSION 2.0",
                10, muted, false
        );
        footer.setPadding(0, dp(26), 0, dp(10));
        root.addView(footer);

        setContentView(scroll);

        entrance();
        pulse();
    }

    private TextView text(
            String value, float size, int color, boolean bold
    ) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        t.setGravity(Gravity.CENTER);

        if (bold) {
            t.setTypeface(null, Typeface.BOLD);
        }

        return t;
    }

    private GradientDrawable makeGradient(
            int a, int b, int c
    ) {
        return new GradientDrawable(
                GradientDrawable.Orientation.TL_BR,
                new int[]{a, b, c}
        );
    }

    private GradientDrawable makeCard(
            int color, int radius, int stroke
    ) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(dp(radius));
        d.setStroke(dp(1), stroke);
        return d;
    }

    private LinearLayout card() {
        LinearLayout c = new LinearLayout(this);
        c.setOrientation(LinearLayout.VERTICAL);
        c.setPadding(
                dp(18), dp(16), dp(18), dp(16)
        );
        c.setBackground(makeCard(
                Color.argb(105, 75, 55, 115),
                20,
                Color.argb(150, 155, 95, 255)
        ));

        LinearLayout.LayoutParams p =
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                );

        p.setMargins(0, dp(8), 0, dp(8));
        c.setLayoutParams(p);

        return c;
    }

    private TextView tile(String title, String sub) {
        TextView t = text(
                title + "\n" + sub, 13, white, true
        );

        t.setPadding(
                dp(4), dp(22), dp(4), dp(22)
        );

        t.setBackground(makeCard(
                Color.argb(105, 75, 45, 115),
                18,
                Color.argb(130, 155, 95, 255)
        ));

        LinearLayout.LayoutParams p =
                new LinearLayout.LayoutParams(
                        0,
                        LinearLayout.LayoutParams.WRAP_CONTENT,
                        1
                );

        p.setMargins(dp(5), 0, dp(5), 0);
        t.setLayoutParams(p);

        t.setOnClickListener(v -> {
            tap(v);
            Toast.makeText(
                    this,
                    title + " is coming soon.",
                    Toast.LENGTH_SHORT
            ).show();
        });

        return t;
    }

    private void addMargin(
            LinearLayout parent,
            View child,
            int left, int top, int right, int bottom
    ) {
        LinearLayout.LayoutParams p =
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                );

        p.setMargins(
                dp(left), dp(top), dp(right), dp(bottom)
        );

        parent.addView(child, p);
    }

    private void entrance() {
        logo.setAlpha(0f);
        logo.setScaleX(0.75f);
        logo.setScaleY(0.75f);

        logo.animate()
                .alpha(1f)
                .scaleX(1f)
                .scaleY(1f)
                .setDuration(850)
                .setInterpolator(
                        new AccelerateDecelerateInterpolator()
                )
                .start();
    }

    private void pulse() {
        if (activityDestroyed || playButton == null) {
            return;
        }

        ObjectAnimator x = ObjectAnimator.ofFloat(
                playButton, "scaleX", 1f, 1.02f, 1f
        );

        ObjectAnimator y = ObjectAnimator.ofFloat(
                playButton, "scaleY", 1f, 1.02f, 1f
        );

        pulseAnimator = new AnimatorSet();
        pulseAnimator.playTogether(x, y);
        pulseAnimator.setDuration(1400);
        pulseAnimator.setInterpolator(
                new AccelerateDecelerateInterpolator()
        );

        pulseAnimator.addListener(
                new android.animation.AnimatorListenerAdapter() {

                    private boolean cancelled = false;

                    @Override
                    public void onAnimationCancel(
                            android.animation.Animator animation
                    ) {
                        cancelled = true;
                    }

                    @Override
                    public void onAnimationEnd(
                            android.animation.Animator animation
                    ) {
                        if (!cancelled && !activityDestroyed) {
                            pulse();
                        }
                    }
                }
        );

        pulseAnimator.start();
    }

    private void tap(View v) {
        v.animate()
                .scaleX(0.96f)
                .scaleY(0.96f)
                .setDuration(90)
                .withEndAction(() ->
                        v.animate()
                                .scaleX(1f)
                                .scaleY(1f)
                                .setDuration(100)
                                .start()
                )
                .start();
    }

    @Override
    protected void onDestroy() {
        activityDestroyed = true;

        if (pulseAnimator != null) {
            pulseAnimator.cancel();
            pulseAnimator = null;
        }

        super.onDestroy();
    }
}
