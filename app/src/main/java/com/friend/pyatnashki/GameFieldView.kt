package com.friend.pyatnashki

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.util.AttributeSet
import android.view.View

class GameFieldView @JvmOverloads constructor(
    context: Context, attrs: AttributeSet? = null
) : View(context, attrs) {

    private val paint = Paint().apply {
        style = Paint.Style.FILL
        color = Color.LTGRAY
    }

    // Размер клеток
    private val cellSize = 150

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        // Рисуем фон поля
        canvas.drawColor(Color.rgb(50, 50, 100)) // синий фон

        // Рисуем сетку 4x4 (пример для пятнашек)
        val rows = 4
        val cols = 4
        paint.color = Color.LTGRAY
        for (i in 0 until rows) {
            for (j in 0 until cols) {
                val left = j * cellSize + 50
                val top = i * cellSize + 50
                val right = left + cellSize
                val bottom = top + cellSize
                canvas.drawRect(left.toFloat(), top.toFloat(),
                    right.toFloat(), bottom.toFloat(), paint)
            }
        }
    }
}
