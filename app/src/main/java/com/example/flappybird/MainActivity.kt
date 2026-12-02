package com.example.flappybird

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Иммерсивный режим
        window.decorView.systemUiVisibility =
            View.SYSTEM_UI_FLAG_FULLSCREEN or
                    View.SYSTEM_UI_FLAG_HIDE_NAVIGATION or
                    View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY

        findViewById<Button>(R.id.btnPlay).apply {
            contentDescription = "btn_play"
            setOnClickListener {
                startActivity(Intent(this@MainActivity, GameActivity::class.java))
            }
        }
        findViewById<Button>(R.id.btnSkins).apply {
            contentDescription = "btn_skins"
            setOnClickListener {
                startActivity(Intent(this@MainActivity, SkinsActivity::class.java))
            }
        }
        findViewById<Button>(R.id.btnSettings).apply {
            contentDescription = "btn_settings"
            setOnClickListener {
                startActivity(Intent(this@MainActivity, SettingsActivity::class.java))
            }
        }
    }
}