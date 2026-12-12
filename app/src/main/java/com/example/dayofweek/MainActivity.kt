package com.example.dayofweek

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etDayNumber = findViewById<EditText>(R.id.etDayNumber)
        val tvResult = findViewById<TextView>(R.id.tvResult)
        val btnOk = findViewById<Button>(R.id.btnOk)

        // Обработчик клика на кнопку
        btnOk.setOnClickListener {
            val inputText = etDayNumber.text.toString()
            val dayNumber = inputText.toInt()

            // Оператор when - определяет название дня
            val dayName = when (dayNumber) {
                1 -> "Понедельник"
                2 -> "Вторник"
                3 -> "Среда"
                4 -> "Четверг"
                5 -> "Пятница"
                6 -> "Суббота"
                7 -> "Воскресенье"
                else -> "Неверный номер!"
            }

            tvResult.text = dayName
        }
    }
}