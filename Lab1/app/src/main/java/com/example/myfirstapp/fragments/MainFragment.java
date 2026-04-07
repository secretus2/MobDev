package com.example.myfirstapp.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.example.myfirstapp.R;
import com.example.myfirstapp.databinding.FragmentMainBinding; // автоматически сгенерированный класс

public class MainFragment extends Fragment {

    private FragmentMainBinding binding; // ViewBinding объект

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        // Создаем binding
        binding = FragmentMainBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Устанавливаем обработчики кнопок напрямую через binding
        binding.changeTextButton.setOnClickListener(v -> {
            binding.welcomeTextView.setText(R.string.text_changed);
            binding.mainTextView.setText(R.string.text_changed);
        });

        binding.showToastButton.setOnClickListener(v -> {
            Toast.makeText(getActivity(), R.string.toast_message, Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null; // Важно! Предотвращает утечку памяти
    }
}