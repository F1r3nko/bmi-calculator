package com.example.bmi_calculator;

import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import com.github.anastr.speedviewlib.TubeSpeedometer;
import com.github.anastr.speedviewlib.components.Section;

import java.util.Locale;

public class ResultActivity extends AppCompatActivity {

    TextView tvBmi, tvGender, tvNameSurname, tvCategory;
    TextView tvHeightInput, tvWeightInput;   // pre výšku a hmotnosť
    Button btnBack, btnTips;
    TubeSpeedometer bmiGauge;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.result_layout);
        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);

        // findViewById
        tvBmi = findViewById(R.id.tv_bmi_number);
        tvGender = findViewById(R.id.tv_res_gender);
        btnBack = findViewById(R.id.back_to_main);
        btnTips = findViewById(R.id.btn_tips);
        tvNameSurname = findViewById(R.id.resultTV_name);
        tvCategory = findViewById(R.id.tv_unit_label);
        bmiGauge = findViewById(R.id.bmiGauge);
        ImageButton btnSettings = findViewById(R.id.btnSettings);

        // nové TextView pre výšku a hmotnosť
        tvHeightInput = findViewById(R.id.tv_res_height_input);
        tvWeightInput = findViewById(R.id.tv_res_weight_input);

        btnSettings.setOnClickListener(v -> {
            Intent intentSetting = new Intent(ResultActivity.this, LanguageActivity.class);
            startActivity(intentSetting);
        });

        // Gauge nastavenia
        bmiGauge.setMinSpeed(0f);
        bmiGauge.setMaxSpeed(40f);
        bmiGauge.setUnit(" kg/m²");
        bmiGauge.setWithTremble(false);
        bmiGauge.setSpeedTextSize(28f);
        bmiGauge.setUnitTextSize(14f);
        bmiGauge.setStartDegree(135);
        bmiGauge.setEndDegree(405);

        // Sekcie
        bmiGauge.clearSections();
        bmiGauge.addSections(
                new Section(0f, 0.4625f, ContextCompat.getColor(this, R.color.blue)),   // <18.5
                new Section(0.4625f, 0.625f, ContextCompat.getColor(this, R.color.green)), // 18.5–25
                new Section(0.625f, 0.75f, ContextCompat.getColor(this, R.color.yellow)),  // 25–30
                new Section(0.75f, 1f, ContextCompat.getColor(this, R.color.red))          // 30+
        );

        bmiGauge.setBackgroundCircleColor(Color.TRANSPARENT);
        try {
            bmiGauge.setSpeedTextColor(Color.parseColor("#212121"));
            bmiGauge.setUnitTextColor(Color.parseColor("#212121"));
        } catch (Exception ignored) { }

        // Prevzatie dát z Intentu
        Intent intent = getIntent();
        float bmi = intent.getFloatExtra("BMI", 0f);
        String nameSurname = intent.getStringExtra("USER_NAME");
        String gender = intent.getStringExtra("GENDER");
        int height = intent.getIntExtra("HEIGHT", -1);
        double weight = intent.getDoubleExtra("WEIGHT", -1.0);
        int age = intent.getIntExtra("AGE", -1);  // zatiaľ nevyužitý

        // Zobrazenie mena
        if (nameSurname != null && !nameSurname.isEmpty()) {
            tvNameSurname.setText(nameSurname);
        }

        // Zobrazenie pohlavia
        if (gender != null && !gender.isEmpty()) {
            tvGender.setText(gender);
        } else {
            tvGender.setText("");
        }

        // Zobrazenie výšky a hmotnosti do samostatných polí
        if (height > 0) {
            tvHeightInput.setText(String.valueOf(height));
        } else {
            tvHeightInput.setText("");
        }
        if (weight > 0) {
            tvWeightInput.setText(String.format(Locale.getDefault(), "%.1f", weight));
        } else {
            tvWeightInput.setText("");
        }

        // Zobrazenie BMI
        tvBmi.setText(String.format(Locale.getDefault(), "%.1f", bmi));

        // Nastavenie gauge
        float bmiClamped = Math.max(0f, Math.min(40f, bmi));
        bmiGauge.speedTo(bmiClamped);

        // Získanie kľúča kategórie z BmiCalculate
        String categoryKey = BmiCalculate.getBMICategoryKey(bmi);
        // Získanie lokalizovaného názvu kategórie podľa kľúča
        String categoryName = getLocalizedCategoryName(categoryKey);
        tvCategory.setText(categoryName);

        // Tlačidlo späť
        btnBack.setOnClickListener(view -> finish());

        // Tlačidlo Tipy – otvorenie webovej stránky podľa kategórie
        btnTips.setOnClickListener(v -> {
            String url = BmiCalculate.getUrlForCategoryKey(categoryKey);
            if (url != null && !url.isEmpty()) {
                Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
                startActivity(browserIntent);
            }
        });
    }

    private String getLocalizedCategoryName(String categoryKey) {
        switch (categoryKey) {
            case "underweight":
                return getString(R.string.category_underweight);
            case "normal":
                return getString(R.string.category_normal);
            case "overweight":
                return getString(R.string.category_overweight);
            case "obese":
                return getString(R.string.category_obese);
            default:
                return "";
        }
    }
}