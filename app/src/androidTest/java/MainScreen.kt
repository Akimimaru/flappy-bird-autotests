package com.example.flappybird

import androidx.test.uiautomator.By
import androidx.test.uiautomator.UiDevice
import androidx.test.uiautomator.Until
import org.junit.Assert

class MainScreen(private val uiDevice: UiDevice) {

    private val packageId = "com.example.flappybird"

    private fun findRes(id: String, timeoutMs: Long = 15_000) =
        uiDevice.wait(Until.findObject(By.res("$packageId:id/$id")), timeoutMs)

    fun clickSkins() {
        findRes("btnSkins")
            ?.click()
            ?: throw AssertionError("Кнопка Птички (btnSkins) не найдена")
    }

    fun clickPlay() {
        findRes("btnPlay")
            ?.click()
            ?: throw AssertionError("Кнопка Играть (btnPlay) не найдена")
    }
    fun clickSettings() {
        findRes("btnSettings")
            ?.click()
            ?: throw AssertionError("Кнопка Настройки (btnSettings) не найдена")
    }

    /** Проверка: мы на главном меню */
    fun assertIsOpened() {
        val play = findRes("btnPlay")
        Assert.assertNotNull("Главное меню не открыто: нет btnPlay", play)
    }

    /** Проверка: меню пропало (игра ушла на GameActivity) */
    fun assertIsClosed(timeoutMs: Long = 2_000) {
        val play = findRes("btnPlay", timeoutMs)
        Assert.assertNull("Меню всё ещё на экране: btnPlay видна", play)
    }
}

