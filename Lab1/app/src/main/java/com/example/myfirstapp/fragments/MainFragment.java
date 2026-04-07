package com.example.myfirstapp.fragments;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import androidx.fragment.app.Fragment;
import com.example.myfirstapp.R;
import com.example.myfirstapp.SecondActivity;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class MainFragment extends Fragment {

    private EditText userNameEditText;
    private Button openSecondActivityButton;
    private TextView dateResultTextView;
    private Button openPlayMarketButton;
    private Button takePhotoButton;
    private Button selectImageButton;
    private ImageView imageView;
    private Uri photoUri;

    // Launcher для запроса разрешений
    private final ActivityResultLauncher<String> requestPermissionLauncher = registerForActivityResult(
            new ActivityResultContracts.RequestPermission(),
            isGranted -> {
                if (isGranted) {
                    // Разрешение получено, открываем камеру
                    openCamera();
                } else {
                    Toast.makeText(getActivity(), "Нет разрешения на использование камеры", Toast.LENGTH_SHORT).show();
                }
            }
    );

    // Launcher для SecondActivity
    private final ActivityResultLauncher<Intent> secondActivityLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == Activity.RESULT_OK && result.getData() != null) {
                    long dateMillis = result.getData().getLongExtra("SELECTED_DATE", 0);
                    if (dateMillis > 0) {
                        SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy HH:mm", Locale.getDefault());
                        String dateString = sdf.format(new Date(dateMillis));
                        dateResultTextView.setText("Выбрана дата: " + dateString);
                    }
                }
            }
    );

    // Launcher для выбора картинки из галереи
    private final ActivityResultLauncher<Intent> galleryLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == Activity.RESULT_OK && result.getData() != null) {
                    Uri imageUri = result.getData().getData();
                    imageView.setImageURI(imageUri);
                }
            }
    );

    // Launcher для камеры
    private final ActivityResultLauncher<Uri> cameraLauncher = registerForActivityResult(
            new ActivityResultContracts.TakePicture(),
            success -> {
                if (success) {
                    imageView.setImageURI(photoUri);
                } else {
                    Toast.makeText(getActivity(), "Фото не сохранено", Toast.LENGTH_SHORT).show();
                }
            }
    );

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_main, container, false);

        userNameEditText = view.findViewById(R.id.userNameEditText);
        openSecondActivityButton = view.findViewById(R.id.openSecondActivityButton);
        dateResultTextView = view.findViewById(R.id.dateResultTextView);
        openPlayMarketButton = view.findViewById(R.id.openPlayMarketButton);
        takePhotoButton = view.findViewById(R.id.takePhotoButton);
        selectImageButton = view.findViewById(R.id.selectImageButton);
        imageView = view.findViewById(R.id.imageView);

        return view;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        openSecondActivityButton.setOnClickListener(v -> onOpenSecondActivityClick());
        openPlayMarketButton.setOnClickListener(v -> onOpenPlayMarketClick());
        selectImageButton.setOnClickListener(v -> onSelectImageClick());
        takePhotoButton.setOnClickListener(v -> onTakePhotoClick());
    }

    private void onOpenSecondActivityClick() {
        // Получаем введенное имя из EditText
        String userName = userNameEditText.getText().toString().trim();

        // Если имя пустое, используем значение по умолчанию
        if (userName.isEmpty()) {
            userName = "Гость";
            Toast.makeText(getActivity(), "Введите имя", Toast.LENGTH_SHORT).show();
        }

        // Создаем Intent и передаем имя
        Intent intent = new Intent(getActivity(), SecondActivity.class);
        intent.putExtra("USER_NAME", userName);
        secondActivityLauncher.launch(intent);
    }

    private void onOpenPlayMarketClick() {
        try {
            Intent intent = new Intent(Intent.ACTION_VIEW,
                    Uri.parse("market://details?id=com.whatsapp"));
            startActivity(intent);
        } catch (android.content.ActivityNotFoundException e) {
            Intent intent = new Intent(Intent.ACTION_VIEW,
                    Uri.parse("https://play.google.com/store/apps/details?id=com.whatsapp"));
            startActivity(intent);
        }
    }

    private void onSelectImageClick() {
        Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        intent.setType("image/*");
        galleryLauncher.launch(intent);
    }

    private void onTakePhotoClick() {
        // Проверяем разрешение на камеру
        if (ContextCompat.checkSelfPermission(requireContext(), android.Manifest.permission.CAMERA)
                == PackageManager.PERMISSION_GRANTED) {
            // Разрешение уже есть
            openCamera();
        } else {
            // Запрашиваем разрешение
            requestPermissionLauncher.launch(android.Manifest.permission.CAMERA);
        }
    }

    private void openCamera() {
        try {
            File photoFile = createImageFile();
            if (photoFile != null) {
                photoUri = FileProvider.getUriForFile(requireContext(),
                        requireContext().getPackageName() + ".fileprovider",
                        photoFile);
                cameraLauncher.launch(photoUri);
            }
        } catch (IOException e) {
            Toast.makeText(getActivity(), "Ошибка при создании файла: " + e.getMessage(), Toast.LENGTH_SHORT).show();
            e.printStackTrace();
        }
    }

    private File createImageFile() throws IOException {
        String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(new Date());
        String imageFileName = "JPEG_" + timeStamp + "_";
        File storageDir = requireContext().getExternalFilesDir(null);
        return File.createTempFile(imageFileName, ".jpg", storageDir);
    }
}