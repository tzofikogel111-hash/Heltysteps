package com.example.heltysteps;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class MealAdapter extends RecyclerView.Adapter<MealAdapter.MealViewHolder> {

    private final Context context;
    private final List<MealPlan> mealList;

    public MealAdapter(Context context, List<MealPlan> mealList) {
        this.context = context;
        this.mealList = mealList;
    }

    @NonNull
    @Override
    public MealViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_meal, parent, false);
        return new MealViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MealViewHolder holder, int position) {
        MealPlan meal = mealList.get(position);

        holder.tvMealTitle.setText(meal.getTitle());
        holder.tvMealMeta.setText(meal.getMealType() + " • " + meal.getCalories());
        holder.tvMealMacros.setText(meal.getMacros());
        holder.tvMealDescription.setText(meal.getDescription());

        // Set meal type icon and background
        String type = meal.getMealType();
        if ("ארוחת בוקר".equalsIgnoreCase(type) || "Breakfast".equalsIgnoreCase(type)) {
            holder.ivMealIcon.setImageResource(R.drawable.ic_breakfast);
            holder.ivMealIcon.setBackgroundResource(R.drawable.bg_icon_profile); // Amber/Yellow
        } else if ("ארוחת צהריים".equalsIgnoreCase(type) || "Lunch".equalsIgnoreCase(type)) {
            holder.ivMealIcon.setImageResource(R.drawable.ic_lunch);
            holder.ivMealIcon.setBackgroundResource(R.drawable.bg_icon_home); // Blue
        } else if ("ארוחת ערב".equalsIgnoreCase(type) || "Dinner".equalsIgnoreCase(type)) {
            holder.ivMealIcon.setImageResource(R.drawable.ic_dinner);
            holder.ivMealIcon.setBackgroundResource(R.drawable.bg_icon_library); // Purple
        } else {
            holder.ivMealIcon.setImageResource(R.drawable.ic_snack);
            holder.ivMealIcon.setBackgroundResource(R.drawable.bg_icon_progress); // Green
        }

        // Bookmark saved status
        if (meal.isSaved()) {
            holder.ivBookmark.setColorFilter(Color.parseColor("#F59E0B")); // Gold/Saved
        } else {
            holder.ivBookmark.setColorFilter(Color.parseColor("#CBD5E1")); // Grey
        }

        // Click item to show full recipe details
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(context, meal.getTitle() + "\n" + meal.getDescription(), Toast.LENGTH_LONG).show();
            }
        });

        // Click bookmark to save meal
        holder.ivBookmark.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                boolean newSavedStatus = !meal.isSaved();
                meal.setSaved(newSavedStatus);
                notifyItemChanged(holder.getAdapterPosition());

                if (newSavedStatus) {
                    Toast.makeText(context, "ארוחה נשמרה בהצלחה: " + meal.getTitle() + " 🥗", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(context, "הוסרה מתוכנית הארוחות: " + meal.getTitle(), Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    @Override
    public int getItemCount() {
        return mealList.size();
    }

    public static class MealViewHolder extends RecyclerView.ViewHolder {
        TextView tvMealTitle;
        TextView tvMealMeta;
        TextView tvMealMacros;
        TextView tvMealDescription;
        ImageView ivMealIcon;
        ImageView ivBookmark;

        public MealViewHolder(@NonNull View itemView) {
            super(itemView);
            tvMealTitle = itemView.findViewById(R.id.tvMealTitle);
            tvMealMeta = itemView.findViewById(R.id.tvMealMeta);
            tvMealMacros = itemView.findViewById(R.id.tvMealMacros);
            tvMealDescription = itemView.findViewById(R.id.tvMealDescription);
            ivMealIcon = itemView.findViewById(R.id.ivMealIcon);
            ivBookmark = itemView.findViewById(R.id.ivBookmark);
        }
    }
}
