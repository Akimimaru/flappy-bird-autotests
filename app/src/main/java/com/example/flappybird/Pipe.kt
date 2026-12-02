package com.example.flappybird

import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.RectF

class Pipe(
    var x: Float,
    val gapTop: Float,
    val gapBottom: Float,
    val width: Float
) {
    var scored: Boolean = false

    private val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.rgb(115, 190, 46)
    }
    private val borderPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.rgb(80, 140, 30)
        style = Paint.Style.STROKE
        strokeWidth = 4f
    }

    private val topRect get() = RectF(x, 0f, x + width, gapTop)
    private fun bottomRect(screenHeight: Int) = RectF(x, gapBottom, x + width, screenHeight.toFloat())

    fun update(speed: Float) {
        x -= speed
    }

    fun collidesWith(bird: Bird, screenHeight: Int): Boolean {
        val birdRect = RectF(
            bird.x - bird.radius,
            bird.y - bird.radius,
            bird.x + bird.radius,
            bird.y + bird.radius
        )
        return RectF.intersects(birdRect, topRect) ||
                RectF.intersects(birdRect, bottomRect(screenHeight))
    }

    fun draw(canvas: Canvas, screenHeight: Int) {
        canvas.drawRect(topRect, paint)
        canvas.drawRect(topRect, borderPaint)
        canvas.drawRect(bottomRect(screenHeight), paint)
        canvas.drawRect(bottomRect(screenHeight), borderPaint)
    }
}