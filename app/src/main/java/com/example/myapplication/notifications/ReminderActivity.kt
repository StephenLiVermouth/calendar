package com.example.myapplication.notifications

import android.app.NotificationManager
import android.os.Build
import android.os.Bundle
import android.view.WindowManager
import androidx.appcompat.app.AppCompatActivity
import com.example.myapplication.databinding.ActivityReminderBinding

class ReminderActivity : AppCompatActivity() {

    private lateinit var binding: ActivityReminderBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityReminderBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // These flags are required to show the activity over the lock screen
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O_MR1) {
            setShowWhenLocked(true)
            setTurnScreenOn(true)
        } else {
            window.addFlags(
                WindowManager.LayoutParams.FLAG_SHOW_WHEN_LOCKED or
                    WindowManager.LayoutParams.FLAG_TURN_SCREEN_ON
            )
        }

        val title = intent.getStringExtra(ReminderReceiver.EXTRA_TITLE)
        val message = intent.getStringExtra(ReminderReceiver.EXTRA_MESSAGE)
        val eventId = intent.getLongExtra(ReminderReceiver.EXTRA_EVENT_ID, -1L)

        binding.reminderTitle.text = title
        binding.reminderMessage.text = message

        binding.buttonDismiss.setOnClickListener {
            if (eventId != -1L) {
                val manager = getSystemService(NotificationManager::class.java)
                manager.cancel(eventId.toInt())
            }
            finish()
        }
    }
}
