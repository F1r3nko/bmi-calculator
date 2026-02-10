package com.example.bmi_calculator;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity {
    Button bt;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.result_layout);

        bt = findViewById(R.id.back_to_main);
        bt.setOnClickListener((view) -> {
            Intent i = new Intent(ResultActivity.this,MainActivity.class);
            startActivity(i);        });


    }
}
