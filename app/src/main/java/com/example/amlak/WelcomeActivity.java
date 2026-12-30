package com.example.amlak;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.view.Gravity;
import android.view.View;
import android.widget.*;

public class WelcomeActivity extends Activity {
    private final Handler handler = new Handler();
    private final Runnable openMain = () -> {
        startActivity(new Intent(WelcomeActivity.this, MainActivity.class));
        finish();
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
    };

    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        getWindow().setStatusBarColor(0xFF080B10);
        getWindow().setNavigationBarColor(0xFF080B10);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(1);
        root.setGravity(Gravity.CENTER);
        root.setPadding(dp(28), dp(28), dp(28), dp(28));
        root.setBackground(new GradientDrawable(
            GradientDrawable.Orientation.TL_BR,
            new int[]{0xFF101923, 0xFF080B10, 0xFF17130D}
        ));

        View topSpace = new View(this);
        root.addView(topSpace, new LinearLayout.LayoutParams(-1, 0, 1));

        ImageView logo = new ImageView(this);
        int id = getResources().getIdentifier("ramsar_welcome", "drawable", getPackageName());
        if (id != 0) logo.setImageResource(id);
        logo.setScaleType(ImageView.ScaleType.FIT_CENTER);
        root.addView(logo, new LinearLayout.LayoutParams(-1, dp(190)));

        TextView welcome = new TextView(this);
        welcome.setText("WELCOME TO");
        welcome.setTextColor(0xFFD9BD86);
        welcome.setTextSize(13);
        welcome.setGravity(Gravity.CENTER);
        welcome.setLetterSpacing(.24f);
        welcome.setPadding(0, dp(22), 0, dp(5));
        root.addView(welcome);

        TextView brand = new TextView(this);
        brand.setText("RAMSAR CITY");
        brand.setTextColor(0xFFF0D18D);
        brand.setTextSize(32);
        brand.setTypeface(Typeface.SERIF, Typeface.BOLD);
        brand.setGravity(Gravity.CENTER);
        brand.setLetterSpacing(.06f);
        root.addView(brand);

        TextView tagline = new TextView(this);
        tagline.setText("LUXURY REAL ESTATE");
        tagline.setTextColor(0xFFB8A47C);
        tagline.setTextSize(10);
        tagline.setLetterSpacing(.2f);
        tagline.setGravity(Gravity.CENTER);
        tagline.setPadding(0, dp(8), 0, 0);
        root.addView(tagline);

        View bottomSpace = new View(this);
        root.addView(bottomSpace, new LinearLayout.LayoutParams(-1, 0, 1));

        setContentView(root);
        handler.postDelayed(openMain, 2000);
    }

    @Override protected void onDestroy() {
        handler.removeCallbacks(openMain);
        super.onDestroy();
    }

    int dp(int v) {
        return (int)(v * getResources().getDisplayMetrics().density + .5f);
    }
}
