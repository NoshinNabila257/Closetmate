package com.example.closetmate;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class SuggestionActivity extends AppCompatActivity {

    Button addPlannerBtn;
    String selectedWeather, selectedOccasion;
    ImageView outfitImage, profileIcon;

    ImageView gridMainItem, gridWatchItem, gridShoesItem;
    TextView suggestionTitle, cardItemTitle, cardItemDescription;
    TextView tagBreathable, tagDryClean;

    String currentMainItemName = "";
    String currentMainItemDesc = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_suggestion);

        selectedWeather = getIntent().getStringExtra("weather");
        selectedOccasion = getIntent().getStringExtra("occasion");

        outfitImage = findViewById(R.id.outfitImage);
        profileIcon = findViewById(R.id.profile_icon);

        gridMainItem = findViewById(R.id.gridMainItem);
        gridWatchItem = findViewById(R.id.gridWatchItem);
        gridShoesItem = findViewById(R.id.gridShoesItem);

        suggestionTitle = findViewById(R.id.suggestionTitle);
        cardItemTitle = findViewById(R.id.cardItemTitle);
        cardItemDescription = findViewById(R.id.cardItemDescription);

        tagBreathable = findViewById(R.id.tagBreathable);
        tagDryClean = findViewById(R.id.tagDryClean);
        addPlannerBtn = findViewById(R.id.addPlannerBtn);

        // প্রোফাইল আইকন ক্লিক -> SettingsActivity গ্লোবাল এনাবল
        if (profileIcon != null) {
            profileIcon.setOnClickListener(v ->
                    startActivity(new Intent(SuggestionActivity.this, SettingsActivity.class))
            );
        }

        // ট্যাগ বাটন সমূহের ক্লিক লজিক
        tagBreathable.setOnClickListener(v ->
                Toast.makeText(this, "Fabric Performance: High Breathability Material Verified", Toast.LENGTH_SHORT).show()
        );

        tagDryClean.setOnClickListener(v ->
                Toast.makeText(this, "Care Guide: Professional Dry Clean Recommended for longevity", Toast.LENGTH_SHORT).show()
        );

        if(selectedWeather == null || selectedOccasion == null){
            selectedWeather = "Spring";
            selectedOccasion = "Eid";
        }

        suggestionTitle.setText(selectedOccasion + " Core Ensemble");

        // ================= SIMPLIFIED LOGIC BASED AI SYSTEM =================

        // ১. HOT WEATHER LOGIC
        if(selectedWeather.equals("Hot")){
            if(selectedOccasion.equals("Casual") || selectedOccasion.equals("Social")){
                outfitImage.setImageResource(R.drawable.shirt);
                gridMainItem.setImageResource(R.drawable.shirt);
                currentMainItemName = "Casual Cotton Summer Shirt";
                currentMainItemDesc = "Lightweight breathable cotton shirt crafted for hot humid days. Keeps you cool during outdoor tasks.";
            } else {
                outfitImage.setImageResource(R.drawable.shirt);
                gridMainItem.setImageResource(R.drawable.shirt);
                currentMainItemName = "Premium Formal Cotton Shirt";
                currentMainItemDesc = "Finely stitched premium cotton formal wear. Best suited for high-temperature indoor official setups.";
            }
        }

        // ২. RAIN WEATHER LOGIC
        else if(selectedWeather.equals("Rain")){
            outfitImage.setImageResource(R.drawable.tshirt);
            gridMainItem.setImageResource(R.drawable.tshirt);
            currentMainItemName = "Quick-Dry Active T-Shirt";
            currentMainItemDesc = "Synthetic hydrophobic blended fabric that dries rapidly. Ideal outfit setup for unpredictable rainy weather.";
        }

        // ৩. WINTER WEATHER LOGIC
        else if(selectedWeather.equals("Winter")){
            outfitImage.setImageResource(R.drawable.jacket);
            gridMainItem.setImageResource(R.drawable.jacket);
            currentMainItemName = "Insulated Modern Bomber Jacket";
            currentMainItemDesc = "Layered windshield design with thermal padding inside. Perfect winter protection layer for smart appearance.";
        }

        // ৪. SPRING / FESTIVE WEATHER LOGIC
        else if(selectedWeather.equals("Spring")){
            if(selectedOccasion.equals("Wedding") || selectedOccasion.equals("Reception")){
                outfitImage.setImageResource(R.drawable.wedding_outfit);
                gridMainItem.setImageResource(R.drawable.wedding_outfit);
                currentMainItemName = "Royal Ivory Silk Panjabi";
                currentMainItemDesc = "Premium designer wedding Sherwani outfit with detailed embroidery work. Designed for exceptional evening grand looks.";
            } else if(selectedOccasion.equals("Eid")){
                outfitImage.setImageResource(R.drawable.panjabi);
                gridMainItem.setImageResource(R.drawable.panjabi);
                currentMainItemName = "Festive Silk-Cotton Panjabi";
                currentMainItemDesc = "Crafted from blended Jamdani silk with elegant embroidery. Perfect for morning events with classic footwear.";
            } else {
                outfitImage.setImageResource(R.drawable.holud_outfit);
                gridMainItem.setImageResource(R.drawable.holud_outfit);
                currentMainItemName = "Traditional Vibrant Kurta-Panjabi";
                currentMainItemDesc = "Vibrant festive shade outfit optimized for traditional basant and pre-wedding cultural occasions.";
            }
        }

        resetToMainItemDetails();

        // ================= GRID ITEMS CLICK LISTENERS (DYNAMIC CARD HANDLING) =================

        gridMainItem.setOnClickListener(v -> resetToMainItemDetails());

        gridWatchItem.setOnClickListener(v -> {
            cardItemTitle.setText("⌚ Premium Luxury Chronograph");
            cardItemDescription.setText("Brand Spec: Stainless steel luxury quartz watch with analog dynamic dials. Accents perfectly with your selected " + currentMainItemName + ".");
            Toast.makeText(this, "Viewing Accessory: Watch Details Loaded", Toast.LENGTH_SHORT).show();
        });

        gridShoesItem.setOnClickListener(v -> {
            cardItemTitle.setText("👞 Classic Leather Formal Loafers");
            cardItemDescription.setText("Style Spec: Pure handcrafted leather shoes with cushioned inner soles. Ideal premium footwear to complete this ensemble.");
            Toast.makeText(this, "Viewing Footwear: Shoes Details Loaded", Toast.LENGTH_SHORT).show();
        });

        // Outfit Image ক্লিকে DetailsActivity-তে মুভ করবে (Next Flow)
        outfitImage.setOnClickListener(v ->
                startActivity(new Intent(SuggestionActivity.this, DetailsActivity.class))
        );

        // 'addPlannerBtn' ক্লিকে PlannerActivity-তে যাবে
        addPlannerBtn.setOnClickListener(v ->
                startActivity(new Intent(
                        SuggestionActivity.this,
                        PlannerActivity.class)));
    }

    private void resetToMainItemDetails() {
        cardItemTitle.setText(currentMainItemName);
        cardItemDescription.setText(currentMainItemDesc);
    }
}