package com.example.agrosync_practice;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;

import androidx.appcompat.app.AppCompatActivity;

public class MenuActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);

        // Find the hamburger ImageButton by its ID
        ImageButton hamburgerButton = findViewById(R.id.hamburgerButton);

        // Find the notification ImageButton by its ID
        ImageButton notificationButton = findViewById(R.id.notification);

        // Find the weather ImageButton by its ID
        ImageButton weatherButton = findViewById(R.id.weatherButton);

        // Find the crop ImageButton by its ID
        ImageButton cropButton = findViewById(R.id.cropButton);


        // Find the marketButton ImageButton by its ID
        ImageButton marketButton = findViewById(R.id.marketButton);

        // Find the info ImageButton by its ID
        ImageButton infoButton = findViewById(R.id.info);

        // Set OnClickListener for hamburgerButton
        hamburgerButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Open the AboutActivity when hamburgerButton is clicked
                Intent intent = new Intent(MenuActivity.this, AboutActivity.class);
                startActivity(intent);
            }
        });

        // Set OnClickListener for notificationButton
        notificationButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Open the NotificationActivity when notificationButton is clicked
                Intent intent = new Intent(MenuActivity.this, NotificationActivity.class);
                startActivity(intent);
            }
        });

        // Set OnClickListener for weatherButton
        weatherButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Open the WeatherActivity when weatherButton is clicked
                Intent intent = new Intent(MenuActivity.this, WeatherActivity.class);
                startActivity(intent);
            }
        });

        // Set OnClickListener for cropButton
        cropButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Open the CropActivity when cropButton is clicked
                Intent intent = new Intent(MenuActivity.this, CropActivity.class);
                startActivity(intent);
            }
        });


        // Set OnClickListener for marketButton
        marketButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Open the MarketActivity when marketButton is clicked
                Intent intent = new Intent(MenuActivity.this, MarketActivity.class);
                startActivity(intent);
            }
        });

        // Set OnClickListener for cropButton
        infoButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Open the CropDetailsActivity when cropButton is clicked
                Intent intent = new Intent(MenuActivity.this, CropDetailsActivity.class);
                startActivity(intent);
            }
        });

    }
}
