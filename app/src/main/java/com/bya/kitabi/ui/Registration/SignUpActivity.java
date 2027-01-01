
package com.bya.kitabi.ui.Registration;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.bya.kitabi.MainActivity;
import com.bya.kitabi.R;

public class SignUpActivity extends AppCompatActivity {

    private EditText etName;
    private EditText etEmail;
    private EditText etWhatsApp;
    private EditText etPassword;

    private Button btnRegister;
    private ProgressBar progressBar;

    private SignUpViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_sign_up);

        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etWhatsApp = findViewById(R.id.etWhatsApp);
        etPassword = findViewById(R.id.etPassword);

        btnRegister = findViewById(R.id.btnRegister);
        progressBar = findViewById(R.id.progressBar);

        viewModel = new ViewModelProvider(this)
                .get(SignUpViewModel.class);

        observeViewModel();

        btnRegister.setOnClickListener(v -> register());
    }

    private void register() {

        String name = etName.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String whatsapp = etWhatsApp.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        viewModel.register(name, email, whatsapp, password);
    }

    private void observeViewModel() {

        viewModel.getNameError().observe(this, error ->
                etName.setError(error == null ? null : getString(error)));

        viewModel.getEmailError().observe(this, error ->
                etEmail.setError(error == null ? null : getString(error)));

        viewModel.getPhoneError().observe(this, error ->
                etWhatsApp.setError(error == null ? null : getString(error)));

        viewModel.getPasswordError().observe(this, error ->
                etPassword.setError(error == null ? null : getString(error)));

        viewModel.getIsLoading().observe(this, isLoading -> {

            boolean loading = Boolean.TRUE.equals(isLoading);

            btnRegister.setEnabled(!loading);

            progressBar.setVisibility(
                    loading ? View.VISIBLE : View.GONE
            );
        });

        viewModel.getErrorMessage().observe(this, error -> {

            if (error != null) {
                Toast.makeText(
                        this,
                        error,
                        Toast.LENGTH_LONG
                ).show();

                viewModel.clearErrorMessage();
            }
        });

        viewModel.getRegisterSuccess().observe(this, success -> {

            if (Boolean.TRUE.equals(success)) {

                viewModel.clearRegisterSuccess();

                Toast.makeText(
                        this,
                        R.string.signup_success,
                        Toast.LENGTH_SHORT
                ).show();

                Intent intent = new Intent(
                        SignUpActivity.this,
                        MainActivity.class
                );

                startActivity(intent);
                finish();
            }
        });
    }
}
