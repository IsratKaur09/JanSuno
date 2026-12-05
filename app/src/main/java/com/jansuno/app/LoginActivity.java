
package com.jansuno.app;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;
import android.graphics.Color;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.os.LocaleListCompat;

public class LoginActivity extends AppCompatActivity {

    Button btnLogin;
    TextView tvRegister, tvAdminLogin, tvForgotPassword;
    TextView tvEnglish, tvHindi;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        // Find views
        btnLogin = findViewById(R.id.btnLogin);
        tvRegister = findViewById(R.id.tvRegister);
        tvAdminLogin = findViewById(R.id.tvAdminLogin);
        tvForgotPassword = findViewById(R.id.tvForgotPassword);

        tvEnglish = findViewById(R.id.tvEnglish);
        tvHindi = findViewById(R.id.tvHindi);

        // Show currently selected language
        updateLanguageToggle();

        // English button
        tvEnglish.setOnClickListener(v -> {
            AppCompatDelegate.setApplicationLocales(
                    LocaleListCompat.forLanguageTags("en")
            );
        });

        // Hindi button
        tvHindi.setOnClickListener(v -> {
            AppCompatDelegate.setApplicationLocales(
                    LocaleListCompat.forLanguageTags("hi")
            );
        });

        // Login button
        btnLogin.setOnClickListener(v -> {
            Intent intent = new Intent(
                    LoginActivity.this,
                    CategoryActivity.class
            );
            startActivity(intent);
        });

        // Register
        tvRegister.setOnClickListener(v -> {
            Toast.makeText(this,
                    "Registration screen coming next!",
                    Toast.LENGTH_SHORT).show();
        });

        // Admin Login
        tvAdminLogin.setOnClickListener(v -> {
            Toast.makeText(this,
                    "Admin login will be set up soon!",
                    Toast.LENGTH_SHORT).show();
        });

        // Forgot Password
        tvForgotPassword.setOnClickListener(v -> {
            Toast.makeText(this,
                    "Password recovery will be set up soon!",
                    Toast.LENGTH_SHORT).show();
        });
    }

    // Update selected language appearance
    private void updateLanguageToggle() {

        LocaleListCompat locales =
                AppCompatDelegate.getApplicationLocales();

        String language = locales.isEmpty()
                ? "en"
                : locales.get(0).getLanguage();

        if (language.equals("hi")) {

            tvHindi.setBackgroundColor(Color.parseColor("#2878B5"));
            tvHindi.setTextColor(Color.WHITE);

            tvEnglish.setBackgroundColor(Color.TRANSPARENT);
            tvEnglish.setTextColor(Color.parseColor("#173B57"));

        } else {

            tvEnglish.setBackgroundColor(Color.parseColor("#2878B5"));
            tvEnglish.setTextColor(Color.WHITE);

            tvHindi.setBackgroundColor(Color.TRANSPARENT);
            tvHindi.setTextColor(Color.parseColor("#173B57"));
        }
    }
}
