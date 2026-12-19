package com.bya.kitabi;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.bya.kitabi.databinding.ActivityMainBinding;
import com.bya.kitabi.ui.auth.LoginActivity;
import com.bya.kitabi.ui.auth.LoginViewModel;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private LoginViewModel loginViewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        loginViewModel = new ViewModelProvider(this).get(LoginViewModel.class);

        // عرض بريد المستخدم الحالي للتأكد من نجاح الجلسة
        if (loginViewModel.getCurrentUser() != null) {
            String email = loginViewModel.getCurrentUser().getEmail();
            binding.tvWelcomeUser.setText("أهلاً بك:\n" + email);
        }

        binding.btnLogout.setOnClickListener(v -> {
            loginViewModel.logout();
            Toast.makeText(this, "تم تسجيل الخروج بنجاح", Toast.LENGTH_SHORT).show();

            Intent intent = new Intent(MainActivity.this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });
    }
}