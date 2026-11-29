package com.example.heltysteps;

import java.util.ArrayList;
import java.util.List;

/**
 * Model class representing Daily Meal Plan and Nutrition Options.
 */
public class MealPlan {

    private String title;
    private String mealType; // Breakfast, Lunch, Dinner, Snack
    private String dayCategory; // Monday, Tuesday, or Daily Plan
    private String calories;
    private String macros; // e.g., 20g Protein • 45g Carbs • 8g Fat
    private String description;
    private boolean isSaved;

    public MealPlan() {
    }

    public MealPlan(String title, String mealType, String dayCategory, String calories, String macros, String description) {
        this.title = title;
        this.mealType = mealType;
        this.dayCategory = dayCategory;
        this.calories = calories;
        this.macros = macros;
        this.description = description;
        this.isSaved = false;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getMealType() {
        return mealType;
    }

    public void setMealType(String mealType) {
        this.mealType = mealType;
    }

    public String getDayCategory() {
        return dayCategory;
    }

    public void setDayCategory(String dayCategory) {
        this.dayCategory = dayCategory;
    }

    public String getCalories() {
        return calories;
    }

    public void setCalories(String calories) {
        this.calories = calories;
    }

    public String getMacros() {
        return macros;
    }

    public void setMacros(String macros) {
        this.macros = macros;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isSaved() {
        return isSaved;
    }

    public void setSaved(boolean saved) {
        isSaved = saved;
    }

    /**
     * Returns a rich list of daily meal options for all meal times.
     */
    public static List<MealPlan> getSampleMealPlans() {
        List<MealPlan> list = new ArrayList<>();

        // Breakfast Options
        list.add(new MealPlan("Oatmeal with Berries & Honey", "Breakfast", "Everyday", "350 kcal", "12g Protein • 60g Carbs • 5g Fat", "Rolled oats cooked in almond milk, topped with blueberries, chia seeds, and a drizzle of honey."));
        list.add(new MealPlan("Avocado & Egg Whole Wheat Toast", "Breakfast", "Everyday", "380 kcal", "16g Protein • 30g Carbs • 20g Fat", "Whole grain toasted bread topped with ripe mashed avocado, poached egg, and red pepper flakes."));
        list.add(new MealPlan("High-Protein Greek Yogurt Bowl", "Breakfast", "Everyday", "280 kcal", "22g Protein • 25g Carbs • 4g Fat", "Plain Greek yogurt layered with fresh strawberries, sliced almonds, and flaxseeds."));
        list.add(new MealPlan("Spinach & Feta Egg Scramble", "Breakfast", "Everyday", "320 kcal", "20g Protein • 6g Carbs • 22g Fat", "3 eggs scrambled with fresh baby spinach, cherry tomatoes, and crumbled feta cheese."));

        // Lunch Options
        list.add(new MealPlan("Grilled Chicken Caesar Salad", "Lunch", "Everyday", "420 kcal", "38g Protein • 14g Carbs • 22g Fat", "Crisp romaine lettuce, grilled chicken breast, parmesan cheese, and olive oil dressing."));
        list.add(new MealPlan("Quinoa & Black Bean Power Bowl", "Lunch", "Everyday", "450 kcal", "18g Protein • 68g Carbs • 12g Fat", "Fluffy quinoa, black beans, sweet corn, diced avocado, and lime-cilantro vinaigrette."));
        list.add(new MealPlan("Turkey & Veggie Hummus Wrap", "Lunch", "Everyday", "390 kcal", "32g Protein • 40g Carbs • 10g Fat", "Sliced lean turkey, cucumber, bell pepper, and garlic hummus wrapped in a whole wheat tortilla."));
        list.add(new MealPlan("Pan-Seared Salmon & Sweet Potato", "Lunch", "Everyday", "490 kcal", "36g Protein • 38g Carbs • 20g Fat", "Omega-3 rich salmon fillet with roasted sweet potato wedges and steamed broccoli."));

        // Dinner Options
        list.add(new MealPlan("Lemon Herb Baked Chicken", "Dinner", "Everyday", "430 kcal", "42g Protein • 12g Carbs • 16g Fat", "Juicy baked chicken breast seasoned with rosemary, garlic, lemon juice, and roasted asparagus."));
        list.add(new MealPlan("Lean Beef & Broccoli Stir-Fry", "Dinner", "Everyday", "470 kcal", "35g Protein • 28g Carbs • 18g Fat", "Tender sirloin steak strips stir-fried with broccoli, ginger, soy sauce, served with brown rice."));
        list.add(new MealPlan("Vegetarian Lentil Dahl & Rice", "Dinner", "Everyday", "410 kcal", "19g Protein • 65g Carbs • 8g Fat", "Nutritious red lentil curry simmered in coconut milk, served with steamed basmati rice."));

        // Snack Options
        list.add(new MealPlan("Apple Slices with Peanut Butter", "Snack", "Everyday", "200 kcal", "5g Protein • 25g Carbs • 10g Fat", "Crisp red apple slices paired with 2 tablespoons of natural creamy peanut butter."));
        list.add(new MealPlan("Protein Berry Blast Smoothie", "Snack", "Everyday", "240 kcal", "25g Protein • 22g Carbs • 3g Fat", "Whey protein blended with almond milk, frozen blueberries, strawberries, and spinach."));

        return list;
    }
}
