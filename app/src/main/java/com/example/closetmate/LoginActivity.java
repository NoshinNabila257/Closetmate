package com.example.closetmate;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    Button loginBtn;
    TextView createAccountText;
    LinearLayout googleLoginBox;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        loginBtn = findViewById(R.id.loginBtn);
        createAccountText = findViewById(R.id.createAccountText);
        googleLoginBox = findViewById(R.id.googleLoginBox);

        // 🔵 NORMAL LOGIN
        loginBtn.setOnClickListener(v -> {
            startActivity(new Intent(LoginActivity.this, DashboardActivity.class));
        });

        // 🟢 CREATE ACCOUNT CLICK
        createAccountText.setOnClickListener(v -> {
            Toast.makeText(this,
                    "Signup feature coming soon",
                    Toast.LENGTH_SHORT).show();
        });

        // 🔴 GOOGLE LOGIN CLICK
        googleLoginBox.setOnClickListener(v -> {
            // fake google login (direct dashboard)
            startActivity(new Intent(LoginActivity.this, DashboardActivity.class));
        });
    }
}