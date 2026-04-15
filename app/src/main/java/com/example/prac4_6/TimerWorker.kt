package com.example.prac4_6

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import android.util.Log
import androidx.core.app.NotificationCompat
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import kotlinx.coroutines.delay

class TimerWorker(
    context: Context,
    params: WorkerParameters
) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {
        val seconds = inputData.getInt("SECONDS", 0)
        delay(seconds * 1000L)
        showNotification(seconds)
        Log.d("rrr","completed")
        return Result.success()
    }

    private fun showNotification(seconds:Int) {
        val manager = applicationContext.getSystemService(NotificationManager::class.java)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                "timer",
                "Таймер",
                NotificationManager.IMPORTANCE_HIGH
            )
            manager.createNotificationChannel(channel)
        }
        val notification = NotificationCompat.Builder(applicationContext, "timer")
            .setContentText("время вышло: $seconds сек")
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .build()
        manager.notify(1, notification)
    }
}