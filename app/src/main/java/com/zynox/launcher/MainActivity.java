
package com.zynox.launcher;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {

    private int purple = Color.rgb(155, 95, 255);
    private int white = Color.WHITE;
    private int muted = Color.rgb(205, 195, 225);

    private int dp(float value) {
        return (int) (value * getResources()
                .getDisplayMetrics().density + 0.5f);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().setStatusBarColor(Color.rgb(12, 8, 27));
        getWindow().setNavigationBarColor(Color.rgb(12, 8, 27));

        FrameLayout screen = new FrameLayout(this);

        ImageView background = new ImageView(this);
        background.setImageResource(R.drawable.ender_dragon_bg);
        background.setScaleType(ImageView.ScaleType.CENTER_CROP);

        screen.addView(background, new FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT,
                FrameLayout.LayoutParams.MATCH_PARENT
        ));

        View shade = new View(this);
        shade.setBackgroundColor(Color.argb(145, 9, 5, 25));

        screen.addView(shade, new FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT,
                FrameLayout.LayoutParams.MATCH_PARENT
        ));

        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        scroll.setBackgroundColor(Color.TRANSPARENT);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(20), dp(20), dp(20), dp(24));

        scroll.addView(root);

        // HEADER

        LinearLayout header = new LinearLayout(this);
        header.setGravity(Gravity.CENTER_VERTICAL);
        header.setOrientation(LinearLayout.HORIZONTAL);

        TextView logo = text("ZYNOX", 30, white, true);
        logo.setTypeface(Typeface.create(
                "sans-serif-black", Typeface.BOLD
        ));

        header.addView(logo, new LinearLayout.LayoutParams(
                0, dp(55), 1
        ));

        TextView profile = text("◉  GUEST", 13, white, true);
        profile.setPadding(dp(12), dp(10), dp(12), dp(10));
        profile.setBackground(panel(
                Color.rgb(48, 30, 78), 14
        ));

        header.addView(profile);

        root.addView(header);

        TextView edition = text(
                "MINECRAFT JAVA EDITION",
                12, purple, true
        );
        edition.setLetterSpacing(0.16f);
        edition.setPadding(0, dp(4), 0, dp(25));
        root.addView(edition);

        // HERO SECTION

        TextView welcome = text(
                "WELCOME TO THE END",
                13, muted, true
        );
        welcome.setPadding(0, dp(18), 0, dp(5));
        root.addView(welcome);

        TextView heading = text(
                "ENTER A WORLD\nWITHOUT LIMITS",
                30, white, true
        );
        heading.setGravity(Gravity.START);
        heading.setLineSpacing(dp(3), 1f);
        root.addView(heading);

        TextView description = text(
                "Your Minecraft journey starts here.",
                13, muted, false
        );
        description.setGravity(Gravity.START);
        description.setPadding(0, dp(8), 0, dp(24));
        root.addView(description);

        // PLAYER CARD

        LinearLayout player = card();

        player.addView(text(
                "PLAYER PROFILE", 11, purple, true
        ));

        player.addView(text(
                "Guest Player", 21, white, true
        ));

        player.addView(text(
                "Offline profile  •  Not connected",
                12, muted, false
        ));

        root.addView(player);

        // VERSION CARD

        LinearLayout version = card();

        version.addView(text(
                "SELECTED VERSION", 11, purple, true
        ));

        version.addView(text(
                "Minecraft 1.12.2", 22, white, true
        ));

        version.addView(text(
                "Java Edition  •  Version manager coming soon",
                11, muted, false
        ));

        root.addView(version);

        // LAUNCH BUTTON

        TextView launch = text(
                "▶     LAUNCH GAME",
                19, white, true
        );

        launch.setPadding(
                dp(12), dp(19), dp(12), dp(19)
        );

        launch.setBackground(panel(
                Color.rgb(112, 62, 205), 18
        ));

        LinearLayout.LayoutParams launchParams =
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                );

        launchParams.setMargins(0, dp(22), 0, dp(28));
        root.addView(launch, launchParams);

        launch.setOnClickListener(v -> {
            Toast.makeText(
                    this,
                    "Game setup is coming soon!",
                    Toast.LENGTH_LONG
            ).show();
        });

        // QUICK ACCESS

        TextView quick = text(
                "QUICK ACCESS", 14, white, true
        );

        quick.setGravity(Gravity.START);
        quick.setPadding(0, 0, 0, dp(12));
        root.addView(quick);

        LinearLayout row1 = new LinearLayout(this);
        row1.setOrientation(LinearLayout.HORIZONTAL);

        row1.addView(tile("VERSIONS", "Game versions"));
        row1.addView(tile("MODS", "Add-ons"));

        root.addView(row1);

        LinearLayout row2 = new LinearLayout(this);
        row2.setOrientation(LinearLayout.HORIZONTAL);

        row2.addView(tile("SERVERS", "Multiplayer"));
        row2.addView(tile("SETTINGS", "Preferences"));

        LinearLayout.LayoutParams rowParams =
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                );

        rowParams.setMargins(0, dp(10), 0, 0);
        root.addView(row2, rowParams);

        // FOOTER

        TextView footer = text(
                "ZYNOX LAUNCHER  •  MOBILE EDITION",
                10, muted, false
        );

        footer.setPadding(0, dp(30), 0, dp(12));
        root.addView(footer);

        screen.addView(scroll);
        setContentView(screen);
    }

    private TextView text(
            String value,
            float size,
            int color,
            boolean bold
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

    private GradientDrawable panel(int color, int radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(dp(radius));
        return d;
    }

    private LinearLayout card() {
        LinearLayout c = new LinearLayout(this);
        c.setOrientation(LinearLayout.VERTICAL);

        c.setPadding(
                dp(17), dp(15), dp(17), dp(15)
        );

        c.setBackground(panel(
                Color.rgb(30, 20, 49), 17
        ));

        LinearLayout.LayoutParams p =
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                );

        p.setMargins(0, dp(7), 0, dp(7));
        c.setLayoutParams(p);

        return c;
    }

    private TextView tile(String title, String subtitle) {
        LinearLayout.LayoutParams p =
                new LinearLayout.LayoutParams(
                        0,
                        LinearLayout.LayoutParams.WRAP_CONTENT,
                        1
                );

        p.setMargins(dp(5), 0, dp(5), 0);

        TextView t = text(
                title + "\n" + subtitle,
                13, white, true
        );

        t.setPadding(
                dp(4), dp(19), dp(4), dp(19)
        );

        t.setBackground(panel(
                Color.rgb(38, 26, 61), 15
        ));

        t.setOnClickListener(v -> {
            Toast.makeText(
                    this,
                    title + " feature coming soon.",
                    Toast.LENGTH_SHORT
            ).show();
        });

        t.setLayoutParams(p);
        return t;
    }
}
