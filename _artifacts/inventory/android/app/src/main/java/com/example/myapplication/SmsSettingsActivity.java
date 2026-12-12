package com.example.myapplication;

import android.Manifest;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Switch;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

public class SmsSettingsActivity extends AppCompatActivity {

    private static final int SMS_PERMISSION_CODE = 100;

    private EditText thresholdEditText;
    private EditText phoneEditText;
    private Switch notificationSwitch;
    private Button backButton;

    private SharedPreferences preferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sms_settings);

        // Connect screen items
        thresholdEditText = findViewById(R.id.thresholdEditText);
        phoneEditText = findViewById(R.id.phoneEditText);
        notificationSwitch = findViewById(R.id.notificationSwitch);
        backButton = findViewById(R.id.backButton);

        preferences = getSharedPreferences(
                "NotificationSettings",
                MODE_PRIVATE
        );

        // Load saved settings
        int savedThreshold = preferences.getInt("threshold", 5);
        String savedPhone = preferences.getString("phone_number", "");
        boolean notificationsOn =
                preferences.getBoolean("notifications_enabled", false);

        thresholdEditText.setText(String.valueOf(savedThreshold));
        phoneEditText.setText(savedPhone);
        notificationSwitch.setChecked(notificationsOn);

        // Turn notifications on or off
        notificationSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> {

            if (isChecked) {
                saveSettings();
            } else {
                preferences.edit()
                        .putBoolean("notifications_enabled", false)
                        .apply();
            }
        });

        // Go back to inventory
        backButton.setOnClickListener(view -> finish());
    }

    // Save notification settings
    private void saveSettings() {

        String thresholdText =
                thresholdEditText.getText().toString().trim();

        String phoneNumber =
                phoneEditText.getText().toString().trim();

        if (thresholdText.isEmpty()) {
            Toast.makeText(
                    this,
                    "Please enter a low stock quantity",
                    Toast.LENGTH_SHORT
            ).show();

            notificationSwitch.setChecked(false);
            return;
        }

        if (phoneNumber.isEmpty()) {
            Toast.makeText(
                    this,
                    "Please enter a phone number",
                    Toast.LENGTH_SHORT
            ).show();

            notificationSwitch.setChecked(false);
            return;
        }

        int threshold;

        try {
            threshold = Integer.parseInt(thresholdText);
        } catch (NumberFormatException e) {
            Toast.makeText(
                    this,
                    "Quantity must be a number",
                    Toast.LENGTH_SHORT
            ).show();

            notificationSwitch.setChecked(false);
            return;
        }

        preferences.edit()
                .putInt("threshold", threshold)
                .putString("phone_number", phoneNumber)
                .apply();

        checkSmsPermission();
    }

    // Check SMS permission
    private void checkSmsPermission() {

        int permission = ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.SEND_SMS
        );

        if (permission == PackageManager.PERMISSION_GRANTED) {

            preferences.edit()
                    .putBoolean("notifications_enabled", true)
                    .apply();

            Toast.makeText(
                    this,
                    "SMS notifications enabled",
                    Toast.LENGTH_SHORT
            ).show();

        } else {

            ActivityCompat.requestPermissions(
                    this,
                    new String[]{Manifest.permission.SEND_SMS},
                    SMS_PERMISSION_CODE
            );
        }
    }

    // Handle permission result
    @Override
    public void onRequestPermissionsResult(
            int requestCode,
            String[] permissions,
            int[] grantResults) {

        super.onRequestPermissionsResult(
                requestCode,
                permissions,
                grantResults
        );

        if (requestCode == SMS_PERMISSION_CODE) {

            if (grantResults.length > 0 &&
                    grantResults[0] == PackageManager.PERMISSION_GRANTED) {

                preferences.edit()
                        .putBoolean("notifications_enabled", true)
                        .apply();

                Toast.makeText(
                        this,
                        "SMS permission granted",
                        Toast.LENGTH_SHORT
                ).show();

            } else {

                preferences.edit()
                        .putBoolean("notifications_enabled", false)
                        .apply();

                notificationSwitch.setChecked(false);

                Toast.makeText(
                        this,
                        "SMS permission denied",
                        Toast.LENGTH_SHORT
                ).show();
            }
        }
    }
}