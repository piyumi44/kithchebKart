package com.CSProject.kitchenkart.Activity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.CSProject.kitchenkart.R;

public class MainActivity extends AppCompatActivity {

    // UI Components
    private TextView welcomeTextView;
    private TextView appDescriptionTextView;
    private Button browseFoodButton;
    private Button loginButton;
    private Button registerButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize the activity
        initializeViews();
        setupClickListeners();

        // Display welcome message
        displayWelcomeMessage();
    }

    /**
     * Initialize all UI components
     */
    private void initializeViews() {
        welcomeTextView = findViewById(R.id.tv_welcome);
        appDescriptionTextView = findViewById(R.id.tv_app_description);
        browseFoodButton = findViewById(R.id.btn_browse_food);
        loginButton = findViewById(R.id.btn_login);
        registerButton = findViewById(R.id.btn_register);
    }

    private void setupClickListeners() {
        browseFoodButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBrowseFoodClicked();
            }
        });

        loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onLoginClicked();
            }
        });

        registerButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onRegisterClicked();
            }
        });
    }

    private void displayWelcomeMessage() {
        welcomeTextView.setText(getString(R.string.welcome_message));
        appDescriptionTextView.setText(getString(R.string.app_description));
    }

    private void onBrowseFoodClicked() {
        // TODO: Navigate to food browsing activity
        showToast(getString(R.string.browse_food_message));
    }

    private void onLoginClicked() {
        // TODO: Navigate to login activity
        showToast(getString(R.string.login_message));
    }

    private void onRegisterClicked() {
        // TODO: Navigate to registration activity
        showToast(getString(R.string.register_message));
    }

    private void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onStart() {
        super.onStart();
        // Activity is becoming visible to the user
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Activity will start interacting with the user
    }

    @Override
    protected void onPause() {
        super.onPause();
        // Another activity is taking focus
    }

    @Override
    protected void onStop() {
        super.onStop();
        // Activity is no longer visible
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        // Activity is being destroyed
    }
}