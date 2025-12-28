package com.example.agrosync_practice;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Calendar;

public class CropActivity extends AppCompatActivity implements View.OnClickListener {
    EditText e1, e2, e3, e4;
    Button b1, b2, b3;
    TextView displayText;

    private DatePickerDialog.OnDateSetListener dateListener1, dateListener2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_crop);
        e1 = findViewById(R.id.cropNameET);
        e2 = findViewById(R.id.landET);
        e3 = findViewById(R.id.date1ET);
        e4 = findViewById(R.id.date2ET);
        b1 = findViewById(R.id.button1);
        b2 = findViewById(R.id.button2);
        b3 = findViewById(R.id.button3);
        displayText = findViewById(R.id.displayText);

        b1.setOnClickListener(this);
        b2.setOnClickListener(this);
        b3.setOnClickListener(this);

        setupDateListeners();
    }

    private void setupDateListeners() {
        dateListener1 = new DatePickerDialog.OnDateSetListener() {
            @Override
            public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
                String date = dayOfMonth + "-" + (month + 1) + "-" + year;
                e3.setText(date);
            }
        };

        dateListener2 = new DatePickerDialog.OnDateSetListener() {
            @Override
            public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
                String date = dayOfMonth + "-" + (month + 1) + "-" + year;
                e4.setText(date);
            }
        };
    }

    @Override
    public void onClick(View v) {
        final Calendar c = Calendar.getInstance();
        int year = c.get(Calendar.YEAR);
        int month = c.get(Calendar.MONTH);
        int day = c.get(Calendar.DAY_OF_MONTH);

        if (v.getId() == R.id.button1) {
            new DatePickerDialog(CropActivity.this, dateListener1, year, month, day).show();
        } else if (v.getId() == R.id.button2) {
            new DatePickerDialog(CropActivity.this, dateListener2, year, month, day).show();
        } else if (v.getId() == R.id.button3) {
            displayAllData();
        }
    }
    private void displayAllData() {
        String data = "Crop Name: " + e1.getText().toString() +
                "\nLand Amount: " + e2.getText().toString() +
                "\nSowing Date: " + e3.getText().toString() +
                "\nHarvesting Date: " + e4.getText().toString();
        displayText.setText(data);
    }
}
