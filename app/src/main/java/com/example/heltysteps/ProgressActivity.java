package com.example.heltysteps;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

public class ProgressActivity extends AppCompatActivity {

    private static final String PREFS_NAME = "HeltyStepsProfile";
    private static final String KEY_WEIGHT_HISTORY = "weight_history";
    private static final String KEY_WEIGHT = "user_weight";

    private ImageView btnBack;
    private TextView tvWeightSummary;
    private TextView tvWeightDetails;
    private WeightChartView weightChartView;
    private RecyclerView rvWeightHistory;
    private TextView tvEmptyHistory;

    private SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_progress);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), new androidx.core.view.OnApplyWindowInsetsListener() {
            @NonNull
            @Override
            public WindowInsetsCompat onApplyWindowInsets(@NonNull View v, @NonNull WindowInsetsCompat insets) {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                return insets;
            }
        });

        sharedPreferences = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);

        // 1. Initialize Views
        btnBack = findViewById(R.id.btnBack);
        tvWeightSummary = findViewById(R.id.tvWeightSummary);
        tvWeightDetails = findViewById(R.id.tvWeightDetails);
        weightChartView = findViewById(R.id.weightChartView);
        rvWeightHistory = findViewById(R.id.rvWeightHistory);
        tvEmptyHistory = findViewById(R.id.tvEmptyHistory);

        // 2. Back button
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        // 3. Load and display weight history & progress
        loadWeightProgressData();
    }

    private void loadWeightProgressData() {
        String historyStr = sharedPreferences.getString(KEY_WEIGHT_HISTORY, "");
        if (TextUtils.isEmpty(historyStr)) {
            float currentWeight = sharedPreferences.getFloat(KEY_WEIGHT, 70.0f);
            historyStr = "התחלה:" + currentWeight;
        }

        List<WeightRecord> records = new ArrayList<>();
        String[] lines = historyStr.split("\n");
        for (int i = 0; i < lines.length; i++) {
            String line = lines[i].trim();
            if (!TextUtils.isEmpty(line)) {
                String[] parts = line.split("[:|,]");
                if (parts.length >= 2) {
                    StringBuilder timestampBuilder = new StringBuilder();
                    for (int p = 0; p < parts.length - 1; p++) {
                        if (p > 0) timestampBuilder.append(":");
                        timestampBuilder.append(parts[p]);
                    }
                    String timestamp = timestampBuilder.toString();
                    try {
                        float weight = Float.parseFloat(parts[parts.length - 1].trim());
                        records.add(new WeightRecord(timestamp, weight));
                    } catch (NumberFormatException e) {
                        // ignore parse error
                    }
                } else if (parts.length == 1) {
                    try {
                        float weight = Float.parseFloat(parts[0].trim());
                        records.add(new WeightRecord("שקילה " + (i + 1), weight));
                    } catch (NumberFormatException e) {
                        // ignore
                    }
                }
            }
        }

        if (records.isEmpty()) {
            float currentWeight = sharedPreferences.getFloat(KEY_WEIGHT, 70.0f);
            records.add(new WeightRecord("שקילה ראשונה", currentWeight));
        }

        // Display chart
        weightChartView.setRecords(records);

        // Display history list (reverse order so newest is first)
        List<WeightRecord> reversedRecords = new ArrayList<>(records);
        Collections.reverse(reversedRecords);

        rvWeightHistory.setLayoutManager(new LinearLayoutManager(this));
        WeightHistoryAdapter adapter = new WeightHistoryAdapter(reversedRecords);
        rvWeightHistory.setAdapter(adapter);

        if (records.size() > 0) {
            rvWeightHistory.setVisibility(View.VISIBLE);
            tvEmptyHistory.setVisibility(View.GONE);

            float initialWeight = records.get(0).getWeight();
            float currentWeight = records.get(records.size() - 1).getWeight();
            float diff = currentWeight - initialWeight;

            if (diff < 0) {
                tvWeightSummary.setText(String.format(Locale.getDefault(), "ירדת %.1f ק״ג! כל הכבוד! 🎉", Math.abs(diff)));
            } else if (diff > 0) {
                tvWeightSummary.setText(String.format(Locale.getDefault(), "עלית %.1f ק״ג", diff));
            } else {
                tvWeightSummary.setText("המשקל שלך יציב ללא שינוי");
            }

            tvWeightDetails.setText(String.format(Locale.getDefault(), "משקל התחלתי: %.1f ק״ג  |  משקל נוכחי: %.1f ק״ג", initialWeight, currentWeight));
        } else {
            rvWeightHistory.setVisibility(View.GONE);
            tvEmptyHistory.setVisibility(View.VISIBLE);
            tvWeightSummary.setText("אין עדיין נתוני מעקב");
            tvWeightDetails.setText("עדכן את המשקל במסך הפרופיל כדי להתחיל");
        }
    }
}
