package com.example.flappybird

import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint

class Bird(
    var x: Float,
    var y: Float,
    val radius: Float,
    bodyColor: Int = Color.YELLOW,
    beakColor: Int = Color.rgb(255, 140, 0)
) {
    var velocityY: Float = 0f
        private set

    private val gravity = 0.6f
    private val flapPower = -12f

    private val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = bodyColor }
    private val eyePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = Color.BLACK }
    private val beakPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = beakColor }

    /** Вызывается при тапе — птичка "подпрыгивает". */
    fun flap() {
        velocityY = flapPower
    }

    /** Обновление физики. */
    fun update() {
        velocityY += gravity
        y += velocityY
    }

    /** Сброс при рестарте. */
    fun reset(startX: Float, startY: Float) {
        x = startX
        y = startY
        velocityY = 0f
    }

    /** Отрисовка птички: тело + глаз + клюв. */
    fun draw(canvas: Canvas) {
        canvas.drawCircle(x, y, radius, paint)
        // глаз
        canvas.drawCircle(x + radius * 0.35f, y - radius * 0.3f, radius * 0.18f, eyePaint)
        // клюв
        canvas.drawCircle(x + radius * 0.85f, y, radius * 0.25f, beakPaint)
    }
}