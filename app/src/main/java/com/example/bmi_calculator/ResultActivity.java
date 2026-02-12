package com.example.bmi_calculator;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Locale;

public class ResultActivity extends AppCompatActivity {

    TextView tvBmi, tvGender, tvDetails, tvNameSurname;
    Button btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.result_layout);

        // Inicializácia prvkov
        tvBmi = findViewById(R.id.tv_bmi_number);
        tvGender = findViewById(R.id.tv_res_gender);
        tvDetails = findViewById(R.id.tv_res_details);
        btnBack = findViewById(R.id.back_to_main);
        tvNameSurname=findViewById(R.id.resultTV_name);

        // 1. Prevzatie dát z Intentu
        String gender = getIntent().getStringExtra("GENDER");
        int height = getIntent().getIntExtra("HEIGHT", 170);
        double weight = getIntent().getDoubleExtra("WEIGHT", 70.0);
        int age = getIntent().getIntExtra("AGE", 20);
        String nameSurname = getIntent().getStringExtra("USER_NAME");
        tvNameSurname.setText(nameSurname);
        
        // 2. Výpočet BMI
        // Vzorec: váha / (výška v metroch * výška v metroch)
        double heightInMeters = height / 100.0;
        double bmi = weight / (heightInMeters * heightInMeters);

        // 3. Zobrazenie výsledkov
        tvBmi.setText(String.format(Locale.getDefault(), "%.1f", bmi));
        tvGender.setText(gender != null ? gender.toUpperCase() : "");
        tvDetails.setText(String.format(Locale.getDefault(),
                "Height: %d cm  |  Weight: %.1f kg  |  Age: %d", height, weight, age));

        // Tlačidlo späť
        btnBack.setOnClickListener(view -> finish()); // finish() len zavrie túto aktivitu a vráti ťa späť
    }
}