package com.example.bmi_calculator;

import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.os.Bundle;
import android.os.Handler;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class IntroActivity extends AppCompatActivity {

    private Button bt;
    private TextView tvCountdown;
    private Handler handler = new Handler();
    private int countdown = 3; // začiatočná hodnota
    private Runnable countdownRunnable;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);

        setContentView(R.layout.intro_layout);

        tvCountdown = findViewById(R.id.tvCountdown);
        ImageButton btnSettings = findViewById(R.id.btnSettings);
        bt = findViewById(R.id.btnUser);

        // Spustíme odpočítavanie
        startCountdown();

        // Tlačidlo nastavení – zruší odpočet a prejde do LanguageActivity
        btnSettings.setOnClickListener(v -> {
            cancelCountdown();
            Intent intentSetting = new Intent(IntroActivity.this, LanguageActivity.class);
            startActivity(intentSetting);
        });

        // Tlačidlo na preskočenie – zruší odpočet a prejde do UserActivity
        bt.setOnClickListener(view -> {
            cancelCountdown();
            Intent i = new Intent(IntroActivity.this, UserActivity.class);
            startActivity(i);
        });
    }

    private void startCountdown() {
        // Najprv zobrazíme počiatočnú hodnotu
        tvCountdown.setText(String.valueOf(countdown));

        countdownRunnable = new Runnable() {
            @Override
            public void run() {
                countdown--; // znížime hodnotu
                if (countdown >= 0) {
                    tvCountdown.setText(String.valueOf(countdown));
                    // Ak ešte nie je koniec, spustíme sa znova o 1 sekundu
                    handler.postDelayed(this, 1000);
                } else {
                    // Počítadlo kleslo pod 0, spustíme aktivitu
                    Intent intent = new Intent(IntroActivity.this, UserActivity.class);
                    startActivity(intent);
                }
            }
        };

        // Prvé spustenie o 1 sekundu (počiatočná hodnota je už zobrazená)
        handler.postDelayed(countdownRunnable, 1000);
    }

    private void cancelCountdown() {
        if (handler != null && countdownRunnable != null) {
            handler.removeCallbacks(countdownRunnable);
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        cancelCountdown();
    }
}