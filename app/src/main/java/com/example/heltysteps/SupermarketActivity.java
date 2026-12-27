package com.example.heltysteps;

import android.content.Intent;
import android.net.Uri;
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

import java.util.List;

public class SupermarketActivity extends AppCompatActivity {

    private ImageView btnBack;
    private Button btnOpenGoogleMaps;
    private Button btnGoHome;
    private RecyclerView rvSupermarkets;
    private SupermarketAdapter adapter;
    private List<Supermarket> supermarketList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_supermarket);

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
        btnOpenGoogleMaps = findViewById(R.id.btnOpenGoogleMaps);
        btnGoHome = findViewById(R.id.btnGoHome);
        rvSupermarkets = findViewById(R.id.rvSupermarkets);

        // 2. Back arrow button listener
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        // 3. Direct "Back to Home" button listener
        btnGoHome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(SupermarketActivity.this, HomeActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                startActivity(intent);
                finish();
            }
        });

        // 4. Open Google Maps Search Intent
        btnOpenGoogleMaps.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                searchNearbySupermarketsOnMaps();
            }
        });

        // 5. Setup RecyclerView
        supermarketList = Supermarket.getSampleSupermarkets();
        adapter = new SupermarketAdapter(this, supermarketList);

        rvSupermarkets.setLayoutManager(new LinearLayoutManager(this));
        rvSupermarkets.setAdapter(adapter);
    }

    private void searchNearbySupermarketsOnMaps() {
        try {
            Uri gmmIntentUri = Uri.parse("geo:0,0?q=supermarket+organic+health+food");
            Intent mapIntent = new Intent(Intent.ACTION_VIEW, gmmIntentUri);
            mapIntent.setPackage("com.google.android.apps.maps");
            startActivity(mapIntent);
        } catch (Exception e) {
            try {
                String webUrl = "https://www.google.com/maps/search/?api=1&query=supermarket+organic+health+food";
                Intent webIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(webUrl));
                startActivity(webIntent);
            } catch (Exception ex) {
                Toast.makeText(this, "לא ניתן לפתוח את מפות Google", Toast.LENGTH_SHORT).show();
            }
        }
    }
}
