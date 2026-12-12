package com.example.myapplication;

import android.Manifest;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.os.Bundle;
import android.telephony.SmsManager;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

public class InventoryActivity extends AppCompatActivity {

    private EditText itemNameEditText;
    private EditText quantityEditText;
    private Button addItemButton;
    private Button settingsButton;
    private TableLayout tableLayout;

    private DatabaseHelper databaseHelper;
    private SharedPreferences preferences;

    private int selectedItemId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_inventory);

        // Connect screen items
        itemNameEditText = findViewById(R.id.itemNameEditText);
        quantityEditText = findViewById(R.id.quantityEditText);
        addItemButton = findViewById(R.id.addItemButton);
        settingsButton = findViewById(R.id.settingsButton);
        tableLayout = findViewById(R.id.tableLayout);

        databaseHelper = new DatabaseHelper(this);

        preferences = getSharedPreferences(
                "NotificationSettings",
                MODE_PRIVATE
        );

        // Add or update an item
        addItemButton.setOnClickListener(view -> addItem());

        // Open SMS settings
        settingsButton.setOnClickListener(view -> {
            Intent intent = new Intent(
                    InventoryActivity.this,
                    SmsSettingsActivity.class
            );
            startActivity(intent);
        });

        displayInventory();
    }

    // Add or update an item
    private void addItem() {

        String itemName = itemNameEditText.getText().toString().trim();
        String quantityText = quantityEditText.getText().toString().trim();

        if (itemName.isEmpty() || quantityText.isEmpty()) {
            Toast.makeText(
                    this,
                    "Please enter an item and quantity",
                    Toast.LENGTH_SHORT
            ).show();
            return;
        }

        int quantity;

        try {
            quantity = Integer.parseInt(quantityText);
        } catch (NumberFormatException e) {
            Toast.makeText(
                    this,
                    "Quantity must be a number",
                    Toast.LENGTH_SHORT
            ).show();
            return;
        }

        // Update item
        if (selectedItemId != -1) {

            boolean updated = databaseHelper.updateInventoryItem(
                    selectedItemId,
                    itemName,
                    quantity
            );

            if (updated) {
                Toast.makeText(
                        this,
                        "Item updated",
                        Toast.LENGTH_SHORT
                ).show();

                checkLowInventory(itemName, quantity);
            }

            selectedItemId = -1;
            addItemButton.setText("Add Item");

        } else {

            // Add new item
            boolean added = databaseHelper.addInventoryItem(
                    itemName,
                    quantity
            );

            if (added) {
                Toast.makeText(
                        this,
                        "Item added",
                        Toast.LENGTH_SHORT
                ).show();

                checkLowInventory(itemName, quantity);
            }
        }

        itemNameEditText.setText("");
        quantityEditText.setText("");

        displayInventory();
    }

    // Show inventory items
    private void displayInventory() {

        Cursor cursor = databaseHelper.getAllInventoryItems();

        // Remove old rows
        while (tableLayout.getChildCount() > 1) {
            tableLayout.removeViewAt(1);
        }

        while (cursor.moveToNext()) {

            int id = cursor.getInt(
                    cursor.getColumnIndexOrThrow("id")
            );

            String itemName = cursor.getString(
                    cursor.getColumnIndexOrThrow("item_name")
            );

            int quantity = cursor.getInt(
                    cursor.getColumnIndexOrThrow("quantity")
            );

            TableRow row = new TableRow(this);

            TextView itemText = new TextView(this);
            itemText.setText(itemName);
            itemText.setPadding(10, 10, 10, 10);

            TextView quantityText = new TextView(this);
            quantityText.setText(String.valueOf(quantity));
            quantityText.setPadding(10, 10, 10, 10);

            Button deleteButton = new Button(this);
            deleteButton.setText("Delete");

            // Click item or quantity to edit
            View.OnClickListener editListener = view -> {
                selectedItemId = id;

                itemNameEditText.setText(itemName);
                quantityEditText.setText(String.valueOf(quantity));

                addItemButton.setText("Update Item");
            };

            itemText.setOnClickListener(editListener);
            quantityText.setOnClickListener(editListener);

            // Delete item
            deleteButton.setOnClickListener(view -> {
                databaseHelper.deleteInventoryItem(id);
                displayInventory();
            });

            row.addView(itemText);
            row.addView(quantityText);
            row.addView(deleteButton);

            tableLayout.addView(row);
        }

        cursor.close();
    }

    // Check for low inventory
    private void checkLowInventory(String itemName, int quantity) {

        boolean notificationsOn = preferences.getBoolean(
                "notifications_enabled",
                false
        );

        int lowAmount = preferences.getInt(
                "threshold",
                5
        );

        if (notificationsOn && quantity <= lowAmount) {

            if (ContextCompat.checkSelfPermission(
                    this,
                    Manifest.permission.SEND_SMS)
                    == PackageManager.PERMISSION_GRANTED) {

                sendLowInventorySms(itemName, quantity);
            }
        }
    }

    // Send low inventory text
    private void sendLowInventorySms(String itemName, int quantity) {

        String phoneNumber = preferences.getString(
                "phone_number",
                ""
        );

        if (phoneNumber.isEmpty()) {
            Toast.makeText(
                    this,
                    "No phone number saved",
                    Toast.LENGTH_SHORT
            ).show();
            return;
        }

        String message =
                "Low inventory: " + itemName +
                        " has " + quantity + " left.";

        try {

            SmsManager smsManager = SmsManager.getDefault();

            smsManager.sendTextMessage(
                    phoneNumber,
                    null,
                    message,
                    null,
                    null
            );

            Toast.makeText(
                    this,
                    "SMS sent",
                    Toast.LENGTH_SHORT
            ).show();

        } catch (Exception e) {

            Toast.makeText(
                    this,
                    "SMS could not be sent",
                    Toast.LENGTH_SHORT
            ).show();
        }
    }
}