package com.bya.kitabi;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.bya.kitabi.databinding.ActivityMainBinding;
import com.bya.kitabi.ui.auth.LoginActivity;
import com.bya.kitabi.ui.auth.LoginViewModel;
import com.bya.kitabi.ui.home.BookAdapter;
import com.bya.kitabi.ui.home.HomeViewModel;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private LoginViewModel loginViewModel;
    private HomeViewModel homeViewModel;
    private BookAdapter bookAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        homeViewModel = new ViewModelProvider(this).get(HomeViewModel.class);
        bookAdapter = new BookAdapter();

        binding.rvBooks.setLayoutManager(new LinearLayoutManager(this));
        binding.rvBooks.setAdapter(bookAdapter);

        homeViewModel.getBooksLiveData().observe(this, books -> {
            bookAdapter.setBooks(books);
        });

        homeViewModel.getErrorLiveData().observe(this, error -> {
            if (error != null && !error.isEmpty()) {
                Toast.makeText(this, error, Toast.LENGTH_SHORT).show();
            }
        });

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

    @Override
    protected void onStart() {
        super.onStart();
        homeViewModel.startListeningToBooks();
    }

    @Override
    protected void onStop() {
        super.onStop();
        homeViewModel.stopListeningToBooks();
    }
}