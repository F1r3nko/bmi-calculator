package com.example.bmi_calculator;

import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.widget.Button;
import android.widget.LinearLayout;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class LanguageActivity extends AppCompatActivity {
    private Button btnBack;
    private LinearLayout layoutSlovak, layoutEnglish;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
        setContentView(R.layout.language_layout);

        layoutSlovak = findViewById(R.id.layoutSlovak);
        layoutEnglish = findViewById(R.id.layoutEnglish);
        btnBack = findViewById(R.id.btnBack);




        layoutSlovak.setOnClickListener(view -> setLocale("sk"));
        layoutEnglish.setOnClickListener(view -> setLocale("en"));

        btnBack.setOnClickListener(v -> {
            Intent intentSetting = null;
            intentSetting = new Intent(LanguageActivity.this, IntroActivity.class);

            startActivity(intentSetting);

        });
    }

    private void setLocale(String langCode) {
        Locale currentLocale = getResources().getConfiguration().getLocales().get(0);
        if (currentLocale.getLanguage().equals(langCode)) return;

        Locale newLocale = new Locale(langCode);
        Locale.setDefault(newLocale);

        Resources res = getResources();
        Configuration config = res.getConfiguration();
        DisplayMetrics dm = res.getDisplayMetrics();
        config.setLocale(newLocale);
        res.updateConfiguration(config, dm);

        recreate();
    }
}