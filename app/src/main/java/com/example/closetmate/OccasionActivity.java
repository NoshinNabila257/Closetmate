package com.example.closetmate;

import android.widget.LinearLayout;
import android.widget.Toast;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class OccasionActivity extends AppCompatActivity {

    LinearLayout casualBox, weddingBox, eidBox,
            formalBox, holudBox, receptionBox, socialBox;

    String selectedOccasion = "";
    Button surpriseBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_occasion);

        String selectedWeather = getIntent().getStringExtra("weather");

        casualBox = findViewById(R.id.casualBox);
        weddingBox = findViewById(R.id.weddingBox);
        eidBox = findViewById(R.id.eidBox);
        formalBox = findViewById(R.id.formalBox);
        holudBox = findViewById(R.id.holudBox);
        receptionBox = findViewById(R.id.receptionBox);
        socialBox = findViewById(R.id.socialBox);

        casualBox.setOnClickListener(v -> {

            selectedOccasion = "Casual";

            Toast.makeText(this,
                    "Casual Outfit Suggested",
                    Toast.LENGTH_SHORT).show();

            Intent intent = new Intent(OccasionActivity.this, SuggestionActivity.class);
            intent.putExtra("weather", selectedWeather);
            intent.putExtra("occasion", "Casual");
            startActivity(intent);
        });

        weddingBox.setOnClickListener(v -> {

            selectedOccasion = "Wedding";

            Toast.makeText(this,
                    "Wedding Outfit Suggested",
                    Toast.LENGTH_SHORT).show();

            Intent intent = new Intent(OccasionActivity.this, SuggestionActivity.class);
            intent.putExtra("weather", selectedWeather);
            intent.putExtra("occasion", "Wedding");
            startActivity(intent);
        });

        eidBox.setOnClickListener(v -> {

            selectedOccasion = "Eid";

            Toast.makeText(this,
                    "Eid Outfit Suggested",
                    Toast.LENGTH_SHORT).show();

            Intent intent = new Intent(OccasionActivity.this, SuggestionActivity.class);
            intent.putExtra("weather", selectedWeather);
            intent.putExtra("occasion", "Eid");
            startActivity(intent);
        });

        formalBox.setOnClickListener(v -> {

            selectedOccasion = "Formal";

            Toast.makeText(this,
                    "Formal Outfit Suggested",
                    Toast.LENGTH_SHORT).show();

            Intent intent = new Intent(OccasionActivity.this, SuggestionActivity.class);
            intent.putExtra("weather", selectedWeather);
            intent.putExtra("occasion", "Formal");
            startActivity(intent);
        });

        holudBox.setOnClickListener(v -> {

            selectedOccasion = "Holud";

            Toast.makeText(this,
                    "Holud Outfit Suggested",
                    Toast.LENGTH_SHORT).show();

            Intent intent = new Intent(OccasionActivity.this, SuggestionActivity.class);
            intent.putExtra("weather", selectedWeather);
            intent.putExtra("occasion", "Holud");
            startActivity(intent);
        });

        receptionBox.setOnClickListener(v -> {

            selectedOccasion = "Reception";

            Toast.makeText(this,
                    "Reception Outfit Suggested",
                    Toast.LENGTH_SHORT).show();

            Intent intent = new Intent(OccasionActivity.this, SuggestionActivity.class);
            intent.putExtra("weather", selectedWeather);
            intent.putExtra("occasion", "Reception");
            startActivity(intent);
        });

        socialBox.setOnClickListener(v -> {

            selectedOccasion = "Social";

            Toast.makeText(this,
                    "Social Outfit Suggested",
                    Toast.LENGTH_SHORT).show();

            Intent intent = new Intent(OccasionActivity.this, SuggestionActivity.class);
            intent.putExtra("weather", selectedWeather);
            intent.putExtra("occasion", "Social");
            startActivity(intent);
        });

        surpriseBtn = findViewById(R.id.surpriseBtn);

        surpriseBtn.setOnClickListener(v ->
                startActivity(new Intent(
                        OccasionActivity.this,
                        SuggestionActivity.class)));
    }
}