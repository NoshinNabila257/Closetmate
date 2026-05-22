package com.example.closetmate;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class SavedActivity extends AppCompatActivity {

    LinearLayout homeNav, wardrobeNav, plannerNav, profileNav;
    LinearLayout curatedAiBtn;
    FrameLayout box1, box2, box3, box4;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_saved);

        // Find Bottom Navigation View Groups
        homeNav = findViewById(R.id.homeNav);
        wardrobeNav = findViewById(R.id.wardrobeNav);
        plannerNav = findViewById(R.id.plannerNav);
        profileNav = findViewById(R.id.profileNav);

        // Dynamic extraction of the 4 FrameLayouts from XML structure without changing design
        try {
            LinearLayout mainScrollChild = (LinearLayout) ((ViewGroup) findViewById(android.R.id.content)).getChildAt(0);
            View scrollView = mainScrollChild.getChildAt(1);
            LinearLayout scrollChild = (LinearLayout) ((ViewGroup) scrollView).getChildAt(0);

            LinearLayout row1 = (LinearLayout) scrollChild.getChildAt(2);
            box1 = (FrameLayout) row1.getChildAt(0);
            box2 = (FrameLayout) row1.getChildAt(1);

            LinearLayout row2 = (LinearLayout) scrollChild.getChildAt(3);
            box3 = (FrameLayout) row2.getChildAt(0);
            box4 = (FrameLayout) row2.getChildAt(1);

            // Dynamic extraction of Curated AI Bar
            curatedAiBtn = (LinearLayout) scrollChild.getChildAt(4);
        } catch (Exception e) {
            e.printStackTrace();
        }

        // ================= HEART TOGGLES =================
        setupHeart(R.id.love1);
        setupHeart(R.id.love2);
        setupHeart(R.id.love3);
        setupHeart(R.id.love4);

        // ================= BOX CLICKS -> DETAILS CONNECTION =================
        if (box1 != null) {
            box1.setOnClickListener(v -> openDetailsPage("Jamdani Combo"));
        }
        if (box2 != null) {
            box2.setOnClickListener(v -> openDetailsPage("Royal Panjabi"));
        }
        if (box3 != null) {
            box3.setOnClickListener(v -> openDetailsPage("Floral Muse"));
        }
        if (box4 != null) {
            box4.setOnClickListener(v -> openDetailsPage("Silver Set"));
        }

        // ================= CURATED AI BOX ACTION =================
        if (curatedAiBtn != null) {
            curatedAiBtn.setOnClickListener(v -> {
                Toast.makeText(this, "Loading New AI Suggestions...", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(SavedActivity.this, AlternativeActivity.class));
            });
        }

        // ================= BOTTOM NAVIGATION LOGIC =================
        if (homeNav != null) {
            homeNav.setOnClickListener(v ->
                    startActivity(new Intent(this, DashboardActivity.class)));
        }
        if (wardrobeNav != null) {
            wardrobeNav.setOnClickListener(v ->
                    startActivity(new Intent(this, WardrobeActivity.class)));
        }
        if (plannerNav != null) {
            plannerNav.setOnClickListener(v ->
                    startActivity(new Intent(this, PlannerActivity.class)));
        }
        if (profileNav != null) {
            profileNav.setOnClickListener(v ->
                    startActivity(new Intent(this, ProfileActivity.class)));
        }
    }

    // Helper method to transition into DetailsActivity with content parameters
    private void openDetailsPage(String comboName) {
        Intent intent = new Intent(SavedActivity.this, DetailsActivity.class);
        intent.putExtra("item_name", comboName);
        startActivity(intent);
    }

    // ❤️ HEART TOGGLE FUNCTION
    private void setupHeart(int id) {
        ImageView heart = findViewById(id);
        if (heart != null) {
            heart.setTag(false); // Using tag to reliably track state
            heart.setOnClickListener(v -> {
                boolean isLiked = (boolean) heart.getTag();
                if (!isLiked) {
                    heart.setColorFilter(Color.RED);
                    heart.setTag(true);
                } else {
                    heart.setColorFilter(Color.WHITE);
                    heart.setTag(false);
                }
            });
        }
    }
}