package com.example.closetmate;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {

    Button favBtn, recentBtn;
    LinearLayout itemsBox, outfitsBox;
    LinearLayout homeNav, wardrobeNav, plannerNav, profileNav;
    LinearLayout styleDnaParentLayout;
    TextView styleDnaText;
    ImageView topProfile;

    // Simple Logic Based AI State Variables
    private int recentDays = 2;
    private int dnaToggleCounter = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        // ================= FIND VIEWS FROM XML =================
        favBtn = findViewById(R.id.favBtn);
        recentBtn = findViewById(R.id.recentBtn);

        itemsBox = findViewById(R.id.itemsBox);
        outfitsBox = findViewById(R.id.outfitsBox);

        styleDnaParentLayout = findViewById(R.id.styleDnaParentLayout);
        styleDnaText = findViewById(R.id.styleDnaText);
        topProfile = findViewById(R.id.topProfile);

        // Navigation Views
        homeNav = findViewById(R.id.homeNav);
        wardrobeNav = findViewById(R.id.wardrobeNav);
        plannerNav = findViewById(R.id.plannerNav);
        profileNav = findViewById(R.id.profileNav);

        // ================= HEART ICON TINT BACKWARD COMPATIBILITY =================
        Drawable heart = getResources().getDrawable(R.drawable.icon_heart);
        if (heart != null) {
            heart.setTint(Color.RED);
            favBtn.setCompoundDrawablesWithIntrinsicBounds(heart, null, null, null);
        }

        // ================= BUTTON & BOX CLICK LOGIC =================

        // ১. Top Profile Header Icon -> Opens SettingsActivity
        if (topProfile != null) {
            topProfile.setOnClickListener(v -> {
                startActivity(new Intent(ProfileActivity.this, SettingsActivity.class));
            });
        }

        // ২. Favorites Button Click -> Moves to SavedActivity
        if (favBtn != null) {
            favBtn.setOnClickListener(v ->
                    startActivity(new Intent(ProfileActivity.this, SavedActivity.class))
            );
        }

        // 3. ITEMS Box Click -> Opens WardrobeActivity
        if (itemsBox != null) {
            itemsBox.setOnClickListener(v -> {
                Toast.makeText(this, "Opening your 25 Wardrobe Items", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(ProfileActivity.this, WardrobeActivity.class));
            });
        }

        // 4. OUTFITS Box Click -> Opens SavedActivity
        if (outfitsBox != null) {
            outfitsBox.setOnClickListener(v -> {
                Toast.makeText(this, "Opening your 5 Saved Outfit Combos", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(ProfileActivity.this, SavedActivity.class));
            });
        }

        // 5. Recently Worn Button Click -> Updatable Dynamic Day Counter (Logic Based AI)
        if (recentBtn != null) {
            recentBtn.setOnClickListener(v -> {
                recentDays++; // সিম্পল এআই ইনক্রিমেন্ট লজিক
                if (recentDays > 7) {
                    recentDays = 1; // লুপ ট্র্যাকিং রিসেট
                }
                recentBtn.setText("Recently Worn   " + recentDays + " days ago");
                Toast.makeText(this, "Last worn timestamp updated via AI Analysis", Toast.LENGTH_SHORT).show();
            });
        }

        // ৬. Style DNA Box Click -> Toggles DNA dynamically based on simulated closet scanning
        if (styleDnaParentLayout != null && styleDnaText != null) {
            styleDnaParentLayout.setOnClickListener(v -> {
                dnaToggleCounter++;
                if (dnaToggleCounter % 3 == 1) {
                    styleDnaText.setText("Your Style DNA: Traditional (Jamdani)");
                    Toast.makeText(this, "AI Wardrobe Metric: Style updated to Traditional", Toast.LENGTH_SHORT).show();
                } else if (dnaToggleCounter % 3 == 2) {
                    styleDnaText.setText("Your Style DNA: Minimalist");
                    Toast.makeText(this, "AI Wardrobe Metric: Style updated to Minimalist", Toast.LENGTH_SHORT).show();
                } else {
                    styleDnaText.setText("Your Style DNA: Floral");
                    Toast.makeText(this, "AI Wardrobe Metric: Style updated to Floral", Toast.LENGTH_SHORT).show();
                }
            });
        }

        // ================= BOTTOM NAVIGATION BUTTON ACTIONS =================
        if (homeNav != null) {
            homeNav.setOnClickListener(v -> startActivity(new Intent(this, DashboardActivity.class)));
        }
        if (wardrobeNav != null) {
            wardrobeNav.setOnClickListener(v -> startActivity(new Intent(this, WardrobeActivity.class)));
        }
        if (plannerNav != null) {
            plannerNav.setOnClickListener(v -> startActivity(new Intent(this, PlannerActivity.class)));
        }
        if (profileNav != null) {
            profileNav.setOnClickListener(v -> {
                Toast.makeText(this, "You are already on Profile Page", Toast.LENGTH_SHORT).show();
            });
        }
    }
}