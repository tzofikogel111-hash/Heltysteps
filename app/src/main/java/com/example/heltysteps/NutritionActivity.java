package com.example.heltysteps;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class NutritionActivity extends AppCompatActivity {

    private ImageView btnBack;
    private RecyclerView rvMeals;
    private MealAdapter adapter;
    private List<MealPlan> allMealsList;
    private List<MealPlan> filteredList;

    private Button btnFilterAll;
    private Button btnFilterBreakfast;
    private Button btnFilterLunch;
    private Button btnFilterDinner;
    private Button btnFilterSnacks;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_nutrition);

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
        rvMeals = findViewById(R.id.rvMeals);

        btnFilterAll = findViewById(R.id.btnFilterAll);
        btnFilterBreakfast = findViewById(R.id.btnFilterBreakfast);
        btnFilterLunch = findViewById(R.id.btnFilterLunch);
        btnFilterDinner = findViewById(R.id.btnFilterDinner);
        btnFilterSnacks = findViewById(R.id.btnFilterSnacks);

        // 2. Set Back Button listener
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        // 3. Load Meal data
        allMealsList = MealPlan.getSampleMealPlans();
        filteredList = new ArrayList<>(allMealsList);

        adapter = new MealAdapter(this, filteredList);
        rvMeals.setLayoutManager(new LinearLayoutManager(this));
        rvMeals.setAdapter(adapter);

        // 4. Set filter button listeners
        btnFilterAll.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                filterMeals("הכל");
            }
        });

        btnFilterBreakfast.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                filterMeals("ארוחת בוקר");
            }
        });

        btnFilterLunch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                filterMeals("ארוחת צהריים");
            }
        });

        btnFilterDinner.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                filterMeals("ארוחת ערב");
            }
        });

        btnFilterSnacks.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                filterMeals("נשנוש בריא");
            }
        });
    }

    private void filterMeals(String category) {
        filteredList.clear();
        if ("הכל".equalsIgnoreCase(category) || "All".equalsIgnoreCase(category)) {
            filteredList.addAll(allMealsList);
        } else {
            for (MealPlan meal : allMealsList) {
                if (category.equalsIgnoreCase(meal.getMealType())) {
                    filteredList.add(meal);
                }
            }
        }
        adapter.notifyDataSetChanged();
    }
}
