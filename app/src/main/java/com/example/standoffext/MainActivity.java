
package com.example.standoffext;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.*;

public class MainActivity extends Activity {
    LinearLayout content;
    int bg = Color.rgb(12,14,18);
    int panel = Color.rgb(27,30,38);
    int red = Color.rgb(220,45,55);

    public void onCreate(Bundle b) {
        super.onCreate(b);
        getWindow().setStatusBarColor(bg);
        getWindow().setNavigationBarColor(bg);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(1);
        root.setPadding(16,20,16,16);
        root.setBackgroundColor(bg);

        TextView title = new TextView(this);
        title.setText("STANDOFF EXT");
        title.setTextColor(Color.WHITE);
        title.setTextSize(26);
        title.setGravity(Gravity.CENTER);
        root.addView(title);

        LinearLayout tabs = new LinearLayout(this);
        String[] names = {"VISUALS","AIM","MISC","SETTINGS"};

        for(String name : names) {
            Button button = new Button(this);
            button.setText(name);
            button.setTextSize(10);
            tabs.addView(button,new LinearLayout.LayoutParams(0,65,1));
            button.setOnClickListener(v -> showTab(name));
        }

        root.addView(tabs);

        ScrollView scroll = new ScrollView(this);
        content = new LinearLayout(this);
        content.setOrientation(1);
        scroll.addView(content);
        root.addView(scroll,new LinearLayout.LayoutParams(-1,0,1));

        setContentView(root);
        showTab("VISUALS");
    }

    void showTab(String tab) {
        content.removeAllViews();

        TextView heading = new TextView(this);
        heading.setText(tab);
        heading.setTextColor(red);
        heading.setTextSize(22);
        heading.setPadding(10,20,10,20);
        content.addView(heading);

        if(tab.equals("VISUALS")) {
            addOption("Dark theme");
            addOption("Red interface");
            addOption("Compact layout");
        }

        if(tab.equals("AIM")) {
            addOption("Sensitivity tips");
            addOption("Training reminders");
        }

        if(tab.equals("MISC")) {
            addOption("Training timer");
            addOption("Break reminders");
        }

        if(tab.equals("SETTINGS")) {
            addOption("About application");
            addOption("Version 1.0");
        }
    }

    void addOption(String name) {
        Button b = new Button(this);
        b.setText("○  " + name);
        b.setTextColor(Color.WHITE);
        b.setBackgroundTintList(
            android.content.res.ColorStateList.valueOf(panel));
        content.addView(b);
        b.setOnClickListener(v -> {
            boolean on = b.getText().toString().startsWith("○");
            b.setText((on ? "●  " : "○  ") + name);
        });
    }
}
