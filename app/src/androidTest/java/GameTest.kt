package com.example.flappybird

import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.kaspersky.kaspresso.testcases.api.testcase.TestCase
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class GameTest : TestCase() {

    @get:Rule
    val activityRule = ActivityScenarioRule(MainActivity::class.java)

    @Test
    fun openGameAndReturnToMenu() = run {
        val main = MainScreen(device.uiDevice)
        val game = GameScreen(device.uiDevice)

        step("открываем игру") {
            flakySafely(timeoutMs = 10_000) {
                main.clickPlay()
            }
            flakySafely(timeoutMs = 10_000) {
                game.assertIsOpened()
            }
        }

        step("тапаем по экрану — птичка летит") {
            flakySafely(timeoutMs = 5_000) {
                game.tapMultiple(count = 3, delayMs = 300)
            }
        }

        step("возвращаемся в меню кнопкой Назад") {
            flakySafely(timeoutMs = 5_000) {
                game.pressBack()
            }
            flakySafely(timeoutMs = 10_000) {
                main.assertIsOpened()
            }
        }
    }
}