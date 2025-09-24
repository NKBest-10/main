package com.example.myapplication;

import android.content.Intent; // Corrected: Added import for Intent
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import Setting.Setting;

public class MainActivity2 extends AppCompatActivity {
    Button button_overSpeed, button_statistics, button_userGuide, button_settings;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        button_overSpeed = findViewById(R.id.button_overSpeed);
        button_overSpeed.setOnClickListener(v -> {
            Intent overSpeeds = new Intent(MainActivity2.this, overSpeed.class);
            startActivity(overSpeeds);
        });
        button_statistics = findViewById(R.id.button_statistics);
        button_statistics.setOnClickListener(v -> {
            Intent statistic = new Intent(MainActivity2.this, Statistics.class);
            startActivity(statistic);
        });
        button_userGuide = findViewById(R.id.button_userGuide);
        button_userGuide.setOnClickListener(v -> {
            Intent userGuides = new Intent(MainActivity2.this, User_Guide.class);
            startActivity(userGuides);
        });

        // Corrected: The button_settings is defined but has no listener.
        button_settings = findViewById(R.id.button_settings);
        button_settings.setOnClickListener(v -> {
            Intent settings = new Intent(MainActivity2.this, Setting.class);
            startActivity(settings);
        });
    }
}