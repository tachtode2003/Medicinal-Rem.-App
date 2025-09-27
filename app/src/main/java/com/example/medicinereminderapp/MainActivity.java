package com.example.medicinereminderapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button btnAddMedicine, btnVitals, btnDeleteReminders;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize buttons
        btnAddMedicine = findViewById(R.id.btnAddMedicine);
        btnVitals = findViewById(R.id.btnVitals);
        btnDeleteReminders = findViewById(R.id.btnDeleteReminders);

        // Navigate to AddMedicineActivity

        btnAddMedicine.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MainActivity.this, AddMedicineActivity.class);
                startActivity(intent);
            }
        });

        // Navigate to VitalsActivity
        btnVitals.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MainActivity.this, VitalsActivity.class);
                startActivity(intent);
            }
        });

        // Handle deleting all reminders (sample Toast, you can implement actual logic)
        btnDeleteReminders.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // TODO: Implement real deletion logic from database/alarm manager
                Toast.makeText(MainActivity.this, "All medicine reminders deleted!", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
