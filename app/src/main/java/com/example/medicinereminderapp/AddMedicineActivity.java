package com.example.medicinereminderapp;

import android.app.Activity;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.app.TimePickerDialog;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.TimePicker;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.io.IOException;
import java.util.Calendar;
import java.util.HashSet;
import java.util.Set;

public class AddMedicineActivity extends AppCompatActivity {

    EditText etMedName, etMedTime;
    Button btnSetReminder, btnViewList, btnPickSong;
    TextView tvSelectedSong;

    int selectedHour, selectedMinute;
    private static final int PICK_AUDIO_REQUEST = 1;
    Uri selectedSongUri = null;
    MediaPlayer mediaPlayer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_medicine);

        etMedName = findViewById(R.id.etMedName);
        etMedTime = findViewById(R.id.etMedTime);
        btnSetReminder = findViewById(R.id.btnSetReminder);
        btnViewList = findViewById(R.id.btnViewList);
        btnPickSong = findViewById(R.id.btnPickSong);
        tvSelectedSong = findViewById(R.id.tvSelectedSong);

        // Time Picker
        etMedTime.setOnClickListener(v -> {
            Calendar currentTime = Calendar.getInstance();
            int hour = currentTime.get(Calendar.HOUR_OF_DAY);
            int minute = currentTime.get(Calendar.MINUTE);

            TimePickerDialog timePicker = new TimePickerDialog(AddMedicineActivity.this,
                    (TimePicker view, int hourOfDay, int minute1) -> {
                        selectedHour = hourOfDay;
                        selectedMinute = minute1;
                        etMedTime.setText(String.format("%02d:%02d", hourOfDay, minute1));
                    }, hour, minute, true);

            timePicker.setTitle("Select Time");
            timePicker.show();
        });

        // Set Reminder + Alarm
        btnSetReminder.setOnClickListener(v -> {
            String medName = etMedName.getText().toString().trim();
            String time = etMedTime.getText().toString().trim();

            if (medName.isEmpty() || time.isEmpty()) {
                Toast.makeText(this, "Please enter all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            // Save to SharedPreferences
            SharedPreferences prefs = getSharedPreferences("MyPrefs", MODE_PRIVATE);
            SharedPreferences.Editor editor = prefs.edit();
            Set<String> reminderSet = prefs.getStringSet("reminderList", new HashSet<>());
            Set<String> updatedSet = new HashSet<>(reminderSet);
            updatedSet.add(medName + " at " + time);
            editor.putStringSet("reminderList", updatedSet);
            editor.apply();

            // Set the alarm
            Calendar calendar = Calendar.getInstance();
            calendar.set(Calendar.HOUR_OF_DAY, selectedHour);
            calendar.set(Calendar.MINUTE, selectedMinute);
            calendar.set(Calendar.SECOND, 0);

            if (calendar.before(Calendar.getInstance())) {
                calendar.add(Calendar.DATE, 1); // For next day if time passed
            }

            Intent intent = new Intent(getApplicationContext(), AlarmReceiver.class);
            intent.putExtra("medicineName", medName);

            PendingIntent pendingIntent = PendingIntent.getBroadcast(
                    getApplicationContext(),
                    (int) System.currentTimeMillis(),
                    intent,
                    PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
            );

            AlarmManager alarmManager = (AlarmManager) getSystemService(Context.ALARM_SERVICE);
            alarmManager.setExact(AlarmManager.RTC_WAKEUP, calendar.getTimeInMillis(), pendingIntent);

            Toast.makeText(this, "Reminder set for " + time, Toast.LENGTH_SHORT).show();
        });

        // View saved reminders
        btnViewList.setOnClickListener(v -> {
            Intent intent = new Intent(AddMedicineActivity.this, MedicineListActivity.class);
            startActivity(intent);
        });

        // Pick Song from Storage
        btnPickSong.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Audio.Media.EXTERNAL_CONTENT_URI);
            startActivityForResult(intent, PICK_AUDIO_REQUEST);
        });
    }

    // Handle Song Pick
    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == PICK_AUDIO_REQUEST && resultCode == Activity.RESULT_OK && data != null) {
            selectedSongUri = data.getData();
            String[] projection = { MediaStore.Audio.Media.TITLE };
            Cursor cursor = getContentResolver().query(selectedSongUri, projection, null, null, null);
            if (cursor != null && cursor.moveToFirst()) {
                int titleIndex = cursor.getColumnIndex(MediaStore.Audio.Media.TITLE);
                String songTitle = cursor.getString(titleIndex);
                tvSelectedSong.setText("Selected Song: " + songTitle);
                cursor.close();
            }

            // Play selected song
            if (mediaPlayer != null) {
                mediaPlayer.release();
            }

            mediaPlayer = MediaPlayer.create(this, selectedSongUri);
            if (mediaPlayer != null) {
                mediaPlayer.start();
                Toast.makeText(this, "Playing selected song...", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Error playing song", Toast.LENGTH_SHORT).show();
            }
        }
    }

    @Override
    protected void onDestroy() {
        if (mediaPlayer != null) {
            mediaPlayer.release();
        }
        super.onDestroy();
    }
}
