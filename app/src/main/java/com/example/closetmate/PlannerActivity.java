package com.example.closetmate;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class PlannerActivity extends AppCompatActivity {

    LinearLayout homeNav, wardrobeNav, profileNav, plannerNav;
    TextView filterAll, filterSaree, filterBlouses, filterJewelry;
    ImageView imgSaree, imgJewelry, imgShirt, imgRing, imgBag, imgBlouse;
    ImageView bigImageView, scanBtn, searchIcon, profileIcon; // profileIcon গ্লোবাল নেভিগেশনের জন্য যুক্ত
    TextView outfitNameTxt, outfitSeasonTxt;
    LinearLayout saveOutfitBtn;

    // এআই লজিকের জন্য ট্র্যাক রাখার ভ্যারিয়েবল
    private String currentSelectedCategory = "Saree";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_planner);

        // BOTTOM NAV FIND
        homeNav = findViewById(R.id.homeNav);
        wardrobeNav = findViewById(R.id.wardrobeNav);
        profileNav = findViewById(R.id.profileNav);
        plannerNav = findViewById(R.id.plannerNav);

        // FILTER FIND
        filterAll = findViewById(R.id.filterAll);
        filterSaree = findViewById(R.id.filterSaree);
        filterBlouses = findViewById(R.id.filterBlouses);
        filterJewelry = findViewById(R.id.filterJewelry);

        // SMALL IMAGES FIND
        imgSaree = findViewById(R.id.imgSaree);
        imgJewelry = findViewById(R.id.imgJewelry);
        imgShirt = findViewById(R.id.imgShirt);
        imgRing = findViewById(R.id.imgRing);
        imgBag = findViewById(R.id.imgBag);
        imgBlouse = findViewById(R.id.imgBlouse);

        // BIG IMAGE & DETAILS FIND
        bigImageView = findViewById(R.id.bigImageView);
        scanBtn = findViewById(R.id.scanBtn);
        searchIcon = findViewById(R.id.searchIcon);
        profileIcon = findViewById(R.id.profile_icon); // XML থেকে প্রোফাইল আইডি ফাইন্ড

        // প্রোফাইল আইকন ক্লিক -> SettingsActivity গ্লোবাল মুভমেন্ট
        if (profileIcon != null) {
            profileIcon.setOnClickListener(v ->
                    startActivity(new Intent(PlannerActivity.this, SettingsActivity.class))
            );
        }

        outfitNameTxt = findViewById(findViewById(R.id.outfitNameTxt) != null ? R.id.outfitNameTxt : getResources().getIdentifier("outfitNameTxt", "id", getPackageName()));
        outfitSeasonTxt = findViewById(findViewById(R.id.outfitSeasonTxt) != null ? R.id.outfitSeasonTxt : getResources().getIdentifier("outfitSeasonTxt", "id", getPackageName()));
        saveOutfitBtn = findViewById(findViewById(R.id.saveOutfitBtn) != null ? R.id.saveOutfitBtn : getResources().getIdentifier("saveOutfitBtn", "id", getPackageName()));

        // --- FILTER CLICKS ---
        if(filterAll != null) filterAll.setOnClickListener(v ->
                Toast.makeText(this, "Showing all items", Toast.LENGTH_SHORT).show());
        if(filterSaree != null) filterSaree.setOnClickListener(v ->
                Toast.makeText(this, "Filtered: Sarees", Toast.LENGTH_SHORT).show());
        if(filterBlouses != null) filterBlouses.setOnClickListener(v ->
                Toast.makeText(this, "Filtered: Blouses", Toast.LENGTH_SHORT).show());
        if(filterJewelry != null) filterJewelry.setOnClickListener(v ->
                Toast.makeText(this, "Filtered: Jewelry", Toast.LENGTH_SHORT).show());

        // --- SMALL IMAGES CLICK TO BIG IMAGE ---
        if(imgSaree != null) imgSaree.setOnClickListener(v -> {
            bigImageView.setImageResource(R.drawable.saree);
            currentSelectedCategory = "Saree";
        });
        if(imgJewelry != null) imgJewelry.setOnClickListener(v -> {
            bigImageView.setImageResource(R.drawable.jewelry);
            currentSelectedCategory = "Jewelry";
        });
        if(imgShirt != null) imgShirt.setOnClickListener(v -> {
            bigImageView.setImageResource(R.drawable.shirt);
            currentSelectedCategory = "Shirt";
        });
        if(imgRing != null) imgRing.setOnClickListener(v -> {
            bigImageView.setImageResource(R.drawable.ring);
            currentSelectedCategory = "Ring";
        });
        if(imgBag != null) imgBag.setOnClickListener(v -> {
            bigImageView.setImageResource(R.drawable.bag);
            currentSelectedCategory = "Bag";
        });
        if(imgBlouse != null) imgBlouse.setOnClickListener(v -> {
            bigImageView.setImageResource(R.drawable.blouse);
            currentSelectedCategory = "Blouse";
        });

        // --- SEARCH ICON CLICK ACTION ---
        if (searchIcon != null) {
            searchIcon.setOnClickListener(v -> {
                final EditText inputSearch = new EditText(PlannerActivity.this);
                inputSearch.setHint("e.g. Saree, Shirt, Jewelry");
                inputSearch.setPadding(40, 30, 40, 30);

                new AlertDialog.Builder(PlannerActivity.this)
                        .setTitle("🔍 Search Wardrobe Items")
                        .setMessage("Enter item name to search:")
                        .setView(inputSearch)
                        .setPositiveButton("Search", (dialog, which) -> {
                            String query = inputSearch.getText().toString().trim().toLowerCase();

                            if (query.isEmpty()) {
                                Toast.makeText(this, "Please enter something to search!", Toast.LENGTH_SHORT).show();
                            } else if (query.contains("saree")) {
                                bigImageView.setImageResource(R.drawable.saree);
                                currentSelectedCategory = "Saree";
                                Toast.makeText(this, "Match found: Saree loaded!", Toast.LENGTH_SHORT).show();
                            } else if (query.contains("shirt")) {
                                bigImageView.setImageResource(R.drawable.shirt);
                                currentSelectedCategory = "Shirt";
                                Toast.makeText(this, "Match found: Shirt loaded!", Toast.LENGTH_SHORT).show();
                            } else if (query.contains("jewelry") || query.contains("ring")) {
                                bigImageView.setImageResource(R.drawable.jewelry);
                                currentSelectedCategory = "Jewelry";
                                Toast.makeText(this, "Match found: Jewelry loaded!", Toast.LENGTH_SHORT).show();
                            } else {
                                Toast.makeText(this, "No items found matching: '" + query + "'", Toast.LENGTH_SHORT).show();
                            }
                        })
                        .setNegativeButton("Cancel", (dialog, which) -> dialog.dismiss())
                        .show();
            });
        }

        // --- SIMPLE LOGIC BASED AI SCANNER ---
        if(scanBtn != null) {
            scanBtn.setOnClickListener(v -> {
                if (currentSelectedCategory.equals("Saree")) {
                    outfitNameTxt.setText("Outfit Name: Social Gathering /Festival");
                    outfitSeasonTxt.setText("Season: Summer / Autumn");
                } else if (currentSelectedCategory.equals("Jewelry") ||
                        currentSelectedCategory.equals("Ring")) {
                    outfitNameTxt.setText("Outfit Name: Wedding Reception Match");
                    outfitSeasonTxt.setText("Season: All Season Accessory");
                } else if (currentSelectedCategory.equals("Shirt")) {
                    outfitNameTxt.setText("Outfit Name: Casual Casual Wear");
                    outfitSeasonTxt.setText("Season: Summer");
                } else {
                    outfitNameTxt.setText("Outfit Name: Modern Trendy Combo");
                    outfitSeasonTxt.setText("Season: Spring");
                }
                Toast.makeText(this, "🤖 AI Auto-Matching Completed!", Toast.LENGTH_SHORT).show();
            });
        }

        // --- SAVE OUTFIT ---
        if(saveOutfitBtn != null) {
            saveOutfitBtn.setOnClickListener(v ->
                    Toast.makeText(this,
                            "Outfit successfully saved to your Closet!", Toast.LENGTH_LONG).show()
            );
        }

        // --- BOTTOM NAV NAVIGATION ---
        if(homeNav != null) homeNav.setOnClickListener(v ->
                startActivity(new Intent(this, DashboardActivity.class)));
        if(wardrobeNav != null) wardrobeNav.setOnClickListener(v ->
                startActivity(new Intent(this, WardrobeActivity.class)));
        if(profileNav != null) profileNav.setOnClickListener(v ->
                startActivity(new Intent(this, ProfileActivity.class)));
        if(plannerNav != null) plannerNav.setOnClickListener(v -> {  });
    }
}