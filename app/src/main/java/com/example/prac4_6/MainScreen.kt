package com.example.prac4_6

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun MainScreen(
    seconds: String,
    onSecondsChange: (String) -> Unit,
    onStartClick: (String) -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        TextField(
            value = seconds,
            onValueChange = onSecondsChange,
            label = { Text("Введите секунды") }
        )

        Spacer(modifier = Modifier.height(32.dp))

        Button(onClick = { onStartClick(seconds) }) {
            Text("Запустить таймер")
        }
    }
}