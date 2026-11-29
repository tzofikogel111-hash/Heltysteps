package com.example.heltysteps;

/**
 * Helper class for calculating Body Mass Index (BMI)
 * and determining health status categories.
 */
public class BmiCalculator {

    private double weightKg;
    private double heightCm;

    public BmiCalculator() {
    }

    public BmiCalculator(double weightKg, double heightCm) {
        this.weightKg = weightKg;
        this.heightCm = heightCm;
    }

    public double getWeightKg() {
        return weightKg;
    }

    public void setWeightKg(double weightKg) {
        this.weightKg = weightKg;
    }

    public double getHeightCm() {
        return heightCm;
    }

    public void setHeightCm(double heightCm) {
        this.heightCm = heightCm;
    }

    /**
     * Calculates BMI using formula: weight (kg) / (height (m) ^ 2)
     */
    public double calculateBmi() {
        return calculateBmi(this.weightKg, this.heightCm);
    }

    /**
     * Static helper method to calculate BMI directly
     */
    public static double calculateBmi(double weightKg, double heightCm) {
        if (heightCm <= 0) {
            return 0;
        }
        double heightInMeters = heightCm / 100.0;
        return weightKg / (heightInMeters * heightInMeters);
    }

    /**
     * Determines health category based on standard BMI ranges
     */
    public static String getCategory(double bmi) {
        if (bmi < 18.5) {
            return "Underweight";
        } else if (bmi >= 18.5 && bmi < 25.0) {
            return "Normal weight";
        } else if (bmi >= 25.0 && bmi < 30.0) {
            return "Overweight";
        } else {
            return "Obese";
        }
    }

    /**
     * Provides health advice based on BMI category
     */
    public static String getHealthAdvice(double bmi) {
        if (bmi < 18.5) {
            return "Consider consulting a healthcare provider to ensure a balanced, nutrient-dense diet.";
        } else if (bmi >= 18.5 && bmi < 25.0) {
            return "Great job! Maintain your healthy lifestyle with regular activity and balanced nutrition.";
        } else if (bmi >= 25.0 && bmi < 30.0) {
            return "Incorporating regular physical activity and a balanced diet can help manage your weight.";
        } else {
            return "Consider consulting a healthcare professional for a personalized wellness plan.";
        }
    }
}
