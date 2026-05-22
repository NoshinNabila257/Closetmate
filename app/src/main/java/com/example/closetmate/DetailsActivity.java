package com.example.closetmate;

import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class DetailsActivity extends AppCompatActivity {

    Button useTodayBtn;
    ImageView titleHeart;
    ImageView mainDress, profileIcon; // profileIcon যুক্ত করা হলো গ্লোবাল নেভিগেশনের জন্য

    TextView eidTag, casualTag, formalTag, weddingTag, holudTag;

    private static final int PICK_IMAGE = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        // ================= DYNAMIC DATA RECEIVER FROM SAVED PAGE =================
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            String incomingOutfitName = extras.getString("item_name");

            android.view.View heartIcon = findViewById(R.id.titleHeart);
            if (heartIcon != null && incomingOutfitName != null) {
                android.view.ViewGroup titleLayout = (android.view.ViewGroup) heartIcon.getParent();
                if (titleLayout != null) {
                    TextView mainTitleText = (TextView) titleLayout.getChildAt(0);
                    if (mainTitleText != null) {
                        mainTitleText.setText(incomingOutfitName);
                    }
                }
            }
        }
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_details);

        mainDress = findViewById(R.id.mainDress);
        profileIcon = findViewById(R.id.profile_icon); // XML থেকে প্রোফাইল আইকন ট্র্যাক

        eidTag = findViewById(R.id.eidTag);
        casualTag = findViewById(R.id.casualTag);
        formalTag = findViewById(R.id.formalTag);
        weddingTag = findViewById(R.id.weddingTag);
        holudTag = findViewById(R.id.holudTag);

        // প্রোফাইল আইকন ক্লিক -> SettingsActivity গ্লোবাল এনাবল
        if (profileIcon != null) {
            profileIcon.setOnClickListener(v ->
                    startActivity(new Intent(DetailsActivity.this, SettingsActivity.class))
            );
        }

        mainDress.setOnClickListener(v -> {
            Intent gallery = new Intent(
                    Intent.ACTION_PICK,
                    MediaStore.Images.Media.EXTERNAL_CONTENT_URI
            );
            startActivityForResult(gallery, PICK_IMAGE);
        });

        useTodayBtn = findViewById(R.id.useTodayBtn);

        useTodayBtn.setOnClickListener(v ->
                startActivity(new Intent(
                        DetailsActivity.this,
                        ProfileActivity.class
                ))
        );

        // CATEGORY CLICK
        ImageView top = findViewById(R.id.topSection);
        ImageView dupatta = findViewById(R.id.dupattaSection);
        ImageView footwear = findViewById(R.id.footwearSection);
        ImageView watch = findViewById(R.id.watchSection);

        top.setOnClickListener(v ->
                startActivity(new Intent(
                        DetailsActivity.this,
                        TopGalleryActivity.class)));

        dupatta.setOnClickListener(v ->
                startActivity(new Intent(
                        DetailsActivity.this,
                        DupattaGalleryActivity.class)));

        footwear.setOnClickListener(v ->
                startActivity(new Intent(
                        DetailsActivity.this,
                        FootwearGalleryActivity.class)));

        watch.setOnClickListener(v ->
                startActivity(new Intent(
                        DetailsActivity.this,
                        WatchGalleryActivity.class)));

        // HEART TOGGLE
        titleHeart = findViewById(R.id.titleHeart);
        titleHeart.setTag(false);

        titleHeart.setOnClickListener(v -> {
            boolean liked = (boolean) titleHeart.getTag();

            if (!liked) {
                titleHeart.setColorFilter(
                        Color.parseColor("#7E57C2")
                );
                titleHeart.setTag(true);
            } else {
                titleHeart.setColorFilter(Color.WHITE);
                titleHeart.setTag(false);
            }
        });

        // TAG LOGIC
        eidTag.setOnClickListener(v ->
                mainDress.setImageResource(R.drawable.eid_outfit));

        casualTag.setOnClickListener(v ->
                mainDress.setImageResource(R.drawable.casual_outfit));

        formalTag.setOnClickListener(v ->
                mainDress.setImageResource(R.drawable.formal_outfit));

        weddingTag.setOnClickListener(v ->
                mainDress.setImageResource(R.drawable.wedding_outfit));

        holudTag.setOnClickListener(v ->
                mainDress.setImageResource(R.drawable.holud_outfit));
    }

    @Override
    protected void onActivityResult(
            int requestCode,
            int resultCode,
            Intent data
    ) {
        super.onActivityResult(
                requestCode,
                resultCode,
                data
        );

        if (requestCode == PICK_IMAGE
                && resultCode == RESULT_OK
                && data != null) {

            Uri imageUri = data.getData();
            mainDress.setImageURI(imageUri);
        }
    }
}