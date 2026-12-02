package com.example.flappybird

import android.os.Bundle
import android.widget.SeekBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class SettingsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        val prefs = getSharedPreferences("flappy_prefs", MODE_PRIVATE)
        val seekDifficulty = findViewById<SeekBar>(R.id.seekDifficulty).apply {
            contentDescription = "seek_difficulty"
        }
        val tvDifficulty = findViewById<TextView>(R.id.tvDifficultyLabel).apply {
            contentDescription = "tv_difficulty"
        }

        // Загружаем текущую сложность (1..3)
        val current = prefs.getInt("difficulty", 2)
        seekDifficulty.progress = current - 1
        updateDifficultyLabel(tvDifficulty, current)

        seekDifficulty.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(sb: SeekBar?, progress: Int, fromUser: Boolean) {
                val diff = progress + 1
                prefs.edit().putInt("difficulty", diff).apply()
                updateDifficultyLabel(tvDifficulty, diff)
            }
            override fun onStartTrackingTouch(sb: SeekBar?) {}
            override fun onStopTrackingTouch(sb: SeekBar?) {}
        })

        findViewById<android.widget.Button>(R.id.btnBack).apply {
            contentDescription = "btn_back_settings"
            setOnClickListener {
                finish()
            }
        }
    }

    private fun updateDifficultyLabel(tv: TextView, level: Int) {
        tv.text = when (level) {
            1 -> "Легко"
            2 -> "Нормально"
            3 -> "Сложно"
            else -> "Нормально"
        }
    }
}