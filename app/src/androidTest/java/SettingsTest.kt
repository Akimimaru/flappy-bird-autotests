package com.example.flappybird

import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.kaspersky.kaspresso.testcases.api.testcase.TestCase
import org.junit.Assert
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class SettingsTest : TestCase() {

    @get:Rule
    val activityRule = ActivityScenarioRule(MainActivity::class.java)

    @Test
    fun openSettingsAndChangeDifficulty() = run {
        val main = MainScreen(device.uiDevice)
        val settings = SettingsScreen(device.uiDevice)

        step("открываем настройки") {
            flakySafely(timeoutMs = 10_000) {
                main.clickSettings()
            }
            flakySafely(timeoutMs = 10_000) {
                settings.assertIsOpened()
            }
        }

        step("ставим максимальную сложность") {
            flakySafely(timeoutMs = 5_000) {
                settings.setMaxDifficulty()
            }
            flakySafely(timeoutMs = 5_000) {
                val label = settings.getDifficultyLabel()
                Assert.assertEquals("Должно быть «Сложно»", "Сложно", label)
            }
        }

        step("возвращаемся назад") {
            flakySafely(timeoutMs = 5_000) {
                settings.clickBack()
            }
            flakySafely(timeoutMs = 10_000) {
                main.assertIsOpened()
            }
        }
    }
}