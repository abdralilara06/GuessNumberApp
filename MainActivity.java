package com.example.guessnumberular;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private int randomNumber;
    private EditText editTextNumber;
    private TextView textViewInstruction;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Инициализация элементов
        editTextNumber = findViewById(R.id.editTextNumber);
        textViewInstruction = findViewById(R.id.textViewInstruction);
        Button buttonGuess = findViewById(R.id.buttonGuess);

        // Генерируем число при запуске
        generateRandomNumber();

        buttonGuess.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                checkGuess();
            }
        });
    }

    private void generateRandomNumber() {
        Random random = new Random();
        // random.nextInt(6) генерирует число от 0 до 5 включительно
        randomNumber = random.nextInt(6);
    }

    private void checkGuess() {
        String input = editTextNumber.getText().toString();

        if (input.isEmpty()) {
            Toast.makeText(this, "Пожалуйста, введите число", Toast.LENGTH_SHORT).show();
            return;
        }

        int userGuess = Integer.parseInt(input);

        if (userGuess == randomNumber) {
            Toast.makeText(this, "Поздравляю! Вы угадали!", Toast.LENGTH_LONG).show();
            // Генерируем новое число для следующего раунда
            generateRandomNumber();
            editTextNumber.setText("");
        } else {
            Toast.makeText(this, "Неверно! Попробуйте еще раз.", Toast.LENGTH_SHORT).show();
        }
    }
}