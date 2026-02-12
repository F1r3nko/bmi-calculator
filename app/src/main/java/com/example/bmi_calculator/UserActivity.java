package com.example.bmi_calculator;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class UserActivity extends AppCompatActivity {

    private EditText etFirstName, etLastName;
    private Button btnNext;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.user_layout);

        etFirstName = findViewById(R.id.et_first_name);
        etLastName = findViewById(R.id.et_last_name);
        btnNext = findViewById(R.id.btnNext);

        btnNext.setOnClickListener(v -> {
            String name = etFirstName.getText().toString().trim();
            String surname = etLastName.getText().toString().trim();

            // Validácia
            if (name.isEmpty() || surname.isEmpty()) {
                Toast.makeText(this, "Prosím, vyplň celé meno!", Toast.LENGTH_SHORT).show();
            } else {
                // Prechod na MainActivity
                Intent intent = new Intent(UserActivity.this, MainActivity.class);

                // Bonus: Ak by si chcel meno zobraziť v Main, pošli ho tam
                intent.putExtra("USER_NAME", name + " " + surname);

                startActivity(intent);
                // Voliteľne finish(), ak sa používateľ nemá vracať k zadávaniu mena
                // finish();
            }
        });
    }
}