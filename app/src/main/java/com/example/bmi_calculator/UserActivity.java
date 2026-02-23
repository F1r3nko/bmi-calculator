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

    private static final int REQ_LANGUAGE = 1001;

    private EditText etFirstName, etLastName;
    private Button btnNext;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.user_layout);
        EdgeToEdge.enable(this);
        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);

        etFirstName = findViewById(R.id.et_first_name);
        etLastName = findViewById(R.id.et_last_name);
        btnNext = findViewById(R.id.btnNext);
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
                Intent intent = new Intent(UserActivity.this, MainActivity.class);
                intent.putExtra("USER_NAME", name + " " + surname);
                startActivity(intent);
            }
        });
    }}


