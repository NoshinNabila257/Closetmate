package com.example.closetmate;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class DashboardActivity extends AppCompatActivity {

    LinearLayout addBox, browseBox;
    LinearLayout weatherBox, aiBox;
    LinearLayout homeNav, wardrobeNav, plannerNav, profileNav;

    ImageView topProfileBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        topProfileBtn = findViewById(R.id.topProfileBtn);

        // TOP BUTTONS
        addBox = findViewById(R.id.addBox);
        browseBox = findViewById(R.id.browseBox);

        // WEATHER & AI BOX FIND VIEW
        weatherBox = findViewById(R.id.weatherBox);
        aiBox = findViewById(R.id.aiBox);

        // BOTTOM NAV
        homeNav = findViewById(R.id.homeNav);
        wardrobeNav = findViewById(R.id.wardrobeNav);
        plannerNav = findViewById(R.id.plannerNav);
        profileNav = findViewById(R.id.profileNav);

        // প্রোফাইল আইকন ক্লিক -> SettingsActivity এনাবল করা হলো
        if (topProfileBtn != null) {
            topProfileBtn.setOnClickListener(v ->
                    startActivity(new Intent(DashboardActivity.this, SettingsActivity.class))
            );
        }

        // ADD ITEM
        addBox.setOnClickListener(v ->
                startActivity(new Intent(DashboardActivity.this, AddActivity.class))
        );

        // BROWSE ALL
        browseBox.setOnClickListener(v -> {
            Toast.makeText(DashboardActivity.this, "Browsing features coming soon!", Toast.LENGTH_SHORT).show();
        });

        // WEATHER BOX CLICK ACTION
        weatherBox.setOnClickListener(v -> {
            Toast.makeText(DashboardActivity.this, "Location: Saidpur, Nilphamari\nCurrent Temperature: 34°C", Toast.LENGTH_LONG).show();
        });

        // AI POWERED OUTFIT SUGGESTION (Simple Logic Based AI)
        aiBox.setOnClickListener(v -> {

            int currentTemperature = 34;
            String weatherCondition = "Sunny";

            String aiRecommendation;

            if (currentTemperature >= 30) {
                aiRecommendation = "☀️ It's quite hot (" + currentTemperature + "°C) in Saidpur today!\n\n" +
                        "AI Suggestion:\n" +
                        "• For Women: A light cotton Saree or a comfortable breathable Kurta.\n" +
                        "• For Men: A light-colored Cotton Shirt or Panjabi with breathable pants.\n\n" +
                        "Stay hydrated and avoid dark synthetic fabrics!";
            } else if (currentTemperature < 30 && currentTemperature >= 20) {
                aiRecommendation = "⛅ The weather is pleasant today.\n\n" +
                        "AI Suggestion: You can wear your favorite Kurta, Panjabi, or a casual Shirt/Pant combo comfortably.";
            } else {
                aiRecommendation = "❄️ It's chilly outside.\n\n" +
                        "AI Suggestion: Consider layering your outfit with a jacket or shawl over your Kurta or Shirt.";
            }

            new AlertDialog.Builder(DashboardActivity.this)
                    .setTitle("🤖 ClosetMate AI Suggestion")
                    .setMessage(aiRecommendation)
                    .setPositiveButton("Awesome!", (dialog, which) -> {
                        dialog.dismiss();
                        // Awesome বাটন ক্লিকে Next Flow অনুযায়ী SuggestionActivity-তে যাবে
                        Intent intent = new Intent(DashboardActivity.this, SuggestionActivity.class);
                        startActivity(intent);
                    })
                    .show();
        });

        // HOME (Dashboard same page)
        homeNav.setOnClickListener(v -> {
            // already in dashboard → nothing
        });

        // WARDROBE
        wardrobeNav.setOnClickListener(v ->
                startActivity(new Intent(DashboardActivity.this, WardrobeActivity.class))
        );

        // PLANNER
        plannerNav.setOnClickListener(v ->
                startActivity(new Intent(DashboardActivity.this, PlannerActivity.class))
        );

        // PROFILE
        profileNav.setOnClickListener(v ->
                startActivity(new Intent(DashboardActivity.this, ProfileActivity.class))
        );
    }
}