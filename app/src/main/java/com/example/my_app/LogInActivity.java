package com.example.my_app;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.InputType;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.regex.Pattern;

public class LogInActivity extends AppCompatActivity {

    EditText etEmail, etPassword;
    Button btnLogin, btnGoogle, btnFacebook;
    TextView tvGoToSignUp, tvForgotPassword;
    ImageView ivTogglePassword;
    Switch swRememberMe; // Changed from CheckBox to Switch

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_log_in);

        // 1. Initialize Views
        etEmail = findViewById(R.id.etLoginEmail);
        etPassword = findViewById(R.id.etLoginPassword);
        btnLogin = findViewById(R.id.btnLogin);
        tvGoToSignUp = findViewById(R.id.tvGoToSignUp);
        tvForgotPassword = findViewById(R.id.tvForgotPassword);
        ivTogglePassword = findViewById(R.id.ivTogglePassword);
        btnGoogle = findViewById(R.id.btnGoogleLogin);
        btnFacebook = findViewById(R.id.btnFacebookLogin);
        swRememberMe = findViewById(R.id.swRememberMe);

        // 2. Load "Remember Me" State
        android.content.SharedPreferences sharedPreferences = getSharedPreferences("MyAppPrefs", MODE_PRIVATE);
        boolean isRemembered = sharedPreferences.getBoolean("REMEMBER_ME", false);

        if (isRemembered) {
            // If remembered, turn switch ON and fill email
            swRememberMe.setChecked(true);
            String savedEmail = sharedPreferences.getString("EMAIL_KEY", "");
            etEmail.setText(savedEmail);
        } else {
            // Otherwise, keep switch OFF
            swRememberMe.setChecked(false);
        }

        // 3. Toggle Password Functionality
        ivTogglePassword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (etPassword.getInputType() == (InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD)) {
                    // Show Password
                    etPassword.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
                    ivTogglePassword.setColorFilter(Color.parseColor("#6200EE"));
                } else {
                    // Hide Password
                    etPassword.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
                    ivTogglePassword.setColorFilter(Color.parseColor("#FF9800"));
                }
                etPassword.setSelection(etPassword.getText().length());
            }
        });

        // 4. Forgot Password Click
        tvForgotPassword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(LogInActivity.this, "Reset link sent to your email!", Toast.LENGTH_SHORT).show();
            }
        });

        // 5. Login Button Click
        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                performLogin(sharedPreferences);
            }
        });

        // 6. Social Buttons Clicks
        btnGoogle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(LogInActivity.this, "Google Login Clicked", Toast.LENGTH_SHORT).show();
            }
        });

        btnFacebook.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(LogInActivity.this, "Facebook Login Clicked", Toast.LENGTH_SHORT).show();
            }
        });

        // 7. Go to Sign Up Page
        tvGoToSignUp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(LogInActivity.this, SignUpActivity.class);
                startActivity(intent);
                finish();
            }
        });
    }

    private void performLogin(android.content.SharedPreferences sharedPreferences) {
        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        // Validate Email Syntax (@gmail.com)
        if (TextUtils.isEmpty(email)) {
            Toast.makeText(this, "Please enter email", Toast.LENGTH_SHORT).show();
            return;
        }
        String emailRegex = "^[\\w.-]+@gmail\\.com$";
        if (!Pattern.matches(emailRegex, email)) {
            Toast.makeText(this, "Email must end in @gmail.com", Toast.LENGTH_SHORT).show();
            return;
        }

        // Validate Password Length
        if (TextUtils.isEmpty(password)) {
            Toast.makeText(this, "Please enter password", Toast.LENGTH_SHORT).show();
            return;
        }
        if (password.length() < 8) {
            Toast.makeText(this, "Password must be at least 8 characters", Toast.LENGTH_SHORT).show();
            return;
        }

        // Retrieve Saved Data to Verify Login
        String savedEmail = sharedPreferences.getString("EMAIL_KEY", null);
        String savedPass = sharedPreferences.getString("PASSWORD_KEY", null);
        String savedName = sharedPreferences.getString("NAME_KEY", "User");
        String savedGender = sharedPreferences.getString("GENDER_KEY", "Mr/Mrs");

        // Check Credentials
        if (savedEmail != null && email.equals(savedEmail) && password.equals(savedPass)) {

            // SAVE "REMEMBER ME" STATE based on Switch
            android.content.SharedPreferences.Editor editor = sharedPreferences.edit();
            if (swRememberMe.isChecked()) {
                editor.putBoolean("REMEMBER_ME", true);
                editor.putString("EMAIL_KEY", email); // Save email
            } else {
                editor.putBoolean("REMEMBER_ME", false);
                editor.remove("EMAIL_KEY"); // Clear email for security
            }
            editor.apply();

            // Success: Navigate to Landing Page
            Intent intent = new Intent(LogInActivity.this, MainActivity.class);
            intent.putExtra("USER_NAME", savedName);
            intent.putExtra("USER_GENDER", savedGender);
            startActivity(intent);
            finish();
        } else {
            // Failure
            Toast.makeText(this, "Incorrect Email or Password", Toast.LENGTH_SHORT).show();
        }
    }
}