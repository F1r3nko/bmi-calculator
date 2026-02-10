package com.example.bmi_calculator;


import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class IntroActivity extends AppCompatActivity {
    Button bt;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.intro_layout);

        bt = findViewById(R.id.switch_to_activity_main);
        bt.setOnClickListener((view) -> {
            Intent i = new Intent(IntroActivity.this,MainActivity.class);
            startActivity(i);        });


    }

}
