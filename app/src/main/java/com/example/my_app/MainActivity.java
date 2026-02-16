package com.example.my_app;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    TextView tvWelcome, tvEmail, tvPhone;
    Button btnLogout, btnEditProfile;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_landing);

        // 1. Initialize Views
        tvWelcome = findViewById(R.id.tvWelcome);
        tvEmail = findViewById(R.id.tvEmail);
        tvPhone = findViewById(R.id.tvPhone);
        btnLogout = findViewById(R.id.btnLogout);
        btnEditProfile = findViewById(R.id.btnEditProfile);

        // 2. Get User Data from Intent (Name/Gender)
        String name = getIntent().getStringExtra("USER_NAME");
        String gender = getIntent().getStringExtra("USER_GENDER");

        // 3. Get Extra Data from SharedPreferences (Email/Phone)
        android.content.SharedPreferences sharedPreferences = getSharedPreferences("MyAppPrefs", MODE_PRIVATE);
        String email = sharedPreferences.getString("EMAIL_KEY", "Not Available");
        String phone = sharedPreferences.getString("PHONE_KEY", "Not Available");

        // 4. Set the Welcome Text
        if (name != null && gender != null) {
            String title = "Mr";
            if (gender.equalsIgnoreCase("Female")) {
                title = "Mrs";
            }
            tvWelcome.setText(title + " " + name);
        } else {
            tvWelcome.setText("Welcome User");
        }

        // 5. Set Details
        tvEmail.setText(email);
        tvPhone.setText(phone);

        // 6. Logout Button Logic
        btnLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Clear "Remember Me" data on logout for security
                android.content.SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.putBoolean("REMEMBER_ME", false);
                editor.apply();

                Intent intent = new Intent(MainActivity.this, LogInActivity.class);
                startActivity(intent);
                finish();
            }
        });

        // 7. Edit Profile Button Logic
        btnEditProfile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(MainActivity.this, "Edit Profile Feature", Toast.LENGTH_SHORT).show();
            }
        });
    }
}