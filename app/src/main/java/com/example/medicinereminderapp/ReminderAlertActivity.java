package com.example.medicinereminderapp;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ReminderAlertActivity extends AppCompatActivity {

    Button btnRingBell, btnStop;
    TextView tvMedName;
    MediaPlayer mediaPlayer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reminder_alert);  // XML filename

        btnRingBell = findViewById(R.id.btnRingBell);
        btnStop = findViewById(R.id.btnStop);
        tvMedName = findViewById(R.id.tvMedName);

        // Optionally get medicine name from intent
        String medName = getIntent().getStringExtra("medicineName");
        if (medName != null && !medName.isEmpty()) {
            tvMedName.setText("Time to take your medicine: " + medName);
        }

        btnRingBell.setOnClickListener(v -> {
            if (mediaPlayer == null) {
                mediaPlayer = MediaPlayer.create(ReminderAlertActivity.this, R.raw.god);
                mediaPlayer.setLooping(true);  // Optional: loop the sound
            }
            mediaPlayer.start();
        });

        btnStop.setOnClickListener(v -> {
            if (mediaPlayer != null && mediaPlayer.isPlaying()) {
                mediaPlayer.stop();
                mediaPlayer.release();
                mediaPlayer = null;
            }
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }
}
