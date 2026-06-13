package com.example.medicapp;

import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class CodeEmailActivity extends AppCompatActivity {

    private EditText etCode1, etCode2, etCode3, etCode4;
    private Button btnContinue;
    private TextView tvTimer;
    private CountDownTimer countDownTimer;

    // Правильный код для проверки (в реальном приложении приходит с сервера)
    private static final String CORRECT_CODE = "1234";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_code_email);

        // Находим элементы
        etCode1 = findViewById(R.id.et_code_1);
        etCode2 = findViewById(R.id.et_code_2);
        etCode3 = findViewById(R.id.et_code_3);
        etCode4 = findViewById(R.id.et_code_4);
        btnContinue = findViewById(R.id.btn_continue);
        tvTimer = findViewById(R.id.tv_timer);

        // Запускаем таймер
        startTimer();

        // Добавляем слушатели для полей ввода
        setupCodeInputs();

        // Обработчик кнопки
        btnContinue.setOnClickListener(v -> {
            String code = getCode();
            if (code.equals(CORRECT_CODE)) {
                // Переход на экран создания пароля
                Intent intent = new Intent(CodeEmailActivity.this, CreatePasswordActivity.class);
                startActivity(intent);
                finish();
            } else {
                Toast.makeText(this, "Неверный код", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void setupCodeInputs() {
        TextWatcher textWatcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                checkCode();
            }

            @Override
            public void afterTextChanged(Editable s) {}
        };

        // Для первого поля - переход на второе при вводе
        etCode1.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (s.length() == 1) etCode2.requestFocus();
                checkCode();
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        etCode2.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (s.length() == 1) etCode3.requestFocus();
                checkCode();
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        etCode3.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (s.length() == 1) etCode4.requestFocus();
                checkCode();
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        etCode4.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                checkCode();
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }

    private void checkCode() {
        String code = getCode();
        btnContinue.setEnabled(code.length() == 4);
    }

    private String getCode() {
        return etCode1.getText().toString() +
                etCode2.getText().toString() +
                etCode3.getText().toString() +
                etCode4.getText().toString();
    }

    private void startTimer() {
        countDownTimer = new CountDownTimer(180000, 1000) { // 3 минуты
            @Override
            public void onTick(long millisUntilFinished) {
                long minutes = millisUntilFinished / 60000;
                long seconds = (millisUntilFinished % 60000) / 1000;
                tvTimer.setText(String.format("%02d:%02d", minutes, seconds));
            }

            @Override
            public void onFinish() {
                tvTimer.setText("00:00");
                Toast.makeText(CodeEmailActivity.this, "Время вышло", Toast.LENGTH_SHORT).show();
            }
        }.start();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
    }
}