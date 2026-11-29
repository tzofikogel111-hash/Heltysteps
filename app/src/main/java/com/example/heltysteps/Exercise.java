package com.example.heltysteps;

import java.util.ArrayList;
import java.util.List;

/**
 * Simple Model class representing a Workout / Exercise item.
 */
public class Exercise {

    private String name;
    private String category;
    private String duration;
    private String calories;
    private String difficulty;
    private String description;
    private boolean isCompleted;

    public Exercise() {
    }

    public Exercise(String name, String category, String duration, String calories, String difficulty, String description) {
        this.name = name;
        this.category = category;
        this.duration = duration;
        this.calories = calories;
        this.difficulty = difficulty;
        this.description = description;
        this.isCompleted = false;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getDuration() {
        return duration;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    public String getCalories() {
        return calories;
    }

    public void setCalories(String calories) {
        this.calories = calories;
    }

    public String getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(String difficulty) {
        this.difficulty = difficulty;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isCompleted() {
        return isCompleted;
    }

    public void setCompleted(boolean completed) {
        isCompleted = completed;
    }

    /**
     * Helper method to get a predefined list of exercises.
     */
    public static List<Exercise> getSampleExercises() {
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
