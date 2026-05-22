package com.example.closetmate;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Random;

public class AlternativeActivity extends AppCompatActivity {

    // UI Elements
    Button shuffleBtn;
    ImageView menuIcon, profileIcon;
    LinearLayout card1, card2, blueCard;
    LinearLayout homeNav, wardrobeNav, plannerNav, profileNav;

    // Card View References for Shuffling
    ImageView imgCard1, imgCard2;
    TextView titleCard1, descCard1, titleCard2, descCard2, titleBlueCard;

    // Static Dataset for Simple Logic AI Shuffling
    private final String[] traditionalTitles = {"Lilac Jamdani Outfit",
            "Crimson Silk Saree", "Designer Katan Saree"};
    private final int[] traditionalImages = {R.drawable.jamdani, R.drawable.saree, R.drawable.saree};

    private final String[] workwearTitles = {"Cloud Blue Kurti",
            "Elegant Cotton Panjabi", "Formal Office Blazer"};
    private final int[] workwearImages = {R.drawable.cloud_blue_kurti, R.drawable.kurta, R.drawable.shirt};

    private final String[] casualTitles = {"Basic Tee & High-Waist Denim",
            "Casual Polo & Chinos", "Trendy Kurti & Leggings"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_alternative);

        // Find Elements by ID
        shuffleBtn = findViewById(R.id.shuffleBtn);
        menuIcon = findViewById(R.id.menuIcon);
        profileIcon = findViewById(R.id.profile_icon);

        card1 = findViewById(R.id.card1);
        card2 = findViewById(R.id.card2);
        blueCard = findViewById(R.id.blueCard);

        imgCard1 = findViewById(R.id.imgCard1);
        titleCard1 = findViewById(R.id.titleCard1);
        descCard1 = findViewById(R.id.descCard1);

        imgCard2 = findViewById(R.id.imgCard2);
        titleCard2 = findViewById(R.id.titleCard2);
        descCard2 = findViewById(R.id.descCard2);

        titleBlueCard = findViewById(R.id.titleBlueCard);

        // Bottom Navigation Find
        homeNav = findViewById(R.id.homeNav);
        wardrobeNav = findViewById(R.id.wardrobeNav);
        plannerNav = findViewById(R.id.plannerNav);
        profileNav = findViewById(R.id.profileNav);

        // ================= BUTTON CLICKS & NAVIGATION =================

        // Top Icons Action
        if (menuIcon != null) {
            menuIcon.setOnClickListener(v -> startActivity(new Intent
                    (this, SettingsActivity.class)));
        }
        if (profileIcon != null) {
            profileIcon.setOnClickListener(v -> startActivity(new Intent
                    (this, ProfileActivity.class)));
        }

        // Card 1 Click -> Open Details
        if (card1 != null) {
            card1.setOnClickListener(v -> {
                Intent intent = new Intent(AlternativeActivity.this, DetailsActivity.class);
                intent.putExtra("item_name", titleCard1.getText().toString());
                startActivity(intent);
            });
        }

        // Card 2 Click -> Open Details
        if (card2 != null) {
            card2.setOnClickListener(v -> {
                Intent intent = new Intent(AlternativeActivity.this, DetailsActivity.class);
                intent.putExtra("item_name", titleCard2.getText().toString());
                startActivity(intent);
            });
        }

        // Blue Card Click -> Save / Setup Outfit
        if (blueCard != null) {
            blueCard.setOnClickListener(v -> {
                Intent intent = new Intent(AlternativeActivity.this, SavedActivity.class);
                startActivity(intent);
                Toast.makeText(this, "Opening Saved Outfit Setup", Toast.LENGTH_SHORT).show();
            });
        }

        // Inside Blue Card Wardrobe Icon Click Action
        ImageView wardrobeIconInner = findViewById(R.id.wardrobeIconInner);
        if (wardrobeIconInner != null) {
            wardrobeIconInner.setOnClickListener(v -> {
                Toast.makeText(this, "Checking matching item status in Wardrobe...", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(this, WardrobeActivity.class));
            });
        }

        // Shuffle Suggestions Button Action (Simple AI Logic)
        if (shuffleBtn != null) {
            shuffleBtn.setOnClickListener(v -> {
                Random random = new Random();

                int index1 = random.nextInt(traditionalTitles.length);
                int index2 = random.nextInt(workwearTitles.length);
                int index3 = random.nextInt(casualTitles.length);

                // Update UI Components Dynamically
                imgCard1.setImageResource(traditionalImages[index1]);
                titleCard1.setText(traditionalTitles[index1]);

                imgCard2.setImageResource(workwearImages[index2]);
                titleCard2.setText(workwearTitles[index2]);

                titleBlueCard.setText(casualTitles[index3]);

                Toast.makeText(this, "✦ New AI Outfits Regenerated!", Toast.LENGTH_SHORT).show();
            });
        }

        // ================= BOTTOM NAVIGATION LOGIC =================
        if (homeNav != null) homeNav.setOnClickListener(v ->
                startActivity(new Intent(this, DashboardActivity.class)));
        if (wardrobeNav != null) wardrobeNav.setOnClickListener(v ->
                startActivity(new Intent(this, WardrobeActivity.class)));
        if (plannerNav != null) plannerNav.setOnClickListener(v ->
                startActivity(new Intent(this, PlannerActivity.class)));
        if (profileNav != null) profileNav.setOnClickListener(v ->
                startActivity(new Intent(this, ProfileActivity.class)));
    }
}
