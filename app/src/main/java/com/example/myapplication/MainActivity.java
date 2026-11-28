package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.dialog.MaterialAlertDialogBuilder;

public class MainActivity extends AppCompatActivity {

    EditText fio, phone, adress;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        fio = findViewById(R.id.fio);
        phone = findViewById(R.id.phone);
        adress = findViewById(R.id.adress);
    }

    public void onClick(View view) {
        if (fio.getText().toString().trim().isEmpty()) {
            showHint("Ошибка", "Пожалуйста, заполните поле «Фамилия, Имя, Отчество»");
        } else if (phone.getText().toString().trim().isEmpty()) {
            showHint("Ошибка", "Пожалуйста, заполните поле «Телефон»");
        } else if (adress.getText().toString().trim().isEmpty()) {
            showHint("Ошибка", "Пожалуйста, заполните поле «Адрес доставки»");
        } else {
            showHint("Заказ оформлен", "Спасибо, " + fio.getText().toString() + "! Заказ оформлен.");
        }
    }

    private void showHint(String title, String message) {
        new MaterialAlertDialogBuilder(MainActivity.this)
                .setTitle(title)
                .setMessage(message)
                .setPositiveButton("OK", null)
                .show();
    }
}