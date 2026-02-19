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
            intentSetting.putExtra("OLD_ACTIVITY", IntroActivity.class.getName());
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
            calculateBMI();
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

    private void calculateBMI() {
        String strAge = etAge.getText().toString().trim();
        String strWeight = etWeight.getText().toString().trim();


        // Validácia cez Toast
        if (selectedGender.equals("neurcene")) {
            Toast.makeText(this, R.string.errorGender, Toast.LENGTH_SHORT).show();
            return;
        }
        if (strWeight.isEmpty()) {
            Toast.makeText(this, R.string.errorWeight, Toast.LENGTH_SHORT).show();
            return;
        }
        if (strAge.isEmpty()) {
            Toast.makeText(this,R.string.errorAge, Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double weightValue = Double.parseDouble(strWeight);
            int ageValue = Integer.parseInt(strAge);
            String user_name = getIntent().getStringExtra("USER_NAME");




            // Odoslanie dát
            Intent intent = new Intent(MainActivity.this, ResultActivity.class);
            intent.putExtra("GENDER", selectedGender);
            intent.putExtra("HEIGHT", (int) sliderHeight.getValue());
            intent.putExtra("WEIGHT", weightValue);
            intent.putExtra("AGE", ageValue);
            intent.putExtra("USER_NAME", user_name);

            startActivity(intent);

        } catch (NumberFormatException e) {
            Toast.makeText(this,R.string.errorNumbers, Toast.LENGTH_SHORT).show();
        }
    }
}