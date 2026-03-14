package com.example.bmi_calculator;

import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class UserActivity extends AppCompatActivity {




    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.user_layout);
        EdgeToEdge.enable(this);
        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);

        EditText etFirstName = findViewById(R.id.et_first_name);
        EditText etLastName = findViewById(R.id.et_last_name);
        Button btnNext = findViewById(R.id.btnNext);
        ImageButton btnSettings = findViewById(R.id.btnSettings);



        btnSettings.setOnClickListener(v -> {

            Intent intentSetting = new Intent(UserActivity.this, LanguageActivity.class);
            startActivity(intentSetting);
        });

        btnNext.setOnClickListener(v -> {
            String name = etFirstName.getText().toString().trim();
            String surname = etLastName.getText().toString().trim();

            if (name.isEmpty() || surname.isEmpty()) {
                Toast.makeText(this, R.string.errorName, Toast.LENGTH_SHORT).show();
            } else {
                // Vytvor Person objekt
                Person person = new Person(name, surname);

                Intent intent = new Intent(UserActivity.this, MainActivity.class);
                intent.putExtra("PERSON", person); // ← jeden objekt namiesto stringu
                startActivity(intent);
            }
        });
    }}


