package com.example.dementiahelper

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class NowActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_now)
        supportActionBar?.title = "Расписание дня"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
    }
    override fun onSupportNavigateUp(): Boolean { finish(); return true }
}