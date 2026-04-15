package com.example.prac4_6

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.work.Data
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import com.example.prac4_6.ui.theme.Prac4_6Theme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS)
                != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this, arrayOf(Manifest.permission.POST_NOTIFICATIONS), 100)
            }
        }

        enableEdgeToEdge()
        setContent {
            Prac4_6Theme {
                var seconds by remember { mutableStateOf("") }

                MyApp(
                    seconds = seconds,
                    onSecondsChange = { seconds = it },
                    onStartClick = { sec ->
                        if (sec.isNotEmpty()) {
                            startTimer(sec.toIntOrNull() ?: 0)
                        }
                    }
                )
            }
        }
    }

    private fun startTimer(seconds: Int) {
        if (seconds <= 0) return

        val data = Data.Builder()
            .putInt("SECONDS", seconds)
            .build()

        val request = OneTimeWorkRequestBuilder<TimerWorker>()
            .setInputData(data)
            .build()

        WorkManager.getInstance(this).enqueue(request)
    }
}

@Composable
fun MyApp(
    seconds: String,
    onSecondsChange: (String) -> Unit,
    onStartClick: (String) -> Unit
) {
    MainScreen(
        seconds = seconds,
        onSecondsChange = onSecondsChange,
        onStartClick = onStartClick
    )
}