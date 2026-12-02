package com.example.flappybird

import androidx.test.uiautomator.By
import androidx.test.uiautomator.UiDevice
import androidx.test.uiautomator.Until
import org.junit.Assert

class GameScreen(private val uiDevice: UiDevice) {

    /** Проверка: экран игры открыт (есть GameView) */
    fun assertIsOpened(timeoutMs: Long = 5_000) {
        val view = uiDevice.wait(Until.findObject(By.desc("game_view")), timeoutMs)
        Assert.assertNotNull("Экран игры не открыт: нет game_view", view)
    }

    /** Тапаем по центру экрана (птичка машет крыльями / начинает игру) */
    fun tapCenter() {
        val view = uiDevice.findObject(By.desc("game_view"))
            ?: throw AssertionError("game_view не найден")
        val rect = view.visibleBounds
        uiDevice.click(rect.centerX(), rect.centerY())
    }

    /** Тапаем несколько раз (для прохождения начального экрана и полёта) */
    fun tapMultiple(count: Int = 3, delayMs: Long = 300) {
        repeat(count) {
            tapCenter()
            Thread.sleep(delayMs)
        }
    }

    /** Нажимаем системную кнопку "Назад" */
    fun pressBack() {
        uiDevice.pressBack()
    }
}