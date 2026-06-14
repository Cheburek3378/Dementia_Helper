package com.example.dementiahelper

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import java.util.Calendar

class RemindersActivity : AppCompatActivity() {

    private val remindersList = mutableListOf<String>()
    private lateinit var adapter: ArrayAdapter<String>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_reminders)
        supportActionBar?.title = "Напоминания"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        // Загружаем сохранённые напоминания
        val prefs = getSharedPreferences("reminders", Context.MODE_PRIVATE)
        val saved = prefs.getStringSet("list", emptySet()) ?: emptySet()
        remindersList.addAll(saved)

        adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, remindersList)
        findViewById<ListView>(R.id.listReminders).adapter = adapter

        // Удаление по долгому нажатию
        findViewById<ListView>(R.id.listReminders).setOnItemLongClickListener { _, _, pos, _ ->
            remindersList.removeAt(pos)
            saveReminders()
            adapter.notifyDataSetChanged()
            Toast.makeText(this, "Напоминание удалено", Toast.LENGTH_SHORT).show()
            true
        }

        findViewById<Button>(R.id.btnAddReminder).setOnClickListener {
            val text = findViewById<EditText>(R.id.etReminderText).text.toString()
            if (text.isBlank()) {
                Toast.makeText(this, "Введите текст напоминания", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val tp = findViewById<TimePicker>(R.id.timePicker)
            val hour = tp.hour
            val minute = tp.minute

            scheduleReminder(text, hour, minute)

            val entry = "%02d:%02d — %s".format(hour, minute, text)
            remindersList.add(entry)
            saveReminders()
            adapter.notifyDataSetChanged()

            Toast.makeText(this, "Напоминание добавлено на $hour:${"%02d".format(minute)}", Toast.LENGTH_LONG).show()
            findViewById<EditText>(R.id.etReminderText).text.clear()
        }
    }

    private fun scheduleReminder(text: String, hour: Int, minute: Int) {
        val alarmManager = getSystemService(Context.ALARM_SERVICE) as AlarmManager
        val intent = Intent(this, ReminderReceiver::class.java).apply {
            putExtra("title", "⏰ Напоминание")
            putExtra("message", text)
        }
        val pi = PendingIntent.getBroadcast(
            this,
            (hour * 60 + minute + text.hashCode()),
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        val cal = Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, hour)
            set(Calendar.MINUTE, minute)
            set(Calendar.SECOND, 0)
            if (timeInMillis <= System.currentTimeMillis()) {
                add(Calendar.DAY_OF_YEAR, 1)
            }
        }
        alarmManager.setRepeating(AlarmManager.RTC_WAKEUP, cal.timeInMillis, AlarmManager.INTERVAL_DAY, pi)
    }

    private fun saveReminders() {
        getSharedPreferences("reminders", Context.MODE_PRIVATE).edit()
            .putStringSet("list", remindersList.toSet()).apply()
    }

    override fun onSupportNavigateUp(): Boolean { finish(); return true }
}