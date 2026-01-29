package com.friend.pyatnashki

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var gameField: GameFieldView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val startButton: Button = findViewById(R.id.startButton)
        gameField = findViewById(R.id.gameField)

        startButton.setOnClickListener {
            // Логируем нажатие
            android.util.Log.i("Pyatnashki", "Start button pressed")

            // Можно вызвать функцию, которая "запускает игру"
            startGame()
        }
    }

    private fun startGame() {
        // Сейчас просто перерисуем поле
        gameField.invalidate()
    }
}
