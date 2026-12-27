package com.example.heltysteps;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ExerciseAdapter extends RecyclerView.Adapter<ExerciseAdapter.ExerciseViewHolder> {

    private final Context context;
    private final List<Exercise> exerciseList;

    public ExerciseAdapter(Context context, List<Exercise> exerciseList) {
        this.context = context;
        this.exerciseList = exerciseList;
    }

    @NonNull
    @Override
    public ExerciseViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_exercise, parent, false);
        return new ExerciseViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ExerciseViewHolder holder, int position) {
        Exercise exercise = exerciseList.get(position);

        holder.tvExerciseName.setText(exercise.getName());
        holder.tvExerciseCategory.setText(exercise.getCategory() + " • " + exercise.getDifficulty());
        holder.tvExerciseDetails.setText(exercise.getDuration() + " • " + exercise.getCalories());

        // Update check icon state
        if (exercise.isCompleted()) {
            holder.ivCheck.setColorFilter(Color.parseColor("#10B981")); // Green
        } else {
            holder.ivCheck.setColorFilter(Color.parseColor("#CBD5E1")); // Light Grey
        }

        // Handle checkbox selection state
        holder.cbSelect.setOnCheckedChangeListener(null);
        holder.cbSelect.setChecked(exercise.isSelected());
        holder.cbSelect.setOnCheckedChangeListener(new android.widget.CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(@NonNull android.widget.CompoundButton buttonView, boolean isChecked) {
                exercise.setSelected(isChecked);
            }
        });

        // Click whole item to show details
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(context, exercise.getName() + ": " + exercise.getDescription(), Toast.LENGTH_LONG).show();
            }
        });

        // Click check icon to toggle completed
        holder.ivCheck.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                boolean newStatus = !exercise.isCompleted();
                exercise.setCompleted(newStatus);
                notifyItemChanged(holder.getAdapterPosition());

                if (newStatus) {
                    Toast.makeText(context, exercise.getName() + " marked as completed! 💪", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(context, exercise.getName() + " un-marked", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    @Override
    public int getItemCount() {
        return exerciseList.size();
    }

    public static class ExerciseViewHolder extends RecyclerView.ViewHolder {
        TextView tvExerciseName;
        TextView tvExerciseCategory;
        TextView tvExerciseDetails;
        ImageView ivExerciseIcon;
        ImageView ivCheck;
        CheckBox cbSelect;

        public ExerciseViewHolder(@NonNull View itemView) {
            super(itemView);
            tvExerciseName = itemView.findViewById(R.id.tvExerciseName);
            tvExerciseCategory = itemView.findViewById(R.id.tvExerciseCategory);
            tvExerciseDetails = itemView.findViewById(R.id.tvExerciseDetails);
            ivExerciseIcon = itemView.findViewById(R.id.ivExerciseIcon);
            ivCheck = itemView.findViewById(R.id.ivCheck);
            cbSelect = itemView.findViewById(R.id.cbSelect);
        }
    }
}
