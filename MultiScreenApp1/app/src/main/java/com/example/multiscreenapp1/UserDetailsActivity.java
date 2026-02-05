package com.example.multiscreenapp1;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class UserDetailsActivity extends AppCompatActivity {

    private TextView textViewTitle;
    private TextView textViewFullName;
    private TextView textViewEmail;
    private TextView textViewPhone;
    private TextView textViewGender;
    private TextView textViewUserType;
    private TextView textViewNewsletter;
    private TextView textViewRememberMe;
    private Button buttonBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_details);

        // Initialize views
        textViewTitle = findViewById(R.id.textViewTitle);
        textViewFullName = findViewById(R.id.textViewFullName);
        textViewEmail = findViewById(R.id.textViewEmail);
        textViewPhone = findViewById(R.id.textViewPhone);
        textViewGender = findViewById(R.id.textViewGender);
        textViewUserType = findViewById(R.id.textViewUserType);
        textViewNewsletter = findViewById(R.id.textViewNewsletter);
        textViewRememberMe = findViewById(R.id.textViewRememberMe);
        buttonBack = findViewById(R.id.buttonBack);

        // Get data from intent
        Intent intent = getIntent();
        String source = intent.getStringExtra("SOURCE");

        if (source != null && source.equals("SIGNUP")) {
            // Data from Sign-Up screen
            displaySignUpData(intent);
        } else {
            // Data from Login screen
            displayLoginData(intent);
        }

        // Back button click listener
        buttonBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }

    private void displaySignUpData(Intent intent) {
        textViewTitle.setText("User Details (From Sign-Up)");

        String fullName = intent.getStringExtra("FULL_NAME");
        String email = intent.getStringExtra("EMAIL");
        String phone = intent.getStringExtra("PHONE");
        String gender = intent.getStringExtra("GENDER");
        boolean newsletter = intent.getBooleanExtra("NEWSLETTER", false);

        textViewFullName.setText("Full Name: " + (fullName != null ? fullName : "N/A"));
        textViewEmail.setText("Email: " + (email != null ? email : "N/A"));
        textViewPhone.setText("Phone: " + (phone != null ? phone : "N/A"));
        textViewGender.setText("Gender: " + (gender != null ? gender : "N/A"));
        textViewNewsletter.setText("Newsletter Subscription: " + (newsletter ? "Yes" : "No"));

        // Hide fields not relevant for sign-up
        textViewUserType.setVisibility(View.GONE);
        textViewRememberMe.setVisibility(View.GONE);
    }

    private void displayLoginData(Intent intent) {
        textViewTitle.setText("User Details (From Login)");

        String username = intent.getStringExtra("USERNAME");
        String userType = intent.getStringExtra("USER_TYPE");
        boolean rememberMe = intent.getBooleanExtra("REMEMBER_ME", false);

        textViewFullName.setText("Username: " + (username != null ? username : "N/A"));
        textViewUserType.setText("User Type: " + (userType != null ? userType : "N/A"));
        textViewRememberMe.setText("Remember Me: " + (rememberMe ? "Yes" : "No"));

        // Hide fields not relevant for login
        textViewEmail.setVisibility(View.GONE);
        textViewPhone.setVisibility(View.GONE);
        textViewGender.setVisibility(View.GONE);
        textViewNewsletter.setVisibility(View.GONE);
    }
}