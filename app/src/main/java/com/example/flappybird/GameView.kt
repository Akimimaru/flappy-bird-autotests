package com.example.flappybird

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Typeface
import android.util.AttributeSet
import android.view.MotionEvent
import android.view.View
import kotlin.random.Random

class GameView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null
) : View(context, attrs) {
    private var globalScrollX = 0f // <--- Добавь сюда, рядом с private var screenH = 0
    // ---------- Базовые настройки ----------
    private val pipeWidth = 120f
    private val basePipeGap = 480f        // базовый проём
    private val pipeSpacing = 800f        // расстояние между трубами
    private val basePipeSpeed = 5f

    // Эти переменные будут меняться в зависимости от сложности
    private var currentPipeGap = basePipeGap
    private var currentPipeSpeed = basePipeSpeed

    private var screenW = 0
    private var screenH = 0

    // ---------- Объекты ----------
    private lateinit var bird: Bird
    private val pipes = mutableListOf<Pipe>()
    private val background = Background() // Наш новый класс фона

    // ---------- Состояние ----------
    private var state = GameState.READY
    private var score = 0
    private var bestScore = 0

    // ---------- Paint'ы ----------
    private val scorePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.WHITE
        textSize = 90f
        typeface = Typeface.DEFAULT_BOLD
        textAlign = Paint.Align.CENTER
        setShadowLayer(6f, 3f, 3f, Color.BLACK)
    }
    private val messagePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.WHITE
        textSize = 60f
        textAlign = Paint.Align.CENTER
        setShadowLayer(6f, 3f, 3f, Color.BLACK)
    }
    private val hintPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.WHITE
        textSize = 45f
        textAlign = Paint.Align.CENTER
        setShadowLayer(6f, 2f, 2f, Color.BLACK)
    }

    // ---------- SharedPreferences ----------
    private val prefs = context.getSharedPreferences("flappy_prefs", Context.MODE_PRIVATE)

    init {
        bestScore = prefs.getInt("best_score", 0)
        isFocusable = true
        // === ДОБАВЛЕНО ДЛЯ АВТОТЕСТОВ ===
        contentDescription = "game_view"
        // =================================
        postInvalidateOnAnimation()
    }

    override fun onSizeChanged(w: Int, h: Int, oldw: Int, oldh: Int) {
        super.onSizeChanged(w, h, oldw, oldh)
        screenW = w
        screenH = h
        resetGame()
    }

    /** Полный сброс игры. */
    private fun resetGame() {
        globalScrollX = 0f // <--- Сбрасываем фон при рестарте
        // 1. Загружаем скин
        val skinIndex = prefs.getInt("skin_index", 0)
        val skin = when (skinIndex) {
            1 -> Pair(Color.rgb(0, 255, 128), Color.rgb(255, 0, 128))
            2 -> Pair(Color.rgb(255, 80, 0), Color.rgb(255, 220, 0))
            3 -> Pair(Color.rgb(180, 230, 255), Color.rgb(0, 150, 255))
            4 -> Pair(Color.rgb(80, 80, 80), Color.rgb(200, 0, 0))
            else -> Pair(Color.YELLOW, Color.rgb(255, 140, 0))
        }

        // 2. Загружаем сложность (1-Легко, 2-Норма, 3-Сложно)
        val difficulty = prefs.getInt("difficulty", 2)
        val gapMultiplier = when (difficulty) {
            1 -> 1.2f  // Проём шире
            3 -> 0.8f  // Проём уже
            else -> 1.0f
        }
        val speedMultiplier = when (difficulty) {
            1 -> 0.8f  // Медленнее
            3 -> 1.2f  // Быстрее
            else -> 1.0f
        }
        currentPipeGap = basePipeGap * gapMultiplier
        currentPipeSpeed = basePipeSpeed * speedMultiplier

        // 3. Создаём птичку
        bird = Bird(
            x = screenW * 0.25f,
            y = screenH / 2f,
            radius = 45f,
            bodyColor = skin.first,
            beakColor = skin.second
        )

        // 4. Очищаем игру и начинаем заново
        pipes.clear()
        score = 0
        state = GameState.READY
        spawnInitialPipes()
        invalidate()
    }

    private fun spawnInitialPipes() {
        var startX = screenW + 200f
        repeat(3) {
            spawnPipe(startX)
            startX += pipeSpacing
        }
    }

    private fun spawnPipe(atX: Float) {
        val margin = 250f
        val minGapTop = margin
        val maxGapTop = screenH - margin - currentPipeGap // Используем currentPipeGap
        val gapTop = if (maxGapTop <= minGapTop) minGapTop
        else Random.nextFloat() * (maxGapTop - minGapTop) + minGapTop
        pipes.add(
            Pipe(
                x = atX,
                gapTop = gapTop,
                gapBottom = gapTop + currentPipeGap, // Используем currentPipeGap
                width = pipeWidth
            )
        )
    }

    // ---------- Игровой цикл ----------
    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        // ФОН: вычисляем биом (каждые 10 очков новый фон)
        val biome = score / 10

        // Если игра идёт, увеличиваем глобальное смещение (для плавности)
        if (state == GameState.PLAYING) {
            globalScrollX += currentPipeSpeed
        }

        // Рисуем фон
        background.draw(canvas, biome, screenW, screenH, globalScrollX)

        // Трубы
        for (pipe in pipes) {
            pipe.draw(canvas, screenH)
        }

        // Птичка
        bird.draw(canvas)

        // HUD (Счёт)
        if (state == GameState.PLAYING || state == GameState.GAME_OVER) {
            canvas.drawText("$score", screenW / 2f, 150f, scorePaint)
        }

        // Тексты состояний (Ready / Game Over)
        when (state) {
            GameState.READY -> {
                canvas.drawText("FLAPPY BIRD", screenW / 2f, screenH / 3f, messagePaint)
                canvas.drawText("Нажми, чтобы начать", screenW / 2f, screenH / 3f + 90f, hintPaint)
            }
            GameState.GAME_OVER -> {
                canvas.drawText("GAME OVER", screenW / 2f, screenH / 3f, messagePaint)
                canvas.drawText("Счёт: $score", screenW / 2f, screenH / 3f + 90f, hintPaint)
                canvas.drawText("Рекорд: $bestScore", screenW / 2f, screenH / 3f + 150f, hintPaint)
                canvas.drawText("Нажми, чтобы играть снова", screenW / 2f, screenH / 3f + 240f, hintPaint)
            }
            GameState.PLAYING -> Unit
        }

        // Физика (движение труб и птички)
        if (state == GameState.PLAYING) {
            updatePlaying()
        }

        // Просим следующий кадр
        postInvalidateOnAnimation()
        when (state) {
            GameState.READY -> {
                canvas.drawText("FLAPPY BIRD", screenW / 2f, screenH / 3f, messagePaint)
                canvas.drawText("Нажми, чтобы начать", screenW / 2f, screenH / 3f + 90f, hintPaint)
            }
            GameState.GAME_OVER -> {
                canvas.drawText("GAME OVER", screenW / 2f, screenH / 3f, messagePaint)
                canvas.drawText("Счёт: $score", screenW / 2f, screenH / 3f + 90f, hintPaint)
                canvas.drawText("Рекорд: $bestScore", screenW / 2f, screenH / 3f + 150f, hintPaint)
                canvas.drawText("Нажми, чтобы играть снова", screenW / 2f, screenH / 3f + 240f, hintPaint)
            }
            GameState.PLAYING -> Unit
        }

        // Физика
        if (state == GameState.PLAYING) {
            updatePlaying()
        }

        postInvalidateOnAnimation()
    }

    private fun updatePlaying() {
        bird.update()

        // Столкновение с землёй/потолком
        if (bird.y + bird.radius >= screenH || bird.y - bird.radius <= 0f) {
            gameOver()
            return
        }

        // Двигаем трубы (используем currentPipeSpeed)
        for (pipe in pipes) {
            pipe.update(currentPipeSpeed)
        }

        pipes.removeAll { it.x + it.width < 0f }

        val lastX = pipes.lastOrNull()?.x ?: -pipeSpacing
        if (lastX < screenW - pipeSpacing) {
            spawnPipe(screenW.toFloat())
        }

        // Проверка столкновений
        for (pipe in pipes) {
            if (pipe.collidesWith(bird, screenH)) {
                gameOver()
                return
            }
        }

        // Счёт
        for (pipe in pipes) {
            if (!pipe.scored && pipe.x + pipe.width < bird.x) {
                pipe.scored = true
                score++
            }
        }
    }

    private fun gameOver() {
        state = GameState.GAME_OVER
        if (score > bestScore) {
            bestScore = score
            prefs.edit().putInt("best_score", bestScore).apply()
        }
    }

    // ---------- Управление ----------
    override fun onTouchEvent(event: MotionEvent?): Boolean {
        if (event?.action == MotionEvent.ACTION_DOWN) {
            when (state) {
                GameState.READY -> {
                    state = GameState.PLAYING
                    bird.flap()
                }
                GameState.PLAYING -> bird.flap()
                GameState.GAME_OVER -> resetGame()
            }
            return true
        }
        return super.onTouchEvent(event)
    }
}