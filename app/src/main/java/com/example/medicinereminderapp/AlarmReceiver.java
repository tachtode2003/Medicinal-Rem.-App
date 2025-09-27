package com.example.medicinereminderapp;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.media.MediaPlayer;
import android.widget.Toast;

public class AlarmReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        String medName = intent.getStringExtra("medicineName");
        Toast.makeText(context, "Time to take: " + medName, Toast.LENGTH_LONG).show();

        // Start ringing sound
        MediaPlayer mediaPlayer = MediaPlayer.create(context, R.raw.god); // Place alarm_sound.mp3 in res/raw
        mediaPlayer.start();

        // Optionally, open a full-screen alert Activity
        Intent alertIntent = new Intent(context, ReminderAlertActivity.class);
        alertIntent.putExtra("medicineName", medName);
        alertIntent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        context.startActivity(alertIntent);
    }
}
