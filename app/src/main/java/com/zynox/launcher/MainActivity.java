package com.zynox.launcher;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER);
        root.setPadding(24, 24, 24, 24);
        root.setBackgroundColor(Color.rgb(13, 15, 30));

        TextView title = new TextView(this);
        title.setText("ZYNOX");
        title.setTextColor(Color.rgb(120, 80, 255));
        title.setTextSize(36);
        title.setGravity(Gravity.CENTER);

        TextView subtitle = new TextView(this);
        subtitle.setText("LAUNCHER");
        subtitle.setTextColor(Color.WHITE);
        subtitle.setTextSize(20);
        subtitle.setGravity(Gravity.CENTER);

        TextView edition = new TextView(this);
        edition.setText("Minecraft Java Edition");
        edition.setTextColor(Color.LTGRAY);
        edition.setTextSize(16);
        edition.setGravity(Gravity.CENTER);

        Button playButton = new Button(this);
        playButton.setText("PLAY");

        playButton.setOnClickListener(v ->
                edition.setText("Launcher is ready for setup!")
        );

        root.addView(title);
        root.addView(subtitle);
        root.addView(edition);

        LinearLayout.LayoutParams buttonParams =
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                );

        buttonParams.topMargin = 40;
        root.addView(playButton, buttonParams);

        setContentView(root);
    }
}
