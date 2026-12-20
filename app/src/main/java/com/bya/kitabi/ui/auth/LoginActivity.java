package com.bya.kitabi.ui.auth;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Patterns;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.bya.kitabi.MainActivity;
import com.bya.kitabi.R;
import com.bya.kitabi.databinding.ActivityLoginBinding;
import com.bya.kitabi.ui.Registration.SignUpActivity;

public class LoginActivity extends AppCompatActivity {

    private ActivityLoginBinding binding;
    private LoginViewModel loginViewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityLoginBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // تهيئة الـ ViewModel
        loginViewModel = new ViewModelProvider(this).get(LoginViewModel.class);

        // 1. إذا كان المستخدم مسجل دخول من قبل، يفتح الرئيسية مباشرة
        if (loginViewModel.isUserLoggedIn()) {
            goToMainActivity();
            return;
        }

        setupListeners();
        observeViewModel();
    }

    private void setupListeners() {
        binding.btnLogin.setOnClickListener(v -> validateAndLogin());

        binding.tvGoToRegister.setOnClickListener(v -> {
            Intent intent = new Intent(LoginActivity.this, SignUpActivity.class);
            startActivity(intent);
        });
    }

    private void observeViewModel() {
        // مراقبة حالة التحميل
        loginViewModel.getIsLoading().observe(this, isLoading -> {
            if (isLoading != null) {
                setLoadingState(isLoading);
            }
        });

        // مراقبة رسائل الخطأ القادمة من Firebase / ViewModel
        loginViewModel.getErrorMessage().observe(this, error -> {
            if (error != null && !error.isEmpty()) {
                Toast.makeText(this, error, Toast.LENGTH_SHORT).show();
            }
        });

        // مراقبة نجاح تسجيل الدخول
        loginViewModel.getLoginSuccess().observe(this, success -> {
            if (Boolean.TRUE.equals(success)) {
                Toast.makeText(this, "تم تسجيل الدخول بنجاح", Toast.LENGTH_SHORT).show();
                goToMainActivity();
            }
        });
    }

    private void validateAndLogin() {
        // تصفير الأخطاء السابقة
        binding.tilEmail.setError(null);
        binding.tilPassword.setError(null);

        String email = binding.etEmail.getText() != null ? binding.etEmail.getText().toString().trim() : "";
        String password = binding.etPassword.getText() != null ? binding.etPassword.getText().toString().trim() : "";

        if (TextUtils.isEmpty(email)) {
            binding.tilEmail.setError(getString(R.string.error_empty_email));
            binding.etEmail.requestFocus();
            return;
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            binding.tilEmail.setError(getString(R.string.error_invalid_email));
            binding.etEmail.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(password)) {
            binding.tilPassword.setError(getString(R.string.error_empty_password));
            binding.etPassword.requestFocus();
            return;
        }

        // 2. كلمة السر 6 خانات على الأقل
        if (password.length() < 6) {
            binding.tilPassword.setError("كلمة المرور يجب أن تكون 6 أحرف على الأقل");
            binding.etPassword.requestFocus();
            return;
        }

        // 3. استدعاء تسجيل الدخول الفعلي عبر ViewModel
        loginViewModel.login(email, password);
    }

    private void setLoadingState(boolean isLoading) {
        binding.progressBar.setVisibility(isLoading ? View.VISIBLE : View.GONE);
        binding.btnLogin.setEnabled(!isLoading);
    }

    private void goToMainActivity() {
        startActivity(new Intent(this, MainActivity.class));
        finish();
    }
}