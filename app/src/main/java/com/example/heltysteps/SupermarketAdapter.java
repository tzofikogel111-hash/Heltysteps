package com.example.heltysteps;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;
import java.util.Locale;

public class SupermarketAdapter extends RecyclerView.Adapter<SupermarketAdapter.SupermarketViewHolder> {

    private final Context context;
    private final List<Supermarket> supermarketList;

    public SupermarketAdapter(Context context, List<Supermarket> supermarketList) {
        this.context = context;
        this.supermarketList = supermarketList;
    }

    @NonNull
    @Override
    public SupermarketViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_supermarket, parent, false);
        return new SupermarketViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SupermarketViewHolder holder, int position) {
        Supermarket store = supermarketList.get(position);

        holder.tvStoreName.setText(store.getName());
        holder.tvStoreDistance.setText("📍 " + store.getDistance() + " • " + store.getAddress());
        holder.tvIngredients.setText("🛒 מצרכים לדיאטה: " + store.getDietIngredients());

        // GPS Navigation Button
        holder.btnNavigateGps.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openGpsNavigation(store);
            }
        });
    }

    private void openGpsNavigation(Supermarket store) {
        try {
            String uri = String.format(Locale.US, "geo:%f,%f?q=%f,%f(%s)",
                    store.getLatitude(), store.getLongitude(),
                    store.getLatitude(), store.getLongitude(),
                    Uri.encode(store.getName()));
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(uri));
            intent.setPackage("com.google.android.apps.maps");
            context.startActivity(intent);
        } catch (Exception e) {
            // Fallback to general maps URL if Google Maps app is not installed
            try {
                String webUrl = "https://www.google.com/maps/search/?api=1&query=" + Uri.encode(store.getName() + " supermarket");
                Intent webIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(webUrl));
                context.startActivity(webIntent);
            } catch (Exception ex) {
                Toast.makeText(context, "לא ניתן לפתוח את אפליקציית הניווט", Toast.LENGTH_SHORT).show();
            }
        }
    }

    @Override
    public int getItemCount() {
        return supermarketList.size();
    }

    public static class SupermarketViewHolder extends RecyclerView.ViewHolder {
        TextView tvStoreName;
        TextView tvStoreDistance;
        TextView tvIngredients;
        Button btnNavigateGps;

        public SupermarketViewHolder(@NonNull View itemView) {
            super(itemView);
            tvStoreName = itemView.findViewById(R.id.tvStoreName);
            tvStoreDistance = itemView.findViewById(R.id.tvStoreDistance);
            tvIngredients = itemView.findViewById(R.id.tvIngredients);
            btnNavigateGps = itemView.findViewById(R.id.btnNavigateGps);
        }
    }
}
