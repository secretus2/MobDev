package com.example.myfirstapp.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.example.myfirstapp.*;

public class MainFragment extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_main, container, false);

        // Находим все View стандартным способом
        TextView welcomeTextView = view.findViewById(R.id.welcomeTextView);

        // Кнопки для Лаб №3
        Button btnLinearChat = view.findViewById(R.id.btnLinearChat);
        Button btnConstraintChat = view.findViewById(R.id.btnConstraintChat);
        Button btnFrameViewer = view.findViewById(R.id.btnFrameViewer);

        // Обработчики для навигации к Лаб №3
        btnLinearChat.setOnClickListener(v -> {
            startActivity(new Intent(getActivity(), LinearChatActivity.class));
        });

        btnConstraintChat.setOnClickListener(v -> {
            startActivity(new Intent(getActivity(), ConstraintChatActivity.class));
        });

        btnFrameViewer.setOnClickListener(v -> {
            startActivity(new Intent(getActivity(), FrameImageViewerActivity.class));
        });

        return view;
    }
}