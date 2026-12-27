package com.example.heltysteps;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class ProfileActivity extends AppCompatActivity {

    private static final String PREFS_NAME = "HeltyStepsProfile";
    private static final String KEY_WEIGHT = "user_weight";
    private static final String KEY_HEIGHT = "user_height";
    private static final String KEY_PURPOSE = "user_purpose";
    private static final String KEY_WEIGHT_HISTORY = "weight_history";

    private FirebaseAuth mAuth;
    private SharedPreferences sharedPreferences;

    private ImageView btnBack;
    private TextView tvUserEmail;
    private EditText etWeight;
    private EditText etHeight;
    private RadioGroup rgPurpose;
    private RadioButton rbWeightLoss;
    private RadioButton rbMuscleGain;
    private RadioButton rbMaintain;
    private RadioButton rbFitness;

    private Button btnSaveProfile;
    private Button btnLogout;

    private TextView tvBmiSummary;
    private TextView tvTargetSummary;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_profile);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), new androidx.core.view.OnApplyWindowInsetsListener() {
            @NonNull
            @Override
            public WindowInsetsCompat onApplyWindowInsets(@NonNull View v, @NonNull WindowInsetsCompat insets) {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                return insets;
            }
        });

        mAuth = FirebaseAuth.getInstance();
        sharedPreferences = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);

        // 1. Initialize Views
        btnBack = findViewById(R.id.btnBack);
        tvUserEmail = findViewById(R.id.tvUserEmail);
        etWeight = findViewById(R.id.etWeight);
        etHeight = findViewById(R.id.etHeight);

        rgPurpose = findViewById(R.id.rgPurpose);
        rbWeightLoss = findViewById(R.id.rbWeightLoss);
        rbMuscleGain = findViewById(R.id.rbMuscleGain);
        rbMaintain = findViewById(R.id.rbMaintain);
        rbFitness = findViewById(R.id.rbFitness);

        btnSaveProfile = findViewById(R.id.btnSaveProfile);
        btnLogout = findViewById(R.id.btnLogout);

        tvBmiSummary = findViewById(R.id.tvBmiSummary);
        tvTargetSummary = findViewById(R.id.tvTargetSummary);

        // 2. Set user email from Firebase
        FirebaseUser currentUser = mAuth.getCurrentUser();
        if (currentUser != null && currentUser.getEmail() != null) {
            tvUserEmail.setText(currentUser.getEmail());
        } else {
            tvUserEmail.setText("משתמש HeltySteps");
        }

        // 3. Load existing saved profile data
        loadProfileData();

        // 4. Back button
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        // 5. Save profile button
        btnSaveProfile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveProfileData();
            }
        });

        // 6. Logout button
        btnLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mAuth.signOut();
                Toast.makeText(ProfileActivity.this, "התנתקת בהצלחה", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(ProfileActivity.this, MainActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
                finish();
            }
        });
    }

    private void loadProfileData() {
        float savedWeight = sharedPreferences.getFloat(KEY_WEIGHT, 70.0f);
        float savedHeight = sharedPreferences.getFloat(KEY_HEIGHT, 175.0f);
        String savedPurpose = sharedPreferences.getString(KEY_PURPOSE, "WeightLoss");

        String history = sharedPreferences.getString(KEY_WEIGHT_HISTORY, "");
        if (TextUtils.isEmpty(history)) {
            String initialTimestamp = new SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault()).format(new Date());
            String initialEntry = initialTimestamp + ":" + savedWeight;
            sharedPreferences.edit().putString(KEY_WEIGHT_HISTORY, initialEntry).apply();
        }

        etWeight.setText(String.format(Locale.getDefault(), "%.1f", savedWeight));
        etHeight.setText(String.format(Locale.getDefault(), "%.1f", savedHeight));

        if ("MuscleGain".equalsIgnoreCase(savedPurpose)) {
            rbMuscleGain.setChecked(true);
        } else if ("Maintain".equalsIgnoreCase(savedPurpose)) {
            rbMaintain.setChecked(true);
        } else if ("Fitness".equalsIgnoreCase(savedPurpose)) {
            rbFitness.setChecked(true);
        } else {
            rbWeightLoss.setChecked(true);
        }

        updateHealthSummary(savedWeight, savedHeight, savedPurpose);
    }

    private void saveProfileData() {
        String weightStr = etWeight.getText().toString().trim();
        String heightStr = etHeight.getText().toString().trim();

        if (TextUtils.isEmpty(weightStr)) {
            etWeight.setError("אנא הזן משקל");
            etWeight.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(heightStr)) {
            etHeight.setError("אנא הזן גובה");
            etHeight.requestFocus();
            return;
        }

        try {
            float weight = Float.parseFloat(weightStr);
            float height = Float.parseFloat(heightStr);

            if (weight <= 0 || weight > 500) {
                etWeight.setError("משקל תקין: 1-500 ק״ג");
                etWeight.requestFocus();
                return;
            }

            if (height <= 0 || height > 300) {
                etHeight.setError("גובה תקין: 1-300 ס״מ");
                etHeight.requestFocus();
                return;
            }

            String selectedPurpose = "WeightLoss";
            int checkedId = rgPurpose.getCheckedRadioButtonId();
            if (checkedId == R.id.rbMuscleGain) {
                selectedPurpose = "MuscleGain";
            } else if (checkedId == R.id.rbMaintain) {
                selectedPurpose = "Maintain";
            } else if (checkedId == R.id.rbFitness) {
                selectedPurpose = "Fitness";
            }

            // Save to SharedPreferences
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putFloat(KEY_WEIGHT, weight);
            editor.putFloat(KEY_HEIGHT, height);
            editor.putString(KEY_PURPOSE, selectedPurpose);

            // Append weight entry with timestamp to weight_history
            String timestamp = new SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault()).format(new Date());
            String entry = timestamp + ":" + weight;
            String history = sharedPreferences.getString(KEY_WEIGHT_HISTORY, "");
            if (TextUtils.isEmpty(history)) {
                history = entry;
            } else {
                history = history + "\n" + entry;
            }
            editor.putString(KEY_WEIGHT_HISTORY, history);

            editor.apply();

            updateHealthSummary(weight, height, selectedPurpose);

            Toast.makeText(this, "נתוני הפרופיל והיעדים נשמרו בהצלחה! 🎯", Toast.LENGTH_SHORT).show();

        } catch (NumberFormatException e) {
            Toast.makeText(this, "אנא הזן מספרים תקינים", Toast.LENGTH_SHORT).show();
        }
    }

    private void updateHealthSummary(double weight, double height, String purpose) {
        double bmi = BmiCalculator.calculateBmi(weight, height);
        String category = BmiCalculator.getCategory(bmi);

        tvBmiSummary.setText(String.format(Locale.getDefault(), "מדד BMI: %.1f (%s)", bmi, category));

        String targetText = "יעד מים יומי: 2,500 מ״ל • יעד צעדים: 10,000";
        if ("WeightLoss".equalsIgnoreCase(purpose)) {
            targetText = "יעד: ירידה במשקל • מים: 2,500 מ״ל • צעדים: 10,000";
        } else if ("MuscleGain".equalsIgnoreCase(purpose)) {
            targetText = "יעד: בניית מסת שריר • מים: 3,000 מ״ל • חלבון יומי מוגבר";
        } else if ("Maintain".equalsIgnoreCase(purpose)) {
            targetText = "יעד: שמירה על המשקל • מים: 2,200 מ״ל • צעדים: 8,000";
        } else if ("Fitness".equalsIgnoreCase(purpose)) {
            targetText = "יעד: כושר גופני • מים: 2,500 מ״ל • אימון אירובי יומי";
        }

        tvTargetSummary.setText(targetText);
    }
}
