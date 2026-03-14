package com.example.bmi_calculator;

import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.slider.Slider;

public class MainActivity extends AppCompatActivity {

    private LinearLayout layoutMale, layoutFemale;
    private String selectedGender = "neurcene";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        EdgeToEdge.enable(this);
        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);

        TextView tvNameSurname = findViewById(R.id.nameSurname);
        Button btnCalculate    = findViewById(R.id.btnCalculate);
        layoutMale             = findViewById(R.id.layoutMale);
        layoutFemale           = findViewById(R.id.layoutFemale);
        Slider sliderHeight    = findViewById(R.id.sliderHeight);
        TextView tvHeight      = findViewById(R.id.tvHeight);
        EditText etWeight      = findViewById(R.id.et_weight);
        EditText etAge         = findViewById(R.id.et_age);
        ImageButton btnSettings = findViewById(R.id.btnSettings);

        // ← Prijmi Person objekt
        Person person = (Person) getIntent().getSerializableExtra("PERSON");

        // Zobraz meno cez metódu getFullName()
        if (person != null) {
            tvNameSurname.setText(person.getFullName());
        }

        btnSettings.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, LanguageActivity.class)));

        sliderHeight.addOnChangeListener((slider, value, fromUser) ->
                tvHeight.setText(String.valueOf((int) value)));

        layoutMale.setOnClickListener(v -> {
            selectedGender = getString(R.string.male);
            updateGenderUI();
        });
        layoutFemale.setOnClickListener(v -> {
            selectedGender = getString(R.string.female);
            updateGenderUI();
        });

        btnCalculate.setOnClickListener(v -> {
            String weightStr = etWeight.getText().toString().trim();
            String ageStr    = etAge.getText().toString().trim();
            String heightStr = tvHeight.getText().toString().trim();

            if (selectedGender == null || selectedGender.equals("neurcene")) {
                Toast.makeText(this, R.string.errorGender, Toast.LENGTH_SHORT).show();
                return;
            }
            if (weightStr.isEmpty()) {
                Toast.makeText(this, R.string.errorWeight, Toast.LENGTH_SHORT).show();
                return;
            }
            if (ageStr.isEmpty()) {
                Toast.makeText(this, R.string.errorAge, Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                double weight  = Double.parseDouble(weightStr);
                int age        = Integer.parseInt(ageStr);
                int heightCm   = Integer.parseInt(heightStr);
                float bmi      = BmiCalculate.calculateBMI(selectedGender, age, weight, heightCm);

                // ← Doplň všetky dáta do Person objektu
                person.setAge(age);
                person.setWeight(weight);
                person.setHeight(heightCm);
                person.setGender(selectedGender);
                person.setBmi(bmi);

                // ← Pošli celý Person objekt
                Intent intent = new Intent(MainActivity.this, ResultActivity.class);
                intent.putExtra("PERSON", person);
                startActivity(intent);

            } catch (NumberFormatException e) {
                Toast.makeText(this, R.string.errorNumbers, Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void updateGenderUI() {
        if (selectedGender.equals(getString(R.string.male))) {
            layoutMale.setAlpha(1.0f);
            layoutFemale.setAlpha(0.4f);
        } else {
            layoutFemale.setAlpha(1.0f);
            layoutMale.setAlpha(0.4f);
        }
    }


}