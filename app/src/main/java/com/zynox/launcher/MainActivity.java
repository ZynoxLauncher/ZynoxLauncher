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
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {

    private LinearLayout root;
    private TextView logo;
    private Button playButton;
    private AnimatorSet pulseAnimator;

    private int purple = Color.rgb(155, 95, 255);
    private int white = Color.WHITE;
    private int muted = Color.rgb(175, 175, 195);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().setStatusBarColor(Color.rgb(12, 10, 25));
        getWindow().setNavigationBarColor(Color.rgb(12, 10, 25));

        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(22, 30, 22, 30);

        GradientDrawable background = new GradientDrawable(
                GradientDrawable.Orientation.TL_BR,
                new int[]{
                        Color.rgb(10, 8, 25),
                        Color.rgb(35, 15, 65),
                        Color.rgb(12, 10, 30)
                }
        );
        root.setBackground(background);

        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        scroll.addView(root);

        LinearLayout content = new LinearLayout(this);
        content.setOrientation(LinearLayout.VERTICAL);
        content.setGravity(Gravity.CENTER_HORIZONTAL);

        TextView topLabel = makeText(
                "MINECRAFT JAVA EDITION",
                12, muted, true
        );
        topLabel.setLetterSpacing(0.18f);
        content.addView(topLabel);

        logo = makeText("ZYNOX", 42, purple, true);
        logo.setTypeface(Typeface.create("sans-serif-black", Typeface.BOLD));
        logo.setPadding(0, 18, 0, 0);
        content.addView(logo);

        TextView subtitle = makeText("LAUNCHER", 17, white, true);
        subtitle.setLetterSpacing(0.35f);
        content.addView(subtitle);

        TextView description = makeText(
                "Your world. Your adventure.",
                14, muted, false
        );
        description.setPadding(0, 12, 0, 25);
        content.addView(description);

        LinearLayout playerCard = createCard();
        TextView playerTitle = makeText("PLAYER PROFILE", 12, purple, true);
        TextView playerName = makeText("Guest Player", 21, white, true);
        TextView playerInfo = makeText(
                "Offline profile • Not connected",
                12, muted, false
        );

        playerCard.addView(playerTitle);
        playerCard.addView(playerName);
        playerCard.addView(playerInfo);
        content.addView(playerCard);

        LinearLayout versionCard = createCard();
        TextView versionTitle = makeText("GAME VERSION", 12, purple, true);
        TextView versionName = makeText("Minecraft 1.12.2", 18, white, true);
        TextView versionInfo = makeText(
                "Version selection coming soon",
                12, muted, false
        );

        versionCard.addView(versionTitle);
        versionCard.addView(versionName);
        versionCard.addView(versionInfo);
        content.addView(versionCard);

        playButton = new Button(this);
        playButton.setText("▶   PLAY");
        playButton.setTextColor(white);
        playButton.setTextSize(19);
        playButton.setTypeface(null, Typeface.BOLD);
        playButton.setAllCaps(false);

        GradientDrawable playBackground = new GradientDrawable(
                GradientDrawable.Orientation.LEFT_RIGHT,
                new int[]{
                        Color.rgb(110, 55, 220),
                        Color.rgb(175, 85, 255)
                }
        );
        playBackground.setCornerRadius(28);
        playButton.setBackground(playBackground);

        LinearLayout.LayoutParams playParams =
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        65
                );
        playParams.setMargins(0, 22, 0, 22);
        content.addView(playButton, playParams);

        playButton.setOnClickListener(v -> {
            Toast.makeText(
                    this,
                    "Minecraft setup is not connected yet.",
                    Toast.LENGTH_LONG
            ).show();
            tapAnimation(v);
        });

        TextView toolsTitle = makeText("QUICK ACCESS", 13, muted, true);
        toolsTitle.setGravity(Gravity.START);
        toolsTitle.setPadding(3, 8, 0, 12);
        content.addView(toolsTitle);

        LinearLayout row1 = new LinearLayout(this);
        row1.setOrientation(LinearLayout.HORIZONTAL);

        row1.addView(shortcut("DOWNLOAD", "Get game files"));
        row1.addView(shortcut("SETTINGS", "Launcher options"));
        content.addView(row1);

        LinearLayout row2 = new LinearLayout(this);
        row2.setOrientation(LinearLayout.HORIZONTAL);

        row2.addView(shortcut("ACCOUNTS", "Player profiles"));
        row2.addView(shortcut("ABOUT", "About Zynox"));
        content.addView(row2);

        TextView footer = makeText(
                "ZYNOX LAUNCHER  •  VERSION 1.0",
                10, muted, false
        );
        footer.setPadding(0, 25, 0, 8);
        content.addView(footer);

        root.addView(content);
        setContentView(scroll);

        startEntranceAnimations();
        startPlayPulse();
    }

    private TextView makeText(
            String value, float size, int color, boolean bold
    ) {
        TextView text = new TextView(this);
        text.setText(value);
        text.setTextSize(size);
        text.setTextColor(color);
        text.setGravity(Gravity.CENTER);

        if (bold) {
            text.setTypeface(null, Typeface.BOLD);
        }

        return text;
    }

    private LinearLayout createCard() {
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(18, 16, 18, 16);

        GradientDrawable shape = new GradientDrawable();
        shape.setColor(Color.argb(90, 75, 55, 115));
        shape.setCornerRadius(22);
        shape.setStroke(1, Color.argb(110, 155, 95, 255));
        card.setBackground(shape);

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                );
        params.setMargins(0, 9, 0, 9);
        card.setLayoutParams(params);

        return card;
    }

    private TextView shortcut(String title, String subtitle) {
        TextView tile = makeText(
                title + "\n" + subtitle,
                13, white, true
        );
        tile.setPadding(5, 20, 5, 20);

        GradientDrawable shape = new GradientDrawable();
        shape.setColor(Color.argb(95, 65, 45, 105));
        shape.setCornerRadius(18);
        shape.setStroke(1, Color.argb(90, 155, 95, 255));
        tile.setBackground(shape);

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(
                        0,
                        LinearLayout.LayoutParams.WRAP_CONTENT,
                        1
                );
        params.setMargins(5, 5, 5, 5);
        tile.setLayoutParams(params);

        tile.setOnClickListener(v -> {
            tapAnimation(v);
            Toast.makeText(
                    this,
                    title + " section is coming soon.",
                    Toast.LENGTH_SHORT
            ).show();
        });

        return tile;
    }

    private void startEntranceAnimations() {
        logo.setAlpha(0f);
        logo.setScaleX(0.7f);
        logo.setScaleY(0.7f);

        logo.animate()
                .alpha(1f)
                .scaleX(1f)
                .scaleY(1f)
                .setDuration(900)
                .setInterpolator(new AccelerateDecelerateInterpolator())
                .start();
    }

    private void startPlayPulse() {
        ObjectAnimator scaleX =
                ObjectAnimator.ofFloat(playButton, "scaleX", 1f, 1.025f, 1f);
        ObjectAnimator scaleY =
                ObjectAnimator.ofFloat(playButton, "scaleY", 1f, 1.025f, 1f);

        pulseAnimator = new AnimatorSet();
        pulseAnimator.playTogether(scaleX, scaleY);
        pulseAnimator.setDuration(1400);
        pulseAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
        pulseAnimator.addListener(new android.animation.AnimatorListenerAdapter() {
            @Override
            public void onAnimationEnd(android.animation.Animator animation) {
                if (!isFinishing() && playButton != null) {
                    startPlayPulse();
                }
            }
        });
        pulseAnimator.start();
    }

    private void tapAnimation(View view) {
        view.animate()
                .scaleX(0.96f)
                .scaleY(0.96f)
                .setDuration(90)
                .withEndAction(() ->
                        view.animate()
                                .scaleX(1f)
                                .scaleY(1f)
                                .setDuration(100)
                                .start()
                )
                .start();
    }

    @Override
    protected void onDestroy() {
        if (pulseAnimator != null) {
            pulseAnimator.cancel();
        }
        super.onDestroy();
    }
}
