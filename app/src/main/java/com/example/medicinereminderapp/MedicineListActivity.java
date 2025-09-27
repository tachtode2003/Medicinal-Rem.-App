package com.example.medicinereminderapp;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Set;

public class MedicineListActivity extends AppCompatActivity {

    ListView lvMedicines;
    ArrayList<String> medicineReminders;
    ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_medicine_list); // Make sure this matches your XML

        lvMedicines = findViewById(R.id.lvMedicines);

        // Load saved reminders from SharedPreferences
        SharedPreferences prefs = getSharedPreferences("MyPrefs", MODE_PRIVATE);
        Set<String> reminderSet = prefs.getStringSet("reminderList", null);

        medicineReminders = new ArrayList<>();
        if (reminderSet != null && !reminderSet.isEmpty()) {
            medicineReminders.addAll(reminderSet);
        } else {
            medicineReminders.add("No reminders set");
        }

        adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                medicineReminders
        );

        lvMedicines.setAdapter(adapter);
    }
}
