package com.saifchandio.findmyphone

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            FindMyPhoneApp()
        }
    }
}

@androidx.compose.runtime.Composable
private fun FindMyPhoneApp() {
    val context = androidx.compose.ui.platform.LocalContext.current
    val alarmController = remember(context) { AlarmController(context.applicationContext) }
    var alarmPlaying by remember { mutableStateOf(false) }

    DisposableEffect(alarmController) {
        onDispose { alarmController.stop() }
    }

    MaterialTheme {
        Surface(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "FindMyPhone",
                    style = MaterialTheme.typography.headlineLarge
                )
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = "Wake phrase: “Where is my phone?”",
                    style = MaterialTheme.typography.bodyLarge
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Alarm test",
                    style = MaterialTheme.typography.titleMedium
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = if (alarmPlaying) "Alarm is playing. Tap Stop alarm to silence it."
                    else "Test the alarm sound before enabling voice detection.",
                    style = MaterialTheme.typography.bodyMedium
                )
                Spacer(modifier = Modifier.height(24.dp))
                Button(
                    onClick = {
                        alarmPlaying = alarmController.start()
                    },
                    enabled = !alarmPlaying
                ) {
                    Text("Test alarm")
                }
                Spacer(modifier = Modifier.height(12.dp))
                Button(
                    onClick = {
                        alarmController.stop()
                        alarmPlaying = false
                    },
                    enabled = alarmPlaying
                ) {
                    Text("Stop alarm")
                }
                Spacer(modifier = Modifier.height(20.dp))
                Text(
                    text = "Voice listening is not implemented yet. No microphone is used by this test.",
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}
