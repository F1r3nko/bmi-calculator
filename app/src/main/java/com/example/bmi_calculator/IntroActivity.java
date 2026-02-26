package com.example.bmi_calculator;

import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.os.Bundle;
import android.os.Handler;
import android.widget.Button;
import android.widget.ImageButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class IntroActivity extends AppCompatActivity {

    private Handler handler = new Handler();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
        setContentView(R.layout.intro_layout);

        ImageButton btnSettings = findViewById(R.id.btnSettings);
        Button btnContinue = findViewById(R.id.btnUser);




        // Auto redirect po 3 sekundách
        handler.postDelayed(() -> {
            startActivity(new Intent(IntroActivity.this, UserActivity.class));
            finish();
        }, 3000);

        // Settings
        btnSettings.setOnClickListener(v -> {
            handler.removeCallbacksAndMessages(null);
            startActivity(new Intent(IntroActivity.this, LanguageActivity.class));
        });

        // Continue
        btnContinue.setOnClickListener(v -> {
            handler.removeCallbacksAndMessages(null);
            startActivity(new Intent(IntroActivity.this, UserActivity.class));
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        handler.removeCallbacksAndMessages(null);
    }
}
