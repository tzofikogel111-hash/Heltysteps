package com.example.heltysteps;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.List;

public class ExercisesActivity extends AppCompatActivity {

    private ImageView btnBack;
    private RecyclerView rvExercises;
    private Button btnChangeWithAI;
    private ExerciseAdapter adapter;
    private List<Exercise> exerciseList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_exercises);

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
        rvExercises = findViewById(R.id.rvExercises);
        btnChangeWithAI = findViewById(R.id.btnChangeWithAI);

        // 2. Set back button click listener
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        // 3. Set Change with AI button click listener
        btnChangeWithAI.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                changeSelectedExercisesWithAI();
            }
        });

        // 4. Load exerciseList from Firebase (or create/save if absent)
        loadExercisesFromFirebase();
    }

    private void changeSelectedExercisesWithAI() {
        if (exerciseList == null || exerciseList.isEmpty()) {
            Toast.makeText(this, "אין תרגילים ברשימה", Toast.LENGTH_SHORT).show();
            return;
        }

        boolean hasSelected = false;
        for (Exercise ex : exerciseList) {
            if (ex.isSelected()) {
                hasSelected = true;
                break;
            }
        }

        if (!hasSelected) {
            Toast.makeText(this, "אנא בחר לפחות תרגיל אחד לשינוי באמצעות AI", Toast.LENGTH_SHORT).show();
            return;
        }

        // Update selected exercises with AI replacements
        for (int i = 0; i < exerciseList.size(); i++) {
            Exercise ex = exerciseList.get(i);
            if (ex.isSelected()) {
                Exercise aiReplacement = AiAssistant.getAiReplacementExercise(ex);
                exerciseList.set(i, aiReplacement);
            }
        }

        // Notify adapter
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }

        // Save updated list to Firebase
        saveExercisesToFirebase();

        Toast.makeText(this, "התרגילים עודכנו בהצלחה ונשמרו ב-Firebase על ידי ה-AI! 🤖✨", Toast.LENGTH_LONG).show();
    }

    private void saveExercisesToFirebase() {
        FirebaseUser currentUser = FirebaseAuth.getInstance().getCurrentUser();
        String userId = (currentUser != null) ? currentUser.getUid() : "default_user";

        DatabaseReference exercisesRef = FirebaseDatabase.getInstance()
                .getReference("users")
                .child(userId)
                .child("exerciseList");

        exercisesRef.setValue(exerciseList);
    }

    private void loadExercisesFromFirebase() {
        FirebaseUser currentUser = FirebaseAuth.getInstance().getCurrentUser();
        String userId = (currentUser != null) ? currentUser.getUid() : "default_user";

        DatabaseReference exercisesRef = FirebaseDatabase.getInstance()
                .getReference("users")
                .child(userId)
                .child("exerciseList");

        exercisesRef.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                List<Exercise> loadedExercises = new ArrayList<>();
                if (snapshot.exists() && snapshot.getChildrenCount() > 0) {
                    for (DataSnapshot childSnapshot : snapshot.getChildren()) {
                        Exercise exercise = childSnapshot.getValue(Exercise.class);
                        if (exercise != null) {
                            loadedExercises.add(exercise);
                        }
                    }
                    exerciseList = loadedExercises;
                } else {
                    // No exerciseList in firebase, create a new one and save it to firebase
                    exerciseList = getDefaultExercises();
                    exercisesRef.setValue(exerciseList);
                }

                // Setup RecyclerView adapter
                adapter = new ExerciseAdapter(ExercisesActivity.this, exerciseList);
                rvExercises.setLayoutManager(new LinearLayoutManager(ExercisesActivity.this));
                rvExercises.setAdapter(adapter);
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                // Fallback to local default exercises on error
                exerciseList = getDefaultExercises();
                adapter = new ExerciseAdapter(ExercisesActivity.this, exerciseList);
                rvExercises.setLayoutManager(new LinearLayoutManager(ExercisesActivity.this));
                rvExercises.setAdapter(adapter);
            }
        });
    }

    private List<Exercise> getDefaultExercises() {
        List<Exercise> list = new ArrayList<>();
        list.add(new Exercise("Push-ups", "Strength", "3 sets x 15 reps", "50 kcal", "Beginner", "Classic upper body exercise targeting chest, shoulders, and triceps."));
        list.add(new Exercise("Bodyweight Squats", "Strength", "3 sets x 20 reps", "70 kcal", "Beginner", "Build lower body strength targeting quadriceps, hamstrings, and glutes."));
        list.add(new Exercise("Plank Hold", "Core", "3 sets x 60 secs", "40 kcal", "Beginner", "Isometric core exercise to strengthen abdominal muscles and stability."));
        list.add(new Exercise("Jumping Jacks", "Cardio", "3 sets x 2 mins", "100 kcal", "Beginner", "Full body aerobic cardiovascular warmup exercise."));
        list.add(new Exercise("Outdoor Running", "Cardio", "30 mins", "300 kcal", "Intermediate", "High calorie burning aerobic exercise for cardiovascular health."));
        list.add(new Exercise("Walking Lunges", "Strength", "3 sets x 12 reps", "60 kcal", "Beginner", "Improves leg strength, balance, and hip mobility."));
        list.add(new Exercise("Morning Yoga Stretch", "Flexibility", "15 mins", "80 kcal", "Beginner", "Relaxing full body stretch routine for flexibility and mindfulness."));
        list.add(new Exercise("Mountain Climbers", "Cardio & Core", "3 sets x 45 secs", "90 kcal", "Intermediate", "Dynamic full-body workout targeting core, arms, and heart rate."));
        list.add(new Exercise("Bicycle Crunches", "Core", "3 sets x 20 reps", "45 kcal", "Intermediate", "Targets obliques and abdominal muscles for core definition."));
        list.add(new Exercise("Dumbbell Bicep Curls", "Arms", "3 sets x 12 reps", "50 kcal", "Beginner", "Isolation exercise for bicep strength and arm definition."));
        return list;
    }
}
