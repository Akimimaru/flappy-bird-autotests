package com.example.flappybird

import android.graphics.Color
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

// Экран выбора скина птички
class SkinsActivity : AppCompatActivity() {

    // Мини-модель одного скина: имя + цвета
    private data class Skin(val name: String, val bodyColor: Int, val beakColor: Int)

    // Список всех доступных скинов
    private val skins = listOf(
        Skin("Классика", Color.YELLOW, Color.rgb(255, 140, 0)),
        Skin("Неон", Color.rgb(0, 255, 128), Color.rgb(255, 0, 128)),
        Skin("Огонь", Color.rgb(255, 80, 0), Color.rgb(255, 220, 0)),
        Skin("Лёд", Color.rgb(180, 230, 255), Color.rgb(0, 150, 255)),
        Skin("Тень", Color.rgb(80, 80, 80), Color.rgb(200, 0, 0))
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Читаем сохранённый выбор птички (по умолчанию 0 — Классика)
        val prefs = getSharedPreferences("flappy_prefs", MODE_PRIVATE)
        val currentSkin = prefs.getInt("skin_index", 0)

        // Корневой контейнер экрана (всё рисуем кодом, без XML)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setBackgroundColor(Color.rgb(78, 192, 202))
            setPadding(32, 32, 32, 32)
        }

        // Заголовок
        val title = TextView(this).apply {
            text = "ВЫБЕРИ ПТИЧКУ"
            // === ДОБАВЛЕНО ДЛЯ АВТОТЕСТОВ ===
            // Якорь, по которому тест найдёт заголовок
            contentDescription = "skins_title"
            // === КОНЕЦ ДОБАВЛЕННОГО ===
            setTextColor(Color.WHITE)
            textSize = 28f
            gravity = Gravity.CENTER
            setShadowLayer(6f, 3f, 3f, Color.BLACK)
            setPadding(0, 0, 0, 48)
        }
        root.addView(title)

        // Кнопки всех скинов
        skins.forEachIndexed { index, skin ->
            val btn = Button(this).apply {
                // Текст + галочка, если этот скин сейчас выбран
                text = skin.name + if (index == currentSkin) " ✓" else ""

                // === ДОБАВЛЕНО ДЛЯ АВТОТЕСТОВ ===
                // Уникальный якорь: skin_0, skin_1, skin_2, skin_3, skin_4
                // Тест будет кликать по contentDescription, а не по тексту
                contentDescription = "skin_$index"
                // === КОНЕЦ ДОБАВЛЕННОГО ===

                textSize = 20f
                setTextColor(if (index == currentSkin) Color.YELLOW else Color.WHITE)
                setBackgroundColor(skin.bodyColor)
                layoutParams = LinearLayout.LayoutParams(500, 150).apply {
                    setMargins(0, 16, 0, 16)
                }

                // По нажатию сохраняем индекс скина и перезапускаем экран
                setOnClickListener {
                    prefs.edit().putInt("skin_index", index).apply()
                    recreate() // чтобы галочка перерисовалась
                }
            }
            root.addView(btn)
        }

        // Кнопка «Назад»
        val back = Button(this).apply {
            text = "НАЗАД"

            // === ДОБАВЛЕНО ДЛЯ АВТОТЕСТОВ ===
            // Якорь для кнопки «Назад»
            contentDescription = "btn_back"
            // === КОНЕЦ ДОБАВЛЕННОГО ===

            textSize = 20f
            layoutParams = LinearLayout.LayoutParams(500, 150).apply {
                setMargins(0, 48, 0, 0)
            }
            setOnClickListener { finish() } // закрыть этот экран
        }
        root.addView(back)

        // Показать собранный экран
        setContentView(root)
    }
}