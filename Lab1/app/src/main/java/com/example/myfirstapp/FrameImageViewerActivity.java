package com.example.myfirstapp;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Random;

public class FrameImageViewerActivity extends AppCompatActivity {

    private ImageView imageView;
    private ImageButton nextButton;

    // Массив с ID всех ваших картинок из папки res/drawable
    private int[] imageIds = {
            R.drawable.image_1,  // Замените на ваши имена
            R.drawable.image_2,
            R.drawable.image_3
            // добавьте остальные
    };

    private int currentIndex = 0;
    private Random random = new Random();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_frame_image_viewer);

        imageView = findViewById(R.id.imageViewer);
        nextButton = findViewById(R.id.nextImageButton);

        nextButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Вариант 1: Циклический перебор
                currentIndex = (currentIndex + 1) % imageIds.length;
                imageView.setImageResource(imageIds[currentIndex]);

                // Вариант 2: Рандомный выбор (раскомментируйте, если хотите его)
                // int randomIndex = random.nextInt(imageIds.length);
                // imageView.setImageResource(imageIds[randomIndex]);
            }
        });
    }
}