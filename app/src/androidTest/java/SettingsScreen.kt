package com.example.flappybird

import androidx.test.uiautomator.By
import androidx.test.uiautomator.UiDevice
import androidx.test.uiautomator.UiObject2
import androidx.test.uiautomator.Until
import org.junit.Assert

class SettingsScreen(private val uiDevice: UiDevice) {

    private fun findDesc(desc: String, timeoutMs: Long = 5_000): UiObject2? =
        uiDevice.wait(Until.findObject(By.desc(desc)), timeoutMs)

    /** Проверка: экран настроек открыт */
    fun assertIsOpened() {
        val back = findDesc("btn_back_settings")
        Assert.assertNotNull("Экран настроек не открыт: нет btn_back_settings", back)
    }

    /** Передвигаем ползунок сложности вправо (максимум — «Сложно») */
    fun setMaxDifficulty() {
        val seekBar = findDesc("seek_difficulty")
            ?: throw AssertionError("SeekBar (seek_difficulty) не найден")
        val rect = seekBar.visibleBounds
        // Кликаем в правый край ползунка, чтобы выставить максимум
        uiDevice.click(rect.right - 10, rect.centerY())
    }

    /** Читаем текст текущей сложности */
    fun getDifficultyLabel(): String {
        val tv = findDesc("tv_difficulty")
            ?: throw AssertionError("TextView (tv_difficulty) не найден")
        return tv.text ?: ""
    }

    /** Нажимаем «Назад» */
    fun clickBack() {
        findDesc("btn_back_settings")
            ?.click()
            ?: throw AssertionError("btn_back_settings не найдена")
    }
}