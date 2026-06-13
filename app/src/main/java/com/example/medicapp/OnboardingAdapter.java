package com.example.medicapp;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

public class OnboardingAdapter extends FragmentStateAdapter {
    public OnboardingAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        if (position == 0) {
            return OnboardingFragment.newInstance(R.drawable.ic_onboard_1, "Пробирка", "Описание первого экрана");
        } else if (position == 1) {
            return OnboardingFragment.newInstance(R.drawable.ic_onboard_2, "Уведомления", "Описание второго экрана");
        } else {
            return OnboardingFragment.newInstance(R.drawable.ic_onboard_3, "Мониторинг", "Описание третьего экрана");
        }
    }

    @Override
    public int getItemCount() {
        return 3;
    }
}