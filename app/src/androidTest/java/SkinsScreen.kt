package com.example.flappybird

import androidx.test.uiautomator.By
import androidx.test.uiautomator.UiDevice
import androidx.test.uiautomator.Until
import org.junit.Assert

class SkinsScreen(private val uiDevice: UiDevice) {

    private fun findDesc(desc: String, timeoutMs: Long = 5_000) =
        uiDevice.wait(Until.findObject(By.desc(desc)), timeoutMs)

    fun selectSkin(index: Int) {
        findDesc("skin_$index")
            ?.click()
            ?: throw AssertionError("Скин skin_$index не найден")
    }

    fun clickBack() {
        findDesc("btn_back")
            ?.click()
            ?: throw AssertionError("Кнопка Назад (btn_back) не найдена")
    }

    /** Проверка: открыт экран скинов */
    fun assertIsOpened() {
        val back = findDesc("btn_back")
        Assert.assertNotNull("Экран скинов не открыт: нет btn_back", back)
    }
}

