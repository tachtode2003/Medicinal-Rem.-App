package com.example.medicinereminderapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.HashSet;
import java.util.Set;

public class VitalsActivity extends AppCompatActivity {

    private EditText etPatientName, etBP, etHeartRate, etTemp;
    private Button btnSaveVitals, btnViewVitals, btnShare;
    private SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vitals);

        // Initialize EditText and Button Views
        etPatientName = findViewById(R.id.etPatientName);
        etBP = findViewById(R.id.etBP);
        etHeartRate = findViewById(R.id.etHeartRate);
        etTemp = findViewById(R.id.etTemp);
        btnSaveVitals = findViewById(R.id.btnSaveVitals);
        btnViewVitals = findViewById(R.id.btnViewVitals);
        btnShare = findViewById(R.id.shareButton); // Adding share button functionality

        // Initialize SharedPreferences
        prefs = getSharedPreferences("VitalsData", MODE_PRIVATE);

        // Save vitals functionality
        btnSaveVitals.setOnClickListener(v -> {
            String name = etPatientName.getText().toString().trim();
            String bp = etBP.getText().toString().trim();
            String hr = etHeartRate.getText().toString().trim();
            String temp = etTemp.getText().toString().trim();

            // Check if any fields are empty
            if (name.isEmpty() || bp.isEmpty() || hr.isEmpty() || temp.isEmpty()) {
                Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            // Retrieve current vitals data, if any, and add the new vitals
            Set<String> vitalsSet = prefs.getStringSet("vitalsList", new HashSet<>());
            Set<String> newSet = new HashSet<>(vitalsSet);
            newSet.add(name + ";" + bp + ";" + hr + ";" + temp);

            // Save updated vitals list to SharedPreferences
            prefs.edit().putStringSet("vitalsList", newSet).apply();
            Toast.makeText(this, "Vitals saved", Toast.LENGTH_SHORT).show();

            // Clear input fields after saving
            etPatientName.setText("");
            etBP.setText("");
            etHeartRate.setText("");
            etTemp.setText("");
        });

        // View saved vitals functionality
        btnViewVitals.setOnClickListener(v -> {
            // Launch VitalsListActivity to show saved vitals
            startActivity(new Intent(this, VitalsListActivity.class));
        });

        // Share content functionality
        btnShare.setOnClickListener(v -> {
            openAppAndShareContent();
        });
    }

    // Method to handle sharing content
    private void openAppAndShareContent() {
        String shareText = "Check this out! Shared from my app!";

        // Create an intent to share text
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, shareText);

        // Try to launch the share dialog
        try {
            startActivity(Intent.createChooser(shareIntent, "Share via"));
        } catch (Exception e) {
            Toast.makeText(this, "No sharing apps available", Toast.LENGTH_SHORT).show();
        }
    }
}
