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

    private EditText etFirstName, etLastName;
    private Button btnNext;
    private int counter = 0;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.user_layout);
        EdgeToEdge.enable(this);
        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);// na vysku navzdy
        if (counter ==1){
            recreate();
        }

        etFirstName = findViewById(R.id.et_first_name);
        etLastName = findViewById(R.id.et_last_name);
        btnNext = findViewById(R.id.btnNext);
        ImageButton btnSettings = findViewById(R.id.btnSettings);

        btnSettings.setOnClickListener(v -> {
            Intent intentSetting = new Intent(UserActivity.this, LanguageActivity.class);
            intentSetting.putExtra("OLD_ACTIVITY", UserActivity.class.getName());
            counter=1;
            startActivity(intentSetting);


        });

        btnNext.setOnClickListener(v -> {
            String name = etFirstName.getText().toString().trim();
            String surname = etLastName.getText().toString().trim();

            // Validácia
            if (name.isEmpty() || surname.isEmpty()) {
                Toast.makeText(this, R.string.errorName, Toast.LENGTH_SHORT).show();
            } else {
                // Prechod na MainActivity
                Intent intent = new Intent(UserActivity.this, MainActivity.class);

                // Bonus: Ak by si chcel meno zobraziť v Main, pošli ho tam
                intent.putExtra("USER_NAME", name + " " + surname);

                startActivity(intent);

            }
        });
    }
}