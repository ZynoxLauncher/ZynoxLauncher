
package com.zynox.launcher;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.SharedPreferences;
import android.widget.EditText;
import android.app.AlertDialog;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import com.zynox.launcher.version.VersionInfo;
import com.zynox.launcher.version.VersionManager;
import java.util.List;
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

    private VersionManager versionManager = new VersionManager();
    private String selectedVersion = "1.12.2";
    private TextView selectedVersionText;
    private SharedPreferences preferences;
    private SharedPreferences settingsPreferences;
    private String guestName = "Guest Player";
    private TextView guestNameText;
    private TextView profileNameText;


    private String detectAutoProfile() {
        ActivityManager manager = (ActivityManager) getSystemService(ACTIVITY_SERVICE);
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        manager.getMemoryInfo(memoryInfo);
        double totalRamGb = memoryInfo.totalMem / (1024.0 * 1024.0 * 1024.0);

        if (totalRamGb <= 3) {
            return "Low";
        } else if (totalRamGb <= 6) {
            return "Balanced";
        } else {
            return "High";
        }
    }

    private int dp(float value) {
        return (int) (value * getResources()
                .getDisplayMetrics().density + 0.5f);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        preferences = getSharedPreferences("ZynoxGuest", MODE_PRIVATE);
        settingsPreferences = getSharedPreferences("ZynoxSettings", MODE_PRIVATE);
        guestName = preferences.getString("guest_name", "Guest Player");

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

        profileNameText = text("◉  " + guestName.toUpperCase(), 13, white, true);
        profileNameText.setPadding(dp(12), dp(10), dp(12), dp(10));
        profileNameText.setBackground(panel(
                Color.rgb(48, 30, 78), 14
        ));

        header.addView(profileNameText);
        profileNameText.setOnClickListener(v -> showGuestNameDialog());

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

        guestNameText = text(
                guestName, 21, white, true
        );
        player.addView(guestNameText);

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

        selectedVersionText = text(
                "Minecraft " + selectedVersion, 22, white, true
        );
        version.addView(selectedVersionText);

        version.addView(text(
                "Java Edition  •  Version manager ready",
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

    @Override
    protected void onDestroy() {
        super.onDestroy();
        versionManager.close();
    }

    private void showSettings() {
        ActivityManager manager =
                (ActivityManager) getSystemService(ACTIVITY_SERVICE);
        ActivityManager.MemoryInfo info = new ActivityManager.MemoryInfo();
        manager.getMemoryInfo(info);

        double totalRam = info.totalMem /
                (1024.0 * 1024.0 * 1024.0);
        String suggested = detectAutoProfile();
        String current = settingsPreferences.getString(
                "performance_profile", "Auto"
        );

        LinearLayout content = new LinearLayout(this);
        content.setOrientation(LinearLayout.VERTICAL);
        content.setPadding(dp(18), dp(18), dp(18), dp(24));
        content.setBackgroundColor(Color.rgb(16, 10, 30));

        TextView heading = text("ZYNOX SETTINGS", 23, white, true);
        heading.setGravity(Gravity.START);
        content.addView(heading);

        TextView subtitle = text(
                "Configure your launcher", 13, muted, false
        );
        subtitle.setGravity(Gravity.START);
        content.addView(subtitle);

        LinearLayout performance = card();
        performance.addView(text(
                "PERFORMANCE PROFILE", 16, purple, true
        ));
        performance.addView(text(
                "Device RAM: " +
                String.format(java.util.Locale.US, "%.1f", totalRam) +
                " GB\nAuto recommendation: " + suggested,
                13, muted, false
        ));

        TextView status = text(
                "Current profile: " + current, 14, white, true
        );
        status.setPadding(0, dp(12), 0, dp(10));
        performance.addView(status);

        String[] profiles = {"Auto", "Low", "Balanced", "High"};

        for (String profile : profiles) {
            TextView option = text(profile, 14, white, true);
            option.setPadding(dp(12), dp(13), dp(12), dp(13));
            option.setBackground(panel(
                    profile.equals(current)
                            ? Color.rgb(92, 53, 150)
                            : Color.rgb(43, 31, 63),
                    12
            ));

            LinearLayout.LayoutParams params =
                    new LinearLayout.LayoutParams(
                            LinearLayout.LayoutParams.MATCH_PARENT,
                            LinearLayout.LayoutParams.WRAP_CONTENT
                    );
            params.setMargins(0, dp(4), 0, dp(4));
            performance.addView(option, params);

            option.setOnClickListener(v -> {
                settingsPreferences.edit()
                        .putString("performance_profile", profile)
                        .apply();
                status.setText("Current profile: " + profile);
                Toast.makeText(
                        this, "Profile saved: " + profile,
                        Toast.LENGTH_SHORT
                ).show();
            });
        }
        content.addView(performance);

        LinearLayout javaCard = card();
        javaCard.addView(text(
                "JAVA COMPATIBILITY", 16, purple, true
        ));
        javaCard.addView(text(
                "Selected version: Minecraft " + selectedVersion +
                "\nRuntime installation and compatibility checks " +
                "are not connected yet.",
                13, muted, false
        ));
        content.addView(javaCard);

        LinearLayout graphics = card();
        graphics.addView(text("GRAPHICS", 16, purple, true));
        graphics.addView(text(
                "Graphics settings are not connected to the game engine yet.",
                13, muted, false
        ));
        content.addView(graphics);

        LinearLayout controls = card();
        controls.addView(text("CONTROLS", 16, purple, true));
        controls.addView(text(
                "Touch-control settings are not connected yet.",
                13, muted, false
        ));
        content.addView(controls);

        LinearLayout advanced = card();
        advanced.addView(text("ADVANCED", 16, purple, true));

        TextView reset = text(
                "RESET PERFORMANCE PROFILE", 13, white, true
        );
        reset.setPadding(dp(10), dp(14), dp(10), dp(14));
        reset.setBackground(panel(Color.rgb(65, 38, 75), 12));
        advanced.addView(reset);
        content.addView(advanced);

        reset.setOnClickListener(v ->
                new AlertDialog.Builder(this)
                        .setTitle("Reset profile?")
                        .setMessage("Performance profile will return to Auto.")
                        .setNegativeButton("Cancel", null)
                        .setPositiveButton("Reset", (d, which) -> {
                            settingsPreferences.edit()
                                    .remove("performance_profile")
                                    .apply();
                            status.setText("Current profile: Auto");
                            Toast.makeText(
                                    this, "Profile reset.",
                                    Toast.LENGTH_SHORT
                            ).show();
                        })
                        .show()
        );

        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        scroll.addView(content);

        AlertDialog dialog = new AlertDialog.Builder(this)
                .setView(scroll)
                .setNegativeButton("Close", null)
                .create();

        dialog.show();

        if (dialog.getWindow() != null) {
            dialog.getWindow().setLayout(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.MATCH_PARENT
            );
            dialog.getWindow().setBackgroundDrawable(
                    panel(Color.rgb(16, 10, 30), 0)
            );
        }
    }
    private void showGuestNameDialog() {
        EditText input = new EditText(this);
        input.setSingleLine(true);
        input.setText(guestName);
        input.setSelection(input.length());
        input.setHint("Enter guest name");

        new AlertDialog.Builder(this)
                .setTitle("Guest Profile")
                .setMessage("Choose your offline player name.")
                .setView(input)
                .setNegativeButton("Cancel", null)
                .setPositiveButton("Save", (dialog, which) -> {
                    String newName = input.getText().toString().trim();

                    if (!newName.matches("[A-Za-z0-9_]{1,16}")) {
                        Toast.makeText(this, "Use 1-16 letters, numbers or underscore.", Toast.LENGTH_LONG).show();
                        return;
                    }

                    guestName = newName;
                    preferences.edit().putString("guest_name", guestName).apply();
                    profileNameText.setText("◉  " + guestName.toUpperCase());
                    guestNameText.setText(guestName);

                    Toast.makeText(this, "Guest name saved!", Toast.LENGTH_SHORT).show();
                })
                .show();
    }

    private void loadVersions() {
        Toast.makeText(this, "Loading Minecraft versions...", Toast.LENGTH_SHORT).show();

        versionManager.fetchVersions(new VersionManager.VersionCallback() {
            @Override
            public void onSuccess(List<VersionInfo> versions) {
                if (!isFinishing() && !isDestroyed()) { showVersionDialog(versions); }
            }

            @Override
            public void onError(String message) {
                if (!isFinishing() && !isDestroyed()) { Toast.makeText(MainActivity.this, "Version loading failed: " + message, Toast.LENGTH_LONG).show(); }
            }
        });
    }

    private void showVersionDialog(List<VersionInfo> versions) {
        if (versions == null || versions.isEmpty()) {
            Toast.makeText(this, "No Minecraft versions found.", Toast.LENGTH_LONG).show();
            return;
        }

        ArrayAdapter<VersionInfo> adapter = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_item, versions
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

        Spinner spinner = new Spinner(this);
        spinner.setAdapter(adapter);

        for (int i = 0; i < versions.size(); i++) {
            if (versions.get(i).getId().equals(selectedVersion)) {
                spinner.setSelection(i);
                break;
            }
        }

        new AlertDialog.Builder(this)
                .setTitle("Select Minecraft Version")
                .setView(spinner)
                .setNegativeButton("Cancel", null)
                .setPositiveButton("Select", (dialog, which) -> {
                    VersionInfo selected = (VersionInfo) spinner.getSelectedItem();
                    if (selected != null) {
                        selectedVersion = selected.getId();
                        selectedVersionText.setText("Minecraft " + selectedVersion);
                        Toast.makeText(this, "Selected " + selectedVersion, Toast.LENGTH_SHORT).show();
                    }
                })
                .show();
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
            if (title.equals("VERSIONS")) {
                loadVersions();
            } else if (title.equals("SETTINGS")) {
                showSettings();
            } else {
                Toast.makeText(this, title + " feature coming soon.", Toast.LENGTH_SHORT).show();
            }
        });

        t.setLayoutParams(p);
        return t;
    }
}
