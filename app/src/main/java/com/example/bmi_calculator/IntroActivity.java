package com.example.bmi_calculator;


import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class IntroActivity extends AppCompatActivity {
    Button bt;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);// na SKU navzdy

        setContentView(R.layout.intro_layout);

        ImageButton btnSettings = findViewById(R.id.btnSettings);

        btnSettings.setOnClickListener(v -> {
            Intent intentSetting = new Intent(IntroActivity.this, LanguageActivity.class);
            intentSetting.putExtra("OLD_ACTIVITY", IntroActivity.class.getName());
            startActivity(intentSetting);


        });

        bt = findViewById(R.id.btnUser);
        bt.setOnClickListener((view) -> {
            Intent i = new Intent(IntroActivity.this,UserActivity.class);
            startActivity(i);        });


    }


}
