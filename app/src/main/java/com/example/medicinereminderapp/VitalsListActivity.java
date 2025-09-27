package com.example.medicinereminderapp;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Set;

public class VitalsListActivity extends AppCompatActivity {

    ListView listVitals;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vitals_list);

        listVitals = findViewById(R.id.listVitals);

        SharedPreferences prefs = getSharedPreferences("VitalsData", MODE_PRIVATE);
        Set<String> vitalsSet = prefs.getStringSet("vitalsList", null);

        ArrayList<String> vitalsList = getStrings(vitalsSet);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                vitalsList
        );
        listVitals.setAdapter(adapter);
    }

    @NonNull
    private static ArrayList<String> getStrings(Set<String> vitalsSet) {
        ArrayList<String> vitalsList = new ArrayList<>();
        if (vitalsSet != null) {
            for (String record : vitalsSet) {
                String[] parts = record.split(";");
                if (parts.length == 4) {
                    vitalsList.add("Patient: " + parts[0]
                            + "\nBP: " + parts[1]
                            + "\nHeart Rate: " + parts[2]
                            + "\nTemp: " + parts[3]);
                }
            }
        } else {
            vitalsList.add("No data available");
        }
        return vitalsList;
    }
}
