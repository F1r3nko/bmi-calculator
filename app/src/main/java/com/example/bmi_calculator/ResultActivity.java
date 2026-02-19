package com.example.bmi_calculator;

import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.github.anastr.speedviewlib.SpeedView;

import java.util.Locale;

public class ResultActivity extends AppCompatActivity {

    TextView tvBmi, tvGender, tvDetails, tvNameSurname, tvUnit;
    Button btnBack;
    SpeedView bmiGauge;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.result_layout);
        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);

        // findViewById
        tvBmi = findViewById(R.id.tv_bmi_number);
        tvGender = findViewById(R.id.tv_res_gender);
        tvDetails = findViewById(R.id.tv_res_details);
        btnBack = findViewById(R.id.back_to_main);
        tvNameSurname = findViewById(R.id.resultTV_name);
        tvUnit = findViewById(R.id.tv_unit_label);
        bmiGauge = findViewById(R.id.bmiGauge);
        ImageButton btnSettings = findViewById(R.id.btnSettings);

        btnSettings.setOnClickListener(v -> {
            Intent intentSetting = new Intent(ResultActivity.this, LanguageActivity.class);
            intentSetting.putExtra("OLD_ACTIVITY", ResultActivity.class.getName());
            startActivity(intentSetting);


        });

        // Gauge základné nastavenia
        bmiGauge.setMaxSpeed(40f);
        bmiGauge.setUnit(" kg/m²");
        bmiGauge.setWithTremble(false);
        bmiGauge.setSpeedTextSize(28f);
        bmiGauge.setUnitTextSize(14f);

        
        try {
            bmiGauge.setSpeedTextColor(Color.parseColor("#212121"));
            bmiGauge.setUnitTextColor(Color.parseColor("#212121"));
        } catch (Exception ignored) { }

        // Prevzatie dát z Intentu
        String gender = getIntent().getStringExtra("GENDER");
        int height = getIntent().getIntExtra("HEIGHT", 170);
        double weight = getIntent().getDoubleExtra("WEIGHT", 70.0);
        int age = getIntent().getIntExtra("AGE", 20);
        String nameSurname = getIntent().getStringExtra("USER_NAME");

        if (nameSurname != null) tvNameSurname.setText(nameSurname);

        // Výpočet BMI
        double heightInMeters = height / 100.0;
        double bmi = (heightInMeters > 0) ? weight / (heightInMeters * heightInMeters) : 0.0;

        // Zobrazenie výsledkov
        tvBmi.setText(String.format(Locale.getDefault(), "%.1f", bmi));
        tvGender.setText(gender != null ? gender.toUpperCase(Locale.getDefault()) : "");
        tvDetails.setText(String.format(Locale.getDefault(),
                "Height: %d cm  |  Weight: %.1f kg  |  Age: %d", height, weight, age));

        // Nastavenie gauge hodnoty (orez do 0-40)
        float bmiFloat = (float) Math.max(0.0, Math.min(40.0, bmi));
        bmiGauge.speedTo(bmiFloat);

        // Späť
        btnBack.setOnClickListener(view -> finish());
    }
}
