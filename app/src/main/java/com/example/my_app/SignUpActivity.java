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
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.regex.Pattern;

public class SignUpActivity extends AppCompatActivity {

    EditText etName, etEmail, etPhone, etGender, etPassword;
    Button btnSignUp, btnGoogle, btnFacebook;
    TextView tvGoToLogin;
    ImageView ivTogglePassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_up);

        // 1. Initialize Views
        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etPhone = findViewById(R.id.etPhone);
        etGender = findViewById(R.id.etGender);
        etPassword = findViewById(R.id.etPassword);
        btnSignUp = findViewById(R.id.btnSignUp);
        tvGoToLogin = findViewById(R.id.tvGoToLogin);
        ivTogglePassword = findViewById(R.id.ivTogglePassword);
        btnGoogle = findViewById(R.id.btnGoogleLogin);
        btnFacebook = findViewById(R.id.btnFacebookLogin);

        // 2. Toggle Password Functionality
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

        // 3. Sign Up Button Click
        btnSignUp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                validateAndSignUp();
            }
        });

        // 4. Social Buttons
        btnGoogle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(SignUpActivity.this, "Google Sign Up Clicked", Toast.LENGTH_SHORT).show();
            }
        });

        btnFacebook.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(SignUpActivity.this, "Facebook Sign Up Clicked", Toast.LENGTH_SHORT).show();
            }
        });

        // 5. Go to Login Page
        tvGoToLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(SignUpActivity.this, LogInActivity.class);
                startActivity(intent);
                finish();
            }
        });
    }

    private void validateAndSignUp() {
        String name = etName.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();
        String gender = etGender.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        if (TextUtils.isEmpty(name)) {
            Toast.makeText(this, "Please enter name", Toast.LENGTH_SHORT).show();
            return;
        }

        // Validate Email (@gmail.com)
        if (TextUtils.isEmpty(email)) {
            Toast.makeText(this, "Please enter email", Toast.LENGTH_SHORT).show();
            return;
        }
        String emailRegex = "^[\\w.-]+@gmail\\.com$";
        if (!Pattern.matches(emailRegex, email)) {
            Toast.makeText(this, "Email must end in @gmail.com", Toast.LENGTH_SHORT).show();
            return;
        }

        // Validate Phone (+237 6xx xx xx xx)
        if (TextUtils.isEmpty(phone)) {
            Toast.makeText(this, "Please enter phone number", Toast.LENGTH_SHORT).show();
            return;
        }
        String phoneRegex = "^\\+237 6\\d{2} \\d{2} \\d{2} \\d{2}$";
        if (!Pattern.matches(phoneRegex, phone)) {
            Toast.makeText(this, "Phone must be +237 6xx xx xx xx", Toast.LENGTH_SHORT).show();
            return;
        }

        if (TextUtils.isEmpty(gender)) {
            Toast.makeText(this, "Please enter gender", Toast.LENGTH_SHORT).show();
            return;
        }

        // Validate Password
        if (password.length() < 8) {
            Toast.makeText(this, "Password must be at least 8 characters", Toast.LENGTH_SHORT).show();
            return;
        }

        // SAVE DATA
        android.content.SharedPreferences sharedPreferences = getSharedPreferences("MyAppPrefs", MODE_PRIVATE);
        android.content.SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString("EMAIL_KEY", email);
        editor.putString("PASSWORD_KEY", password);
        editor.putString("NAME_KEY", name);
        editor.putString("GENDER_KEY", gender);
        editor.putString("PHONE_KEY", phone);
        editor.apply();

        // NAVIGATE TO LANDING PAGE
        Intent intent = new Intent(SignUpActivity.this, MainActivity.class);
        intent.putExtra("USER_NAME", name);
        intent.putExtra("USER_GENDER", gender);
        startActivity(intent);
        finish();
    }
}