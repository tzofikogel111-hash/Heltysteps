package com.example.heltysteps;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class ExercisesActivity extends AppCompatActivity {

    private ImageView btnBack;
    private RecyclerView rvExercises;
    private ExerciseAdapter adapter;
    private List<Exercise> exerciseList;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_exercises);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // 1. Initialize views
        btnBack = findViewById(R.id.btnBack);
        rvExercises = findViewById(R.id.rvExercises);

        // 2. Set back button click listener
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        // 3. Setup RecyclerView with Exercises data

        /**
         * Helper method to get a predefined list of exercises.
         */
        exerciseList = new ArrayList<>();
        exerciseList.add(new Exercise("Push-ups", "Strength", "3 sets x 15 reps", "50 kcal", "Beginner", "Classic upper body exercise targeting chest, shoulders, and triceps."));
        exerciseList.add(new Exercise("Bodyweight Squats", "Strength", "3 sets x 20 reps", "70 kcal", "Beginner", "Build lower body strength targeting quadriceps, hamstrings, and glutes."));
        exerciseList.add(new Exercise("Plank Hold", "Core", "3 sets x 60 secs", "40 kcal", "Beginner", "Isometric core exercise to strengthen abdominal muscles and stability."));
        exerciseList.add(new Exercise("Jumping Jacks", "Cardio", "3 sets x 2 mins", "100 kcal", "Beginner", "Full body aerobic cardiovascular warmup exercise."));
        exerciseList.add(new Exercise("Outdoor Running", "Cardio", "30 mins", "300 kcal", "Intermediate", "High calorie burning aerobic exercise for cardiovascular health."));
        exerciseList.add(new Exercise("Walking Lunges", "Strength", "3 sets x 12 reps", "60 kcal", "Beginner", "Improves leg strength, balance, and hip mobility."));
        exerciseList.add(new Exercise("Morning Yoga Stretch", "Flexibility", "15 mins", "80 kcal", "Beginner", "Relaxing full body stretch routine for flexibility and mindfulness."));
        exerciseList.add(new Exercise("Mountain Climbers", "Cardio & Core", "3 sets x 45 secs", "90 kcal", "Intermediate", "Dynamic full-body workout targeting core, arms, and heart rate."));
        exerciseList.add(new Exercise("Bicycle Crunches", "Core", "3 sets x 20 reps", "45 kcal", "Intermediate", "Targets obliques and abdominal muscles for core definition."));
        exerciseList.add(new Exercise("Dumbbell Bicep Curls", "Arms", "3 sets x 12 reps", "50 kcal", "Beginner", "Isolation exercise for bicep strength and arm definition."));



        adapter = new ExerciseAdapter(this, exerciseList);

        rvExercises.setLayoutManager(new LinearLayoutManager(this));
        rvExercises.setAdapter(adapter);
    }
}
