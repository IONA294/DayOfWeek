package com.example.dayofweek

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etDayNumber = findViewById<EditText>(R.id.etDayNumber)
        val tvResult = findViewById<TextView>(R.id.tvResult)
        val btnOk = findViewById<Button>(R.id.btnOk)

        btnOk.setOnClickListener {
            val inputText = etDayNumber.text.toString()

            // Проверка: поле не должно быть пустым
            if (inputText.isEmpty()) {
                Toast.makeText(this, "Введите номер дня!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val dayNumber = inputText.toInt()

            val dayName = when (dayNumber) {
                1 -> "Понедельник"
                2 -> "Вторник"
                3 -> "Среда"
                4 -> "Четверг"
                5 -> "Пятница"
                6 -> "Суббота"
                7 -> "Воскресенье"
                else -> "Неверный номер! Введите число от 1 до 7."
            }

            tvResult.text = dayName
        }
    }
}