package com.example.my3application;


import android.widget.TextView;


import static android.text.method.TextKeyListener.clear;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButton;

import org.jspecify.annotations.NonNull;

public class MainActivity extends AppCompatActivity {
    private TextView resultText;
    private String input = "";

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;


        });


            resultText = findViewById(R.id.result_text);

            // Числовые кнопки
            int[] numberIds = {
                    R.id.zero, R.id.one, R.id.two, R.id.three, R.id.four,
                    R.id.five, R.id.six, R.id.seven, R.id.eght, R.id.nine
            };

            View.OnClickListener numberClickListener = new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    MaterialButton b = (MaterialButton) v;
                    String digit = b.getText().toString();

                    // убираем начальный 0
                    if (input.equals("0")) input = "";

                    input += digit;
                    resultText.setText(input);
                }
            };

            // Назначаем обработчик всем цифрам
            for (int id : numberIds) {
                findViewById(id).setOnClickListener(numberClickListener);
            }

            // Точка
            findViewById(R.id.dot).setOnClickListener(v -> {
                if (!input.contains(".")) {
                    if (input.isEmpty()) input = "0";
                    input += ".";
                    resultText.setText(input);
                }
            });

            // Очистка
            findViewById(R.id.ac).setOnClickListener(v -> {
                input = "0";
                resultText.setText(input);
            });


        }
    }





