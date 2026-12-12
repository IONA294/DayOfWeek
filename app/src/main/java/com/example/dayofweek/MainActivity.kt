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

        // Подключаем элементы интерфейса
        val etDayNumber = findViewById<EditText>(R.id.etDayNumber)
        val tvResult = findViewById<TextView>(R.id.tvResult)
        val btnOk = findViewById<Button>(R.id.btnOk)
    }
}