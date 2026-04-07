package com.example.myfirstapp; // замените на ваш пакет

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.TextView;
import android.widget.TimePicker;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Calendar;

public class SecondActivity extends AppCompatActivity {

    private TextView userNameTextView;
    private DatePicker datePicker;
    private TimePicker timePicker;
    private Button okButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        userNameTextView = findViewById(R.id.userNameTextView);
        datePicker = findViewById(R.id.datePicker);
        timePicker = findViewById(R.id.timePicker);
        okButton = findViewById(R.id.okButton);

        // Получаем имя из Intent
        String userName = getIntent().getStringExtra("USER_NAME");
        if (userName != null && !userName.isEmpty()) {
            userNameTextView.setText("Привет, " + userName + "!");
        } else {
            userNameTextView.setText("Привет, Гость!");
        }

        // Устанавливаем текущую дату и время
        Calendar calendar = Calendar.getInstance();
        datePicker.updateDate(calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH));
        timePicker.setHour(calendar.get(Calendar.HOUR_OF_DAY));
        timePicker.setMinute(calendar.get(Calendar.MINUTE));

        okButton.setOnClickListener(v -> {
            // Получаем выбранную дату в миллисекундах
            Calendar selectedCalendar = Calendar.getInstance();
            selectedCalendar.set(datePicker.getYear(),
                    datePicker.getMonth(),
                    datePicker.getDayOfMonth(),
                    timePicker.getHour(),
                    timePicker.getMinute());

            long timeInMillis = selectedCalendar.getTimeInMillis();

            Intent resultIntent = new Intent();
            resultIntent.putExtra("SELECTED_DATE", timeInMillis);
            setResult(Activity.RESULT_OK, resultIntent);
            finish();
        });
    }
}