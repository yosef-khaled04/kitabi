package com.bya.kitabi.ui.auth;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Patterns;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.bya.kitabi.MainActivity;
import com.bya.kitabi.R;
import com.bya.kitabi.databinding.ActivityLoginBinding;

public class LoginActivity extends AppCompatActivity {

    private ActivityLoginBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityLoginBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setupListeners();
    }

    private void setupListeners() {
        binding.btnLogin.setOnClickListener(v -> validateAndLogin());

        binding.tvGoToRegister.setOnClickListener(v -> {
            // سيتم ربطها بشاشة RegisterActivity فور دمج عمل عبد الفتاح
            Toast.makeText(this, "الانتقال إلى شاشة إنشاء الحساب", Toast.LENGTH_SHORT).show();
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

        if (password.length() < 8) {
            binding.tilPassword.setError(getString(R.string.error_short_password));
            binding.etPassword.requestFocus();
            return;
        }

        // محاكاة تسجيل الدخول مؤقتاً لحين ربط Firebase Auth ViewModel
        setLoadingState(true);
        Toast.makeText(this, "تم التحقق من البيانات بنجاح", Toast.LENGTH_SHORT).show();
        setLoadingState(false);

        startActivity(new Intent(this, MainActivity.class));
        finish();
    }

    private void setLoadingState(boolean isLoading) {
        binding.progressBar.setVisibility(isLoading ? View.VISIBLE : View.GONE);
        binding.btnLogin.setEnabled(!isLoading);
    }
}