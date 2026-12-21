package com.example.heltysteps;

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
    private boolean isSelected;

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
        this.isSelected = false;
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

    public boolean isSelected() {
        return isSelected;
    }

    public void setSelected(boolean selected) {
        isSelected = selected;
    }
}
