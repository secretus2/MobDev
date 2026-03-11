package com.example.myfirstapp.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;

import com.example.myfirstapp.R;

public class MainFragment extends Fragment {

    private Button buttonInFirst;
    private TextView welcomeTextView;
    private TextView mainTextView;

    private OnButtonClickListener listener;

    // Интерфейс для колбеков
    public interface OnButtonClickListener {
        void onButtonInFirstClicked();
    }

    // Метод для установки слушателя
    public void setOnButtonClickListener(OnButtonClickListener listener) {
        this.listener = listener;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_main, container, false);

        // Инициализация view
        welcomeTextView = view.findViewById(R.id.welcomeTextView);
        mainTextView = view.findViewById(R.id.mainTextView);
        buttonInFirst = view.findViewById(R.id.buttonInFirst);

        // Обработчик для кнопки в первом фрагменте
        buttonInFirst.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (listener != null) {
                    listener.onButtonInFirstClicked(); // Вызываем колбек
                }
            }
        });

        return view;
    }

    // Метод для изменения цвета кнопки извне
    public void changeButtonColor(int color) {
        buttonInFirst.setBackgroundColor(color);
    }

    // Метод для сброса цвета кнопки
    public void resetButtonColor() {
        buttonInFirst.setBackgroundColor(
                getResources().getColor(android.R.color.darker_gray)
        );
    }
}