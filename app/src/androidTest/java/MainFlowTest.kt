package com.example.flappybird
// Пакет теста — как у приложения. Так Android/Studio понимают, к какому app относится тест.

import androidx.test.ext.junit.rules.ActivityScenarioRule
// Rule, который перед тестом запускает указанную Activity, после — закрывает.

import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.uiautomator.By
import androidx.test.uiautomator.Until
// Раннер: говорит JUnit, что это UI-тест на устройстве/эмуляторе, не обычный unit.

import com.kaspersky.kaspresso.testcases.api.testcase.TestCase
import org.junit.Assert
// Базовый класс Kaspresso: даёт run { }, step("..."), логи, скрины и т.д.

import org.junit.Rule
// Аннотация для правил JUnit (у нас — запуск Activity).

import org.junit.Test
// Помечает функцию как тест: её можно запускать зелёной стрелкой / из suite.

import org.junit.runner.RunWith
// Указывает, каким раннером гонять этот класс.


@RunWith(AndroidJUnit4::class)
// Этот класс тестов запускать через AndroidJUnit4 (на эмуляторе).

class MainFlowTest : TestCase() {
// Наш тестовый класс. Наследуемся от TestCase → можно писать run { step { } }.

    @get:Rule
    // JUnit подхватит это поле как правило: что делать до/после каждого теста.
    val activityRule = ActivityScenarioRule(MainActivity::class.java)
    // Перед тестом открыть MainActivity (главное меню).
    // После теста Activity закроется — поэтому «птички открылись и закрылись».

    @Test
    // Ниже — один конкретный тест.
    fun openFlappyBird() = run {
        // Имя теста. run { } — блок Kaspresso: шаги, логи, обработка падений.

        step("кликаем на птичек") {
            flakySafely(timeoutMs = 10_000) {
                device.uiDevice
                    .wait(Until.findObject(By.res("com.example.flappybird:id/btnSkins")), 5_000)
                    ?.click()
                    ?: throw AssertionError("кнопка Птички не найдена")
            }

            // ПРОВЕРКА: открылся экран скинов
            flakySafely(timeoutMs = 10_000) {
                val back = device.uiDevice.wait(Until.findObject(By.desc("btn_back")), 5_000)
                Assert.assertNotNull("Экран скинов не открылся: нет btn_back", back)
            }
        }

        step("выбираем птичку неон") {
            flakySafely(timeoutMs = 5_000) {
                device.uiDevice
                    .wait(Until.findObject(By.desc("skin_1")), 5_000)
                    ?.click()
                    ?: throw AssertionError("скин Неон не найден")
            }
        }

        step("клик назад") {
            flakySafely(timeoutMs = 5_000) {
                device.uiDevice
                    .wait(Until.findObject(By.desc("btn_back")), 5_000)
                    ?.click()
                    ?: throw AssertionError("btn_back не найдена")
            }

            // ПРОВЕРКА: вернулись в меню
            flakySafely(timeoutMs = 10_000) {
                val play = device.uiDevice.wait(
                    Until.findObject(By.res("com.example.flappybird:id/btnPlay")),
                    5_000
                )
                Assert.assertNotNull("Не вернулись в меню: нет btnPlay", play)
            }
        }

        step("тапаем на играть") {
            flakySafely(timeoutMs = 5_000) {
                device.uiDevice
                    .wait(Until.findObject(By.res("com.example.flappybird:id/btnPlay")), 5_000)
                    ?.click()
                    ?: throw AssertionError("кнопка Играть не найдена")
            }

            // ПРОВЕРКА: меню пропало (игра стартовала)
            flakySafely(timeoutMs = 5_000) {
                val stillMenu = device.uiDevice.wait(
                    Until.findObject(By.res("com.example.flappybird:id/btnPlay")),
                    2_000
                )
                Assert.assertNull("Игра не началась: btnPlay всё ещё на экране", stillMenu)
            }
        }
    }
}