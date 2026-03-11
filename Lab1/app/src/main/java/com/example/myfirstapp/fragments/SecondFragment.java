package com.example.myfirstapp.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.fragment.app.Fragment;

import com.example.myfirstapp.R;

public class SecondFragment extends Fragment {

    private Button buttonInSecond;
    private OnButtonClickListener listener;

    // Интерфейс для колбеков
    public interface OnButtonClickListener {
        void onButtonInSecondClicked();
    }

    // Метод для установки слушателя
    public void setOnButtonClickListener(OnButtonClickListener listener) {
        this.listener = listener;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_second, container, false);

        buttonInSecond = view.findViewById(R.id.buttonInSecond);

        // При нажатии на кнопку во втором фрагменте
        buttonInSecond.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (listener != null) {
                    listener.onButtonInSecondClicked(); // Вызываем колбек
                }
            }
        });

        return view;
    }

    // Метод для изменения цвета кнопки извне
    public void changeButtonColor(int color) {
        buttonInSecond.setBackgroundColor(color);
    }

    // Метод для сброса цвета кнопки
    public void resetButtonColor() {
        buttonInSecond.setBackgroundColor(
                getResources().getColor(android.R.color.darker_gray)
        );
    }
}