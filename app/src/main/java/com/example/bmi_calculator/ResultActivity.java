package com.example.bmi_calculator;

import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import com.github.anastr.speedviewlib.TubeSpeedometer;
import com.github.anastr.speedviewlib.components.Section;
import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class ResultActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.result_layout);
        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);

        // findViewById
        TextView tvBmi         = findViewById(R.id.tv_bmi_number);
        TextView tvGender      = findViewById(R.id.tv_res_gender);
        Button btnBack         = findViewById(R.id.back_to_main);
        Button btnTips         = findViewById(R.id.btn_tips);
        TextView tvNameSurname = findViewById(R.id.resultTV_name);
        TextView tvCategory    = findViewById(R.id.tv_unit_label);
        TubeSpeedometer bmiGauge = findViewById(R.id.bmiGauge);
        ImageButton btnSettings  = findViewById(R.id.btnSettings);
        TextView tvHeightInput   = findViewById(R.id.tv_res_height_input);
        TextView tvWeightInput   = findViewById(R.id.tv_res_weight_input);
        BarChart bmiChart        = findViewById(R.id.bmiChart);

        btnSettings.setOnClickListener(v ->
                startActivity(new Intent(ResultActivity.this, LanguageActivity.class)));

        // Gauge nastavenia
        bmiGauge.setMinSpeed(0f);
        bmiGauge.setMaxSpeed(40f);
        bmiGauge.setUnit(" kg/m²");
        bmiGauge.setWithTremble(false);
        bmiGauge.setSpeedTextSize(28f);
        bmiGauge.setUnitTextSize(14f);
        bmiGauge.setStartDegree(135);
        bmiGauge.setEndDegree(405);

        // Sekcie
        bmiGauge.clearSections();
        bmiGauge.addSections(
                new Section(0f, 0.4625f, ContextCompat.getColor(this, R.color.blue)),
                new Section(0.4625f, 0.625f, ContextCompat.getColor(this, R.color.green)),
                new Section(0.625f, 0.75f, ContextCompat.getColor(this, R.color.yellow)),
                new Section(0.75f, 1f, ContextCompat.getColor(this, R.color.red))
        );

        bmiGauge.setBackgroundCircleColor(Color.TRANSPARENT);
        try {
            bmiGauge.setSpeedTextColor(Color.parseColor("#212121"));
            bmiGauge.setUnitTextColor(Color.parseColor("#212121"));
        } catch (Exception ignored) { }

        // Prevzatie Person objektu z Intentu
        Person person = (Person) getIntent().getSerializableExtra("PERSON");
        if (person == null) return;

        float bmi      = (float) person.getBmi();
        String gender  = person.getGender();
        int height     = person.getHeight();
        double weight  = person.getWeight();

        // Zobrazenie údajov
        tvNameSurname.setText(person.getFullName());
        tvGender.setText(gender != null ? gender : "");
        tvHeightInput.setText(height > 0 ? String.valueOf(height) : "");
        tvWeightInput.setText(weight > 0
                ? String.format(Locale.getDefault(), "%.1f", weight) : "");
        tvBmi.setText(String.format(Locale.getDefault(), "%.1f", bmi));

        // Gauge
        float bmiClamped = Math.max(0f, Math.min(40f, bmi));
        bmiGauge.speedTo(bmiClamped);

        // Kategória
        String categoryKey  = BmiCalculate.getBMICategoryKey(bmi);
        String categoryName = getLocalizedCategoryName(categoryKey);
        tvCategory.setText(categoryName);

        // Ulož do databázy
        DatabaseHelper dbHelper = new DatabaseHelper(this);
        boolean saved = dbHelper.insertPerson(person);
        if (saved) {
            Toast.makeText(this, "Výsledok uložený!", Toast.LENGTH_SHORT).show();
        }

        // Načítaj históriu a zobraz graf
        setupChart(bmiChart, dbHelper);

        // Tlačidlá
        btnBack.setOnClickListener(view -> finish());
        btnTips.setOnClickListener(v -> {
            String url = BmiCalculate.getUrlForCategoryKey(categoryKey);
            if (!url.isEmpty()) {
                startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(url)));
            }
        });
    }

    private void setupChart(BarChart chart, DatabaseHelper dbHelper) {
        // Načítaj históriu z databázy
        List<Person> historia = dbHelper.getAllPersons();

        // Vytvor záznamy pre graf
        ArrayList<BarEntry> entries = new ArrayList<>();
        for (int i = 0; i < historia.size(); i++) {
            entries.add(new BarEntry(i + 1, (float) historia.get(i).getBmi()));
        }

        // Farba stĺpca podľa BMI kategórie
        ArrayList<Integer> colors = new ArrayList<>();
        for (Person p : historia) {
            String key = BmiCalculate.getBMICategoryKey((float) p.getBmi());
            switch (key) {
                case "underweight":
                    colors.add(ContextCompat.getColor(this, R.color.blue)); break;
                case "normal":
                    colors.add(ContextCompat.getColor(this, R.color.green)); break;
                case "overweight":
                    colors.add(ContextCompat.getColor(this, R.color.yellow)); break;
                default:
                    colors.add(ContextCompat.getColor(this, R.color.red)); break;
            }
        }

        BarDataSet dataSet = new BarDataSet(entries, "BMI");
        dataSet.setColors(colors);
        dataSet.setValueTextColor(Color.WHITE);
        dataSet.setValueTextSize(10f);

        BarData barData = new BarData(dataSet);
        barData.setBarWidth(0.6f);
        chart.setData(barData);

        // Štýl grafu
        chart.getDescription().setEnabled(false);
        chart.setDrawGridBackground(false);
        chart.setBackgroundColor(Color.TRANSPARENT);
        chart.getLegend().setEnabled(false);
        chart.setTouchEnabled(false);

        // Os X
        XAxis xAxis = chart.getXAxis();
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
        xAxis.setTextColor(Color.WHITE);
        xAxis.setDrawGridLines(false);
        xAxis.setGranularity(1f);

        // Os Y
        YAxis leftAxis = chart.getAxisLeft();
        leftAxis.setTextColor(Color.WHITE);
        leftAxis.setAxisMinimum(0f);
        leftAxis.setAxisMaximum(40f);
        leftAxis.setDrawGridLines(true);
        chart.getAxisRight().setEnabled(false);

        chart.animateY(800);
        chart.invalidate();
    }

    private String getLocalizedCategoryName(String categoryKey) {
        switch (categoryKey) {
            case "underweight": return getString(R.string.category_underweight);
            case "normal":      return getString(R.string.category_normal);
            case "overweight":  return getString(R.string.category_overweight);
            case "obese":       return getString(R.string.category_obese);
            default:            return "";
        }
    }
}