package com.bya.kitabi.ui.Registration;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.bya.kitabi.MainActivity;
import com.bya.kitabi.R;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.bya.kitabi.R;
import com.bya.kitabi.data.repository.AuthRepository;
import com.bya.kitabi.utils.authUtils.ValidationUtils;
import com.google.firebase.auth.FirebaseUser;

public class SignUpActivity extends AppCompatActivity {

    private EditText etName;
    private EditText etEmail;
    private EditText etWhatsApp;
    private EditText etPassword;

    private Button btnRegister;

    private AuthRepository authRepository;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_sign_up);

        // Initialize views
        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etWhatsApp = findViewById(R.id.etWhatsApp);
        etPassword = findViewById(R.id.etPassword);

        btnRegister = findViewById(R.id.btnRegister);

        // Initialize repository
        authRepository = new AuthRepository();

        // Register button
        btnRegister.setOnClickListener(v -> register());
    }

    private void register() {

        String name = etName.getText().toString().trim();

        String email = etEmail.getText().toString().trim();

        String whatsapp = etWhatsApp.getText().toString().trim();

        String password = etPassword.getText().toString();

        // Validate name
        if (!ValidationUtils.isValidName(name)) {

            etName.setError("يرجى إدخال الاسم");

            return;
        }

        // Validate email
        if (!ValidationUtils.isValidEmail(email)) {

            etEmail.setError("يرجى إدخال بريد إلكتروني صحيح");

            return;
        }

        // Validate phone
        if (!ValidationUtils.isValidPhone(whatsapp)) {

            etWhatsApp.setError("يرجى إدخال رقم واتساب صحيح");

            return;
        }

        // Validate password
        if (!ValidationUtils.isValidPassword(password)) {

            etPassword.setError(
                    "كلمة المرور يجب أن تكون 6 خانات على الأقل"
            );

            return;
        }

        // Disable button while registering
        btnRegister.setEnabled(false);

        authRepository.register(
                name,
                email,
                whatsapp,
                password,

                new AuthRepository.AuthCallback() {

                    @Override
                    public void onSuccess(FirebaseUser user) {

                        Toast.makeText(
                                SignUpActivity.this,
                                "تم إنشاء الحساب بنجاح",
                                Toast.LENGTH_SHORT
                        ).show();

                        // Navigate to Home
                        Intent intent = new Intent(
                                SignUpActivity.this,
                                MainActivity.class
                        );

                        startActivity(intent);

                        finish();
                    }

                    @Override
                    public void onError(String errorMessage) {

                        btnRegister.setEnabled(true);

                        Toast.makeText(
                                SignUpActivity.this,
                                errorMessage,
                                Toast.LENGTH_LONG
                        ).show();
                    }
                }
        );
    }
}