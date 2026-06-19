package com.example.medicapp;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class CreateCardActivity extends AppCompatActivity {

    private EditText etCardNumber, etExpiryDate, etCVV;
    private Button btnContinue;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_card);

        // Находим элементы
        etCardNumber = findViewById(R.id.et_card_number);
        etExpiryDate = findViewById(R.id.et_expiry_date);
        etCVV = findViewById(R.id.et_cvv);
        btnContinue = findViewById(R.id.btn_continue);

        // Добавляем слушатели изменения текста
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

        etCardNumber.addTextChangedListener(textWatcher);
        etExpiryDate.addTextChangedListener(textWatcher);
        etCVV.addTextChangedListener(textWatcher);

        // Обработчик кнопки
        btnContinue.setOnClickListener(v -> {
            Toast.makeText(this, "Карта добавлена!", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(this, AnalysesActivity.class));
            finish();
        });
    }

    private void checkFields() {
        String cardNumber = etCardNumber.getText().toString().trim();
        String expiryDate = etExpiryDate.getText().toString().trim();
        String cvv = etCVV.getText().toString().trim();

        // Кнопка активна только если все поля заполнены
        btnContinue.setEnabled(!cardNumber.isEmpty() && !expiryDate.isEmpty() && !cvv.isEmpty());
    }
}