package com.example.medicapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;

public class OnboardingActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_onboarding);

        // Находим элементы по их ID
        ViewPager2 viewPager = findViewById(R.id.view_pager);
        viewPager.setAdapter(new OnboardingAdapter(this));

        TextView tvSkip = findViewById(R.id.tv_skip);
        tvSkip.setOnClickListener(v -> {
            // Переход к экрану "Вход и регистрация"
            Intent intent = new Intent(OnboardingActivity.this, LoginActivity.class);
            startActivity(intent);
            finish();
        });
    }
}