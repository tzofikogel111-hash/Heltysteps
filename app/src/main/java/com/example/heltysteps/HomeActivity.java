package com.example.heltysteps;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Locale;

public class HomeActivity extends AppCompatActivity {

    private ImageView btnBack;
    private TextView tvWaterAmount;
    private Button btnAddWater;
    private View cardExercisesShortcut;
    private View cardSupermarketGps;

    private int currentWaterMl = 1250;
    private final int targetWaterMl = 2000;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_home);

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
        btnBack = findViewById(R.id.btnBack);
        tvWaterAmount = findViewById(R.id.tvWaterAmount);
        btnAddWater = findViewById(R.id.btnAddWater);
        cardExercisesShortcut = findViewById(R.id.cardExercisesShortcut);
        cardSupermarketGps = findViewById(R.id.cardSupermarketGps);

        // 2. Set back button click listener
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        // 3. Set Add Water button click listener
        btnAddWater.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                addWater(250);
            }
        });

        // 4. Open Exercises screen shortcut
        if (cardExercisesShortcut != null) {
            cardExercisesShortcut.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(HomeActivity.this, ExercisesActivity.class);
                    startActivity(intent);
                }
            });
        }

        // 5. Open GPS Supermarkets & Diet Ingredients screen
        if (cardSupermarketGps != null) {
            cardSupermarketGps.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(HomeActivity.this, SupermarketActivity.class);
                    startActivity(intent);
                }
            });
        }
    }

    private void addWater(int amountMl) {
        currentWaterMl += amountMl;
        String waterText = String.format(Locale.getDefault(), "%d / %d ml", currentWaterMl, targetWaterMl);
        tvWaterAmount.setText(waterText);

        if (currentWaterMl >= targetWaterMl) {
            Toast.makeText(this, "Great job! Daily water goal reached! 🎉", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Logged +250ml water 💧", Toast.LENGTH_SHORT).show();
        }
    }
}
