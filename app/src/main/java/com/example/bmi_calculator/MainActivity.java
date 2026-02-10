package com.example.bmi_calculator;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;


public class MainActivity extends AppCompatActivity {
    EditText weight, height, age, name, surname;


    Button btResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        btResult = findViewById(R.id.switch_to_result_layout);
        btResult.setOnClickListener((view) -> {
            Intent i = new Intent(MainActivity.this,ResultActivity.class);
            startActivity(i);        });

        weight = findViewById(R.id.et_weight);
        height = findViewById(R.id.et_height);
        age = findViewById(R.id.et_age);
        name = findViewById(R.id.et_name);
        surname = findViewById(R.id.et_surname);

        age = setIntent();


    }
}