package com.example.heltysteps;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Locale;

public class BmiActivity extends AppCompatActivity {

    private EditText etWeight;
    private EditText etHeight;
    private Button btnCalculate;
    private Button btnReset;
    private ImageView btnBack;

    private CardView cardResult;
    private TextView tvBmiScore;
    private TextView tvBmiCategory;
    private TextView tvBmiAdvice;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_bmi);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), new androidx.core.view.OnApplyWindowInsetsListener() {
            @NonNull
            @Override
            public WindowInsetsCompat onApplyWindowInsets(@NonNull View v, @NonNull WindowInsetsCompat insets) {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                return insets;
            }
        });

        // 1. Initialize views
        etWeight = findViewById(R.id.etWeight);
        etHeight = findViewById(R.id.etHeight);
        btnCalculate = findViewById(R.id.btnCalculate);
        btnReset = findViewById(R.id.btnReset);
        btnBack = findViewById(R.id.btnBack);

        cardResult = findViewById(R.id.cardResult);
        tvBmiScore = findViewById(R.id.tvBmiScore);
        tvBmiCategory = findViewById(R.id.tvBmiCategory);
        tvBmiAdvice = findViewById(R.id.tvBmiAdvice);

        // 2. Back button click listener
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        // 3. Calculate BMI click listener
        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateBmi();
            }
        });

        // 4. Reset click listener
        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetFields();
            }
        });
    }

    private void calculateBmi() {
        String weightStr = etWeight.getText().toString().trim();
        String heightStr = etHeight.getText().toString().trim();

        if (TextUtils.isEmpty(weightStr)) {
            etWeight.setError("Please enter weight");
            etWeight.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(heightStr)) {
            etHeight.setError("Please enter height");
            etHeight.requestFocus();
            return;
        }

        try {
            double weight = Double.parseDouble(weightStr);
            double height = Double.parseDouble(heightStr);

            if (weight <= 0 || weight > 500) {
                etWeight.setError("Enter weight between 1 and 500 kg");
                etWeight.requestFocus();
                return;
            }

            if (height <= 0 || height > 300) {
                etHeight.setError("Enter height between 1 and 300 cm");
                etHeight.requestFocus();
                return;
            }

            // Calculate BMI using BmiCalculator class
            double bmi = BmiCalculator.calculateBmi(weight, height);
            String category = BmiCalculator.getCategory(bmi);
            String advice = BmiCalculator.getHealthAdvice(bmi);

            // Display results
            tvBmiScore.setText(String.format(Locale.getDefault(), "%.1f", bmi));
            tvBmiCategory.setText(category);
            tvBmiAdvice.setText(advice);

            // Make result card visible
            cardResult.setVisibility(View.VISIBLE);

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid numbers", Toast.LENGTH_SHORT).show();
        }
    }

    private void resetFields() {
        etWeight.setText("");
        etHeight.setText("");
        cardResult.setVisibility(View.GONE);
        etWeight.requestFocus();
    }
}
