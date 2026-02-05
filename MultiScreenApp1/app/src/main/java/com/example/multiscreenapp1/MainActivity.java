package com.example.multiscreenapp1;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText editTextUsername;
    private EditText editTextPassword;
    private RadioGroup radioGroupUserType;
    private RadioButton radioButtonStudent;
    private RadioButton radioButtonTeacher;
    private CheckBox checkBoxRememberMe;
    private Button buttonLogin;
    private Button buttonSignUp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize views
        editTextUsername = findViewById(R.id.editTextUsername);
        editTextPassword = findViewById(R.id.editTextPassword);
        radioGroupUserType = findViewById(R.id.radioGroupUserType);
        radioButtonStudent = findViewById(R.id.radioButtonStudent);
        radioButtonTeacher = findViewById(R.id.radioButtonTeacher);
        checkBoxRememberMe = findViewById(R.id.checkBoxRememberMe);
        buttonLogin = findViewById(R.id.buttonLogin);
        buttonSignUp = findViewById(R.id.buttonSignUp);

        // Set default radio button selection
        radioButtonStudent.setChecked(true);

        // Login button click listener
        buttonLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (validateLogin()) {
                    // Get selected user type
                    int selectedId = radioGroupUserType.getCheckedRadioButtonId();
                    RadioButton selectedRadioButton = findViewById(selectedId);
                    String userType = selectedRadioButton.getText().toString();
                    String username = editTextUsername.getText().toString().trim();
                    boolean rememberMe = checkBoxRememberMe.isChecked();

                    // Show toast message
                    Toast.makeText(MainActivity.this, "Login successful!", Toast.LENGTH_SHORT).show();

                    // Navigate to User Details Screen
                    Intent intent = new Intent(MainActivity.this, UserDetailsActivity.class);
                    intent.putExtra("USERNAME", username);
                    intent.putExtra("USER_TYPE", userType);
                    intent.putExtra("REMEMBER_ME", rememberMe);
                    startActivity(intent);
                }
            }
        });

        // Sign-Up button click listener
        buttonSignUp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MainActivity.this, "Navigating to Sign-Up...", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(MainActivity.this, SignUpActivity.class);
                startActivity(intent);
            }
        });
    }

    private boolean validateLogin() {
        String username = editTextUsername.getText().toString().trim();
        String password = editTextPassword.getText().toString().trim();

        if (username.isEmpty()) {
            editTextUsername.setError("Username cannot be empty");
            editTextUsername.requestFocus();
            Toast.makeText(this, "Please enter your username", Toast.LENGTH_SHORT).show();
            return false;
        }

        if (password.isEmpty()) {
            editTextPassword.setError("Password cannot be empty");
            editTextPassword.requestFocus();
            Toast.makeText(this, "Please enter your password", Toast.LENGTH_SHORT).show();
            return false;
        }

        if (password.length() < 4) {
            editTextPassword.setError("Password must be at least 4 characters");
            editTextPassword.requestFocus();
            Toast.makeText(this, "Password is too short", Toast.LENGTH_SHORT).show();
            return false;
        }

        return true;
    }
}