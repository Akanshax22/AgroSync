package com.example.agrosync_practice;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;

public class MainActivity extends AppCompatActivity {
    private static final int DELAY_TIME_MILLIS = 2000; // 2 second

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Using a Handler to delay the opening of the next activity
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                // Start the next activity after the delay
                startActivity(new Intent(MainActivity.this, NextActivity.class));
                finish(); // Close the current activity to prevent going back to it
            }
        }, DELAY_TIME_MILLIS);
    }
}