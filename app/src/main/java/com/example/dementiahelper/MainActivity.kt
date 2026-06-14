package com.example.dementiahelper

import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.text.SimpleDateFormat
import java.util.*

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Запрос разрешения на уведомления (Android 13+)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            requestPermissions(arrayOf(android.Manifest.permission.POST_NOTIFICATIONS), 1)
        }

        // Показываем сегодняшнюю дату
        val tvDate = findViewById<TextView>(R.id.tvDate)
        val sdf = SimpleDateFormat("EEEE, d MMMM yyyy", Locale("ru"))
        tvDate.text = sdf.format(Date())

        // Навигация
        findViewById<Button>(R.id.btnFamily).setOnClickListener {
            startActivity(Intent(this, FamilyActivity::class.java))
        }
        findViewById<Button>(R.id.btnReminders).setOnClickListener {
            startActivity(Intent(this, RemindersActivity::class.java))
        }
        findViewById<Button>(R.id.btnNow).setOnClickListener {
            startActivity(Intent(this, NowActivity::class.java))
        }
    }
}