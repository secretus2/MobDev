package com.example.myfirstapp;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import android.graphics.Color;
import android.os.Bundle;

import com.example.myfirstapp.fragments.MainFragment;
import com.example.myfirstapp.fragments.SecondFragment;

public class MainActivity extends AppCompatActivity implements
        MainFragment.OnButtonClickListener,
        SecondFragment.OnButtonClickListener {

    private MainFragment mainFragment;
    private SecondFragment secondFragment;

    private boolean isSecondButtonRed = false;// для отслеживания цвета кнопки во втором фрагменте
    private boolean isFirstButtonGreen = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        if (savedInstanceState == null) {
            // Создаем фрагменты
            mainFragment = new MainFragment();
            secondFragment = new SecondFragment();

            // Устанавливаем слушатели
            mainFragment.setOnButtonClickListener(this);
            secondFragment.setOnButtonClickListener(this);

            // Добавляем фрагменты
            FragmentManager fragmentManager = getSupportFragmentManager();
            FragmentTransaction transaction = fragmentManager.beginTransaction();

            // Первый фрагмент занимает верхнюю половину
            transaction.replace(R.id.container_top, mainFragment);

            // Второй фрагмент занимает нижнюю половину
            transaction.replace(R.id.container_bottom, secondFragment);

            transaction.commit();
        } else {
            // Восстанавливаем ссылки на фрагменты
            mainFragment = (MainFragment) getSupportFragmentManager()
                    .findFragmentById(R.id.container_top);
            secondFragment = (SecondFragment) getSupportFragmentManager()
                    .findFragmentById(R.id.container_bottom);
        }
    }

    @Override
    public void onButtonInFirstClicked() {
        // Когда нажата кнопка в ПЕРВОМ фрагменте
        // Меняем цвет кнопки во ВТОРОМ фрагменте на красный

        if (!isSecondButtonRed) {
            secondFragment.changeButtonColor(Color.RED);
            isSecondButtonRed = true;
        } else {
            secondFragment.resetButtonColor();
            isSecondButtonRed = false;
        }
    }

    @Override
    public void onButtonInSecondClicked() {
        // Когда нажата кнопка во ВТОРОМ фрагменте
        // Меняем цвет кнопки в ПЕРВОМ фрагменте на зеленый

        if (!isFirstButtonGreen) { // Проверяем флаг
            mainFragment.changeButtonColor(
                    getResources().getColor(android.R.color.holo_green_dark)
            );
            isFirstButtonGreen = true; // Устанавливаем флаг
        } else {
            mainFragment.resetButtonColor(); // Сбрасываем цвет
            isFirstButtonGreen = false; // Сбрасываем флаг
        }

    }
}