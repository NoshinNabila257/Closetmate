package com.example.closetmate;

import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class WardrobeActivity extends AppCompatActivity {

    LinearLayout homeNav, addNav, profileNav;

    LinearLayout jamdaniCard, panjabiCard,
            kurtaCard, jewelryCard;

    TextView allBtn, traditionalBtn, sareeBtn,
            panjabiBtn, formalBtn,
            dailyBtn, jewelryBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_wardrobe);

        homeNav = findViewById(R.id.homeNav);
        addNav = findViewById(R.id.addNav);
        profileNav = findViewById(R.id.profileNav);

        jamdaniCard = findViewById(R.id.jamdaniCard);
        panjabiCard = findViewById(R.id.panjabiCard);
        kurtaCard = findViewById(R.id.kurtaCard);
        jewelryCard = findViewById(R.id.jewelryCard);

        allBtn = findViewById(R.id.allBtn);
        traditionalBtn = findViewById(R.id.traditionalBtn);
        sareeBtn = findViewById(R.id.sareeBtn);
        panjabiBtn = findViewById(R.id.panjabiBtn);
        formalBtn = findViewById(R.id.formalBtn);
        dailyBtn = findViewById(R.id.dailyBtn);
        jewelryBtn = findViewById(R.id.jewelryBtn);

        homeNav.setOnClickListener(v ->
                startActivity(new Intent(
                        WardrobeActivity.this,
                        DashboardActivity.class)));

        addNav.setOnClickListener(v ->
                startActivity(new Intent(
                        WardrobeActivity.this,
                        AddActivity.class)));

        profileNav.setOnClickListener(v ->
                startActivity(new Intent(
                        WardrobeActivity.this,
                        ProfileActivity.class)));

        allBtn.setOnClickListener(v -> {

            jamdaniCard.setVisibility(View.VISIBLE);
            panjabiCard.setVisibility(View.VISIBLE);
            kurtaCard.setVisibility(View.VISIBLE);
            jewelryCard.setVisibility(View.VISIBLE);
        });

        traditionalBtn.setOnClickListener(v -> {

            jamdaniCard.setVisibility(View.VISIBLE);
            panjabiCard.setVisibility(View.VISIBLE);

            kurtaCard.setVisibility(View.GONE);
            jewelryCard.setVisibility(View.GONE);
        });

        sareeBtn.setOnClickListener(v -> {

            jamdaniCard.setVisibility(View.VISIBLE);

            panjabiCard.setVisibility(View.GONE);
            kurtaCard.setVisibility(View.GONE);
            jewelryCard.setVisibility(View.GONE);
        });

        panjabiBtn.setOnClickListener(v -> {

            panjabiCard.setVisibility(View.VISIBLE);

            jamdaniCard.setVisibility(View.GONE);
            kurtaCard.setVisibility(View.GONE);
            jewelryCard.setVisibility(View.GONE);
        });

        formalBtn.setOnClickListener(v -> {

            kurtaCard.setVisibility(View.VISIBLE);

            jamdaniCard.setVisibility(View.GONE);
            panjabiCard.setVisibility(View.GONE);
            jewelryCard.setVisibility(View.GONE);
        });

        dailyBtn.setOnClickListener(v -> {

            kurtaCard.setVisibility(View.VISIBLE);

            jamdaniCard.setVisibility(View.GONE);
            panjabiCard.setVisibility(View.GONE);
            jewelryCard.setVisibility(View.GONE);
        });

        jewelryBtn.setOnClickListener(v -> {

            jewelryCard.setVisibility(View.VISIBLE);

            jamdaniCard.setVisibility(View.GONE);
            panjabiCard.setVisibility(View.GONE);
            kurtaCard.setVisibility(View.GONE);
        });

        jamdaniCard.setOnClickListener(v ->
                startActivity(new Intent(
                        WardrobeActivity.this,
                        DetailsActivity.class)));

        panjabiCard.setOnClickListener(v ->
                startActivity(new Intent(
                        WardrobeActivity.this,
                        DetailsActivity.class)));

        kurtaCard.setOnClickListener(v ->
                startActivity(new Intent(
                        WardrobeActivity.this,
                        DetailsActivity.class)));

        jewelryCard.setOnClickListener(v ->
                startActivity(new Intent(
                        WardrobeActivity.this,
                        DetailsActivity.class)));
    }
}
