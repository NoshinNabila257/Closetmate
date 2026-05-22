package com.example.closetmate;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class AboutActivity extends AppCompatActivity {

    ImageView menuBtn;
    LinearLayout homeNav, wardrobeNav, plannerNav, profileNav;

    // AI Feature Cards Mapping
    LinearLayout sustainableCard, intelligentCard;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_about);

        // XML Views Binding
        menuBtn = findViewById(R.id.menuBtn);
        homeNav = findViewById(R.id.homeNav);
        wardrobeNav = findViewById(R.id.wardrobeNav);
        plannerNav = findViewById(R.id.plannerNav);
        profileNav = findViewById(R.id.profileNav);

        // Dynamic extraction of Feature Cards without changing XML IDs
        try {
            // content view -> main LinearLayout -> ScrollView
            LinearLayout mainLayout = (LinearLayout) ((ViewGroup) findViewById(android.R.id.content)).getChildAt(0);
            View scrollView = mainLayout.getChildAt(1);
            LinearLayout scrollChild = (LinearLayout) ((ViewGroup) scrollView).getChildAt(0);

            // The third element inside scrollChild is the horizontal feature cards layout (index 2)
            LinearLayout cardsContainer = (LinearLayout) scrollChild.getChildAt(2);

            sustainableCard = (LinearLayout) cardsContainer.getChildAt(0);
            intelligentCard = (LinearLayout) cardsContainer.getChildAt(1);
        } catch (Exception e) {
            e.printStackTrace();
        }

        // --- SIMPLE LOGIC BASED AI TRIGGERS ---

        if (sustainableCard != null) {
            sustainableCard.setOnClickListener(v -> {
                // AI Logic: Maximize existing clothes by tracking least worn items
                Toast.makeText(this,
                        "AI Scan: Analyzing your wardrobe... Try wearing your 'Lilac Jamdani' today to maximize usage!",
                        Toast.LENGTH_LONG).show();
            });
        }

        if (intelligentCard != null) {
            intelligentCard.setOnClickListener(v -> {
                // AI Logic: Suggesting smart combos based on context simulation
                Toast.makeText(this,
                        "AI Suggestion: Heavy Rain detected. Smart Match: Cloud Blue Kurti with White Palazzo is recommended!",
                        Toast.LENGTH_LONG).show();
            });
        }

        // --- NAVIGATION HANDLERS ---

        // Back to Settings Page
        menuBtn.setOnClickListener(v -> finish());

        homeNav.setOnClickListener(v ->
                startActivity(new Intent(AboutActivity.this, DashboardActivity.class)));

        wardrobeNav.setOnClickListener(v ->
                startActivity(new Intent(AboutActivity.this, WardrobeActivity.class)));

        plannerNav.setOnClickListener(v ->
                startActivity(new Intent(AboutActivity.this, PlannerActivity.class)));

        // Profile navigation goes back to Settings setup
        profileNav.setOnClickListener(v ->
                startActivity(new Intent(AboutActivity.this, SettingsActivity.class)));
    }
}