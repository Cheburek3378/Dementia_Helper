package com.example.dementiahelper

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class FamilyActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_family)
        supportActionBar?.title = "Мои близкие"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
    }
    override fun onSupportNavigateUp(): Boolean { finish(); return true }
}