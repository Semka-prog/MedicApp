package com.example.medicapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class CreatePasswordActivity extends AppCompatActivity {

    private View dot1, dot2, dot3, dot4;
    private TextView tvSkip;
    private StringBuilder password;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_password);

        // Находим элементы
        dot1 = findViewById(R.id.dot_1);
        dot2 = findViewById(R.id.dot_2);
        dot3 = findViewById(R.id.dot_3);
        dot4 = findViewById(R.id.dot_4);
        tvSkip = findViewById(R.id.tv_skip);

        password = new StringBuilder();

        // Обработчики кнопок цифровой клавиатуры
        setupNumberButton(R.id.btn_1, "1");
        setupNumberButton(R.id.btn_2, "2");
        setupNumberButton(R.id.btn_3, "3");
        setupNumberButton(R.id.btn_4, "4");
        setupNumberButton(R.id.btn_5, "5");
        setupNumberButton(R.id.btn_6, "6");
        setupNumberButton(R.id.btn_7, "7");
        setupNumberButton(R.id.btn_8, "8");
        setupNumberButton(R.id.btn_9, "9");
        setupNumberButton(R.id.btn_0, "0");

        // Обработчик кнопки "Пропустить"
        tvSkip.setOnClickListener(v -> {
            // Переход на экран создания карты
            Intent intent = new Intent(CreatePasswordActivity.this, CreateCardActivity.class);
            startActivity(intent);
            finish();
        });
    }

    private void setupNumberButton(int buttonId, final String number) {
        Button btn = findViewById(buttonId);
        btn.setOnClickListener(v -> {
            if (password.length() < 4) {
                password.append(number);
                updateDots();

                // Если введено 4 цифры - автоматический переход
                if (password.length() == 4) {
                    // Небольшая задержка для визуального эффекта
                    v.postDelayed(() -> {
                        Intent intent = new Intent(CreatePasswordActivity.this, CreateCardActivity.class);
                        startActivity(intent);
                        finish();
                    }, 300);
                }
            }
        });
    }

    private void updateDots() {
        // Сбрасываем все кружочки в серый
        dot1.setBackgroundResource(R.drawable.circle_gray);
        dot2.setBackgroundResource(R.drawable.circle_gray);
        dot3.setBackgroundResource(R.drawable.circle_gray);
        dot4.setBackgroundResource(R.drawable.circle_gray);

        // Заполняем синим введённые цифры
        if (password.length() >= 1) dot1.setBackgroundResource(R.drawable.circle_blue);
        if (password.length() >= 2) dot2.setBackgroundResource(R.drawable.circle_blue);
        if (password.length() >= 3) dot3.setBackgroundResource(R.drawable.circle_blue);
        if (password.length() >= 4) dot4.setBackgroundResource(R.drawable.circle_blue);
    }
}