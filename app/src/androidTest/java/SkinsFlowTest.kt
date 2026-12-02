package com.example.flappybird

import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.kaspersky.kaspresso.testcases.api.testcase.TestCase
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class SkinsFlowTest : TestCase() {
    @get:Rule
    val activityRule = ActivityScenarioRule(MainActivity::class.java)

    @Test
    fun openFlappyBird() = run {
        val main = MainScreen(device.uiDevice)
        val skins = SkinsScreen(device.uiDevice)

        step("игра открылась"){
            main.assertIsOpened()
        }
    }
}
