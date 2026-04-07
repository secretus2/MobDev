package com.example.myfirstapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class ConstraintChatActivity extends AppCompatActivity {

    private EditText inputMessage;
    private Button sendButton;
    private ScrollView scrollView;
    private LinearLayout messagesContainer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_constraint_chat);

        inputMessage = findViewById(R.id.inputMessageConstraint);
        sendButton = findViewById(R.id.sendButtonConstraint);
        scrollView = findViewById(R.id.scrollViewConstraint);
        messagesContainer = findViewById(R.id.messagesContainerConstraint);

        sendButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String message = inputMessage.getText().toString().trim();
                if (!message.isEmpty()) {
                    addMessageToChat(message);
                    inputMessage.setText("");
                    scrollView.post(() -> scrollView.fullScroll(ScrollView.FOCUS_DOWN));
                } else {
                    Toast.makeText(ConstraintChatActivity.this, "Введите сообщение", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    private void addMessageToChat(String text) {
        TextView newMessage = new TextView(this);
        newMessage.setText(text);
        newMessage.setBackgroundResource(android.R.drawable.dialog_holo_light_frame);
        newMessage.setPadding(
                getResources().getDimensionPixelSize(R.dimen.chat_input_padding),
                getResources().getDimensionPixelSize(R.dimen.chat_input_padding),
                getResources().getDimensionPixelSize(R.dimen.chat_input_padding),
                getResources().getDimensionPixelSize(R.dimen.chat_input_padding)
        );
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        params.bottomMargin = getResources().getDimensionPixelSize(R.dimen.chat_message_margin);
        newMessage.setLayoutParams(params);
        messagesContainer.addView(newMessage);
    }
}