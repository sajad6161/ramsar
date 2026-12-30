
package com.example.amlak;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.ImageView;

public class WelcomeActivity extends Activity {

    private final Handler handler = new Handler(Looper.getMainLooper());

    private final Runnable openMain = () -> {
        startActivity(new Intent(
            WelcomeActivity.this,
            MainActivity.class
        ));
        finish();
        overridePendingTransition(
            android.R.anim.fade_in,
            android.R.anim.fade_out
        );
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().setStatusBarColor(0xFF000000);
        getWindow().setNavigationBarColor(0xFF000000);
        getWindow().getDecorView().setSystemUiVisibility(
            View.SYSTEM_UI_FLAG_FULLSCREEN |
            View.SYSTEM_UI_FLAG_HIDE_NAVIGATION |
            View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY |
            View.SYSTEM_UI_FLAG_LAYOUT_STABLE
        );

        ImageView splash = new ImageView(this);
        splash.setImageResource(R.drawable.ramsar_welcome);
        splash.setScaleType(ImageView.ScaleType.CENTER_CROP);
        splash.setBackgroundColor(0xFF000000);
        splash.setContentDescription("Welcome to Ramsar City");

        setContentView(splash);

        handler.postDelayed(openMain, 2500);
    }

    @Override
    protected void onDestroy() {
        handler.removeCallbacks(openMain);
        super.onDestroy();
    }
}
