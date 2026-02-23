package com.example.bmi_calculator;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.os.Bundle;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.slider.Slider;

public class MainActivity extends AppCompatActivity {

    private TextView tvHeight, tvNameSurname;
    private EditText etWeight, etAge;
    private LinearLayout layoutMale, layoutFemale;
    private Slider sliderHeight;
    private Button btnCalculate;

    private String selectedGender = "neurcene";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        EdgeToEdge.enable(this);
        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);// na vysku navzdy

        // Inicializácia
        tvNameSurname = findViewById(R.id.nameSurname);
        btnCalculate = findViewById(R.id.btnCalculate);
        layoutMale = findViewById(R.id.layoutMale);
        layoutFemale = findViewById(R.id.layoutFemale);
        sliderHeight = findViewById(R.id.sliderHeight);
        tvHeight = findViewById(R.id.tvHeight);
        etWeight = findViewById(R.id.et_weight);
        etAge = findViewById(R.id.et_age);
        ImageButton btnSettings = findViewById(R.id.btnSettings);

        btnSettings.setOnClickListener(v -> {

            Intent intentSetting = new Intent(MainActivity.this, LanguageActivity.class);
            startActivity(intentSetting);
        });



        String nameAndSurname = getIntent().getStringExtra("USER_NAME");
        tvNameSurname.setText(nameAndSurname);


        // Slider (Pravítko) logika
        sliderHeight.addOnChangeListener((slider, value, fromUser) -> {
            tvHeight.setText(String.valueOf((int) value));
        });

        // Výber pohlavia - klik na celú kartu
        layoutMale.setOnClickListener(v -> {
            selectedGender = "male";
            updateGenderUI();
        });

        layoutFemale.setOnClickListener(v -> {
            selectedGender = "female";
            updateGenderUI();
        });

        // Tlačidlo Calculate
        btnCalculate.setOnClickListener(v -> {
            String weightStr = etWeight.getText().toString().trim();
            String ageStr = etAge.getText().toString().trim();
            String height = tvHeight.getText().toString().trim();


            if (selectedGender == null || selectedGender.equals("neurcene")) {
                Toast.makeText(MainActivity.this, R.string.errorGender, Toast.LENGTH_SHORT).show();
                return;
            }

            if (weightStr.isEmpty()) {
                Toast.makeText(MainActivity.this, R.string.errorWeight, Toast.LENGTH_SHORT).show();
                return;
            }

            if (ageStr.isEmpty()) {
                Toast.makeText(MainActivity.this, R.string.errorAge, Toast.LENGTH_SHORT).show();
                return;
            }

            // v MainActivity – vo vnútri onClickListener pre btnCalculate
            try {
                double weight = Double.parseDouble(weightStr);
                int age = Integer.parseInt(ageStr);
                int heightCm = Integer.parseInt(height);

                float bmi = BmiCalculate.calculateBMI(selectedGender, age, weight, heightCm);

                Intent intent = new Intent(MainActivity.this, ResultActivity.class);
                intent.putExtra("BMI", bmi);
                intent.putExtra("USER_NAME", getIntent().getStringExtra("USER_NAME"));
                intent.putExtra("GENDER", selectedGender);
                intent.putExtra("HEIGHT", heightCm);
                intent.putExtra("WEIGHT", weight);
                intent.putExtra("AGE", age);

                startActivity(intent);

            } catch (NumberFormatException e) {
                Toast.makeText(MainActivity.this, R.string.errorNumbers, Toast.LENGTH_SHORT).show();
            }
        });

    }

    private void updateGenderUI() {
        if (selectedGender.equals("male")) {
            layoutMale.setAlpha(1.0f);
            layoutFemale.setAlpha(0.4f);
        } else {
            layoutFemale.setAlpha(1.0f);
            layoutMale.setAlpha(0.4f);
        }
    }


}