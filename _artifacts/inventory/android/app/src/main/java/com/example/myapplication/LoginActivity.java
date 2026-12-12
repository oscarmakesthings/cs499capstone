package com.example.myapplication;

/* Imports ... */
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    private EditText usernameEditText;
    private EditText passwordEditText;
    private Button loginButton;
    private Button createAccountButton;
    private DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Connect screen items
        usernameEditText = findViewById(R.id.usernameEditText);
        passwordEditText = findViewById(R.id.passwordTextEdit);
        loginButton = findViewById(R.id.loginButton);
        createAccountButton = findViewById(R.id.createAccountButton);

        // Connect to database
        databaseHelper = new DatabaseHelper(this);

        // Login button
        loginButton.setOnClickListener(view -> loginUser());

        // Create account button
        createAccountButton.setOnClickListener(view -> createAccount());
    }

    // Login user
    private void loginUser() {

        String username = usernameEditText.getText().toString().trim();
        String password = passwordEditText.getText().toString().trim();

        // Make sure fields are filled in
        if (username.isEmpty() || password.isEmpty()) {
            Toast.makeText(
                    this,
                    "Please enter a username and password",
                    Toast.LENGTH_SHORT
            ).show();
            return;
        }

        boolean validUser = databaseHelper.checkUser(username, password);

        if (validUser) {

            Toast.makeText(
                    this,
                    "Login successful",
                    Toast.LENGTH_SHORT
            ).show();

            Intent intent = new Intent(
                    LoginActivity.this,
                    InventoryActivity.class
            );

            startActivity(intent);

        } else {

            Toast.makeText(
                    this,
                    "Invalid username or password",
                    Toast.LENGTH_SHORT
            ).show();
        }
    }

    // Create account
    private void createAccount() {

        String username = usernameEditText.getText().toString().trim();
        String password = passwordEditText.getText().toString().trim();

        // Make sure fields are filled in
        if (username.isEmpty() || password.isEmpty()) {
            Toast.makeText(
                    this,
                    "Please enter a username and password",
                    Toast.LENGTH_SHORT
            ).show();
            return;
        }

        boolean accountCreated = databaseHelper.addUser(
                username,
                password
        );

        if (accountCreated) {

            Toast.makeText(
                    this,
                    "Account created",
                    Toast.LENGTH_SHORT
            ).show();

        } else {

            Toast.makeText(
                    this,
                    "Username already exists",
                    Toast.LENGTH_SHORT
            ).show();
        }
    }
}