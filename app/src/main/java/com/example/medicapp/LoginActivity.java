package com.example.medicapp;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    private EditText etEmail, etPassword;
    private Button btnLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        etEmail = findViewById(R.id.et_email);
        etPassword = findViewById(R.id.et_password);
        btnLogin = findViewById(R.id.btn_login);

        // Слушатель изменения текста
        TextWatcher textWatcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                checkFields();
            }

            @Override
            public void afterTextChanged(Editable s) {}
        };

        etEmail.addTextChangedListener(textWatcher);
        etPassword.addTextChangedListener(textWatcher);

        // Обработчик кнопки
        btnLogin.setOnClickListener(v -> {
            // Переход на экран "Код из Email"
            Intent intent = new Intent(LoginActivity.this, CodeEmailActivity.class);
            startActivity(intent);
        });
    }

    private void checkFields() {
        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        // Кнопка активна только если оба поля не пустые
        btnLogin.setEnabled(!email.isEmpty() && !password.isEmpty());
    }
}