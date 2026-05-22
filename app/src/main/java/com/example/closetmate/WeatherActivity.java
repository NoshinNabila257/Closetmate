package com.example.closetmate;

import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;
import android.widget.ImageView;
import android.widget.Toast;
public class WeatherActivity extends AppCompatActivity {

    LinearLayout hotBox, rainBox, winterBox, springBox;
    String selectedWeather = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_weather);

        hotBox = findViewById(R.id.hotBox);
        rainBox = findViewById(R.id.rainBox);
        winterBox = findViewById(R.id.winterBox);
        springBox = findViewById(R.id.springBox);

        hotBox.setOnClickListener(v -> {
            selectedWeather = "Hot";

            Toast.makeText(this,
                    "Hot Selected - Suggesting Light Outfit",
                    Toast.LENGTH_SHORT).show();

            Intent intent = new Intent(WeatherActivity.this, OccasionActivity.class);
            intent.putExtra("weather", selectedWeather);
            startActivity(intent);
        });

        rainBox.setOnClickListener(v -> {
            selectedWeather = "Rain";

            Toast.makeText(this,
                    "Rain Selected - Waterproof Look",
                    Toast.LENGTH_SHORT).show();

            Intent intent = new Intent(WeatherActivity.this, OccasionActivity.class);
            intent.putExtra("weather", selectedWeather);
            startActivity(intent);
        });

        winterBox.setOnClickListener(v -> {
            selectedWeather = "Winter";

            Toast.makeText(this,
                    "Winter Selected - Cozy Outfit",
                    Toast.LENGTH_SHORT).show();

            Intent intent = new Intent(WeatherActivity.this, OccasionActivity.class);
            intent.putExtra("weather", selectedWeather);
            startActivity(intent);
        });

        springBox.setOnClickListener(v -> {
            selectedWeather = "Spring";

            Toast.makeText(this,
                    "Spring Selected - Fresh Look",
                    Toast.LENGTH_SHORT).show();

            Intent intent = new Intent(WeatherActivity.this, OccasionActivity.class);
            intent.putExtra("weather", selectedWeather);
            startActivity(intent);
        });
    }
}