package com.example.flappybird

import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Path
import android.graphics.RectF

class Background {

    private val paint = Paint(Paint.ANTI_ALIAS_FLAG)
    private val cloudPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = Color.WHITE }
    private val windowPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = Color.rgb(255, 230, 100) }
    private val groundPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = Color.rgb(110, 170, 90) } // цвет земли

    fun draw(canvas: Canvas, biomeIndex: Int, w: Int, h: Int, scrollX: Float) {
        val groundY = h * 0.85f // Линия земли на 85% высоты экрана

        when (biomeIndex % 4) {
            0 -> drawVillage(canvas, w, h, groundY, scrollX)
            1 -> drawCity(canvas, w, h, groundY, scrollX)
            2 -> drawRome(canvas, w, h, groundY, scrollX)
            3 -> drawEgypt(canvas, w, h, groundY, scrollX)
        }

        // Земля рисуется поверх всего фона, чтобы птички не висели в воздухе
        canvas.drawRect(0f, groundY, w.toFloat(), h.toFloat(), groundPaint)
    }

    // ---------- Деревня ----------
    private fun drawVillage(canvas: Canvas, w: Int, h: Int, groundY: Float, scrollX: Float) {
        canvas.drawColor(Color.rgb(120, 200, 255))

        // Облака (медленный параллакс)
        cloudPaint.color = Color.WHITE
        val cloudOffset = (scrollX * 0.1f) % (w + 300f)
        for (i in 0..3) {
            val cx = (i * 300f - cloudOffset).mod(w + 300f) - 150f
            drawCloud(canvas, cx, h * 0.15f + i * 30f)
        }

        // Дальние холмы
        paint.color = Color.rgb(80, 160, 90)
        canvas.drawOval(RectF(-200f, groundY - 150f, w * 0.6f, groundY + 100f), paint)
        canvas.drawOval(RectF(w * 0.4f, groundY - 120f, w + 200f, groundY + 100f), paint)

        // Деревья (средний параллакс)
        paint.color = Color.rgb(60, 120, 60)
        val treeOffset = (scrollX * 0.4f) % (w + 300f)
        for (i in 0..3) {
            val tx = (i * 300f - treeOffset).mod(w + 300f) - 150f
            drawTree(canvas, tx, groundY)
        }
    }

    private fun drawCloud(canvas: Canvas, x: Float, y: Float) {
        canvas.drawCircle(x, y, 40f, cloudPaint)
        canvas.drawCircle(x + 50f, y + 10f, 50f, cloudPaint)
        canvas.drawCircle(x + 110f, y, 40f, cloudPaint)
    }

    private fun drawTree(canvas: Canvas, x: Float, groundY: Float) {
        // Ствол
        paint.color = Color.rgb(100, 60, 30)
        canvas.drawRect(x - 10f, groundY - 120f, x + 10f, groundY, paint)
        // Крона
        paint.color = Color.rgb(40, 140, 40)
        canvas.drawCircle(x, groundY - 140f, 60f, paint)
        canvas.drawCircle(x - 40f, groundY - 110f, 45f, paint)
        canvas.drawCircle(x + 40f, groundY - 110f, 45f, paint)
    }

    // ---------- Город ----------
    private fun drawCity(canvas: Canvas, w: Int, h: Int, groundY: Float, scrollX: Float) {
        canvas.drawColor(Color.rgb(160, 180, 210))

        // Задние небоскрёбы
        val offset = (scrollX * 0.2f) % (w + 300f)
        paint.color = Color.rgb(100, 110, 130)
        for (i in 0..3) {
            val bx = (i * 260f - offset).mod(w + 300f) - 150f
            val bh = groundY * (0.4f + (i % 3) * 0.1f)
            canvas.drawRect(bx, groundY - bh, bx + 180f, groundY, paint)
        }

        // Передние небоскрёбы с окнами
        paint.color = Color.rgb(60, 70, 90)
        val frontOffset = (scrollX * 0.5f) % (w + 400f)
        for (i in 0..2) {
            val bx = (i * 400f - frontOffset).mod(w + 500f) - 200f
            val bh = groundY * (0.6f + (i % 2) * 0.15f)
            canvas.drawRect(bx, groundY - bh, bx + 220f, groundY, paint)

            // Окна
            val winSize = 14f
            var wx = bx + 20f
            while (wx < bx + 200f) {
                var wy = groundY - bh + 20f
                while (wy < groundY - 20f) {
                    canvas.drawRect(wx, wy, wx + winSize, wy + winSize, windowPaint)
                    wy += 35f
                }
                wx += 35f
            }
        }
    }

    // ---------- Рим ----------
    private fun drawRome(canvas: Canvas, w: Int, h: Int, groundY: Float, scrollX: Float) {
        canvas.drawColor(Color.rgb(255, 180, 120))

        // Солнце
        paint.color = Color.rgb(255, 230, 130)
        canvas.drawCircle(w * 0.75f, h * 0.25f, 80f, paint)

        // Холмы
        paint.color = Color.rgb(160, 100, 60)
        canvas.drawOval(RectF(-300f, groundY - 100f, w * 0.6f, groundY + 100f), paint)
        canvas.drawOval(RectF(w * 0.3f, groundY - 80f, w + 300f, groundY + 100f), paint)

        // Колонны и арки
        paint.color = Color.rgb(230, 210, 170)
        val offset = (scrollX * 0.4f) % (w + 400f)
        for (i in 0..3) {
            val tx = (i * 400f - offset).mod(w + 400f) - 200f
            drawTemple(canvas, tx, groundY)
        }
    }

    private fun drawTemple(canvas: Canvas, x: Float, groundY: Float) {
        canvas.drawRect(x - 100f, groundY - 20f, x + 100f, groundY, paint)
        for (i in -2..2) {
            canvas.drawRect(x + i * 35f - 8f, groundY - 140f, x + i * 35f + 8f, groundY - 20f, paint)
        }
        val path = Path()
        path.moveTo(x - 120f, groundY - 140f)
        path.lineTo(x, groundY - 220f)
        path.lineTo(x + 120f, groundY - 140f)
        path.close()
        canvas.drawPath(path, paint)
    }

    // ---------- Египет ----------
    private fun drawEgypt(canvas: Canvas, w: Int, h: Int, groundY: Float, scrollX: Float) {
        canvas.drawColor(Color.rgb(255, 210, 140))

        // Солнце
        paint.color = Color.rgb(255, 240, 180)
        canvas.drawCircle(w * 0.3f, h * 0.25f, 90f, paint)

        // Дюны
        paint.color = Color.rgb(230, 190, 120)
        canvas.drawOval(RectF(-300f, groundY - 50f, w * 0.5f, groundY + 100f), paint)
        paint.color = Color.rgb(210, 170, 100)
        canvas.drawOval(RectF(w * 0.4f, groundY - 60f, w + 300f, groundY + 100f), paint)

        // Пирамиды
        paint.color = Color.rgb(200, 160, 90)
        val offset = (scrollX * 0.3f) % (w + 500f)
        for (i in 0..2) {
            val px = (i * 400f - offset).mod(w + 500f) - 250f
            drawPyramid(canvas, px, groundY, 120f + i * 20f)
        }
    }

    private fun drawPyramid(canvas: Canvas, x: Float, baseY: Float, size: Float) {
        val path = Path()
        path.moveTo(x - size, baseY)
        path.lineTo(x, baseY - size * 1.3f)
        path.lineTo(x + size, baseY)
        path.close()
        canvas.drawPath(path, paint)
    }
}