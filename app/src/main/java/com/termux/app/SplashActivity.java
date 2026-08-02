package com.termux.app;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.view.Gravity;
import android.graphics.Color;
import android.graphics.Typeface;

public class SplashActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setBackgroundColor(Color.BLACK);

        TextView title = new TextView(this);
        title.setText("SHAYAN TERMINAL");
        title.setTextColor(Color.GREEN);
        title.setTextSize(28);
        title.setTypeface(Typeface.DEFAULT_BOLD);

        TextView dev = new TextView(this);
        dev.setText("\nDeveloper: Shayan");
        dev.setTextColor(Color.WHITE);
        dev.setTextSize(18);

        TextView credit = new TextView(this);
        credit.setText("Credits: Shayan");
        credit.setTextColor(Color.LTGRAY);
        credit.setTextSize(16);

        layout.addView(title);
        layout.addView(dev);
        layout.addView(credit);

        setContentView(layout);

        new Handler().postDelayed(() -> {
            startActivity(new Intent(SplashActivity.this, TermuxActivity.class));
            finish();
        }, 3000);
    }
}