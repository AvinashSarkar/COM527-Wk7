package com.example.coroutinesapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.lifecycleScope
import com.example.coroutinesapp.ui.theme.CoroutinesAppTheme
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {

    private var counterJob: Job? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            CoroutinesAppTheme {

                var count by remember { mutableIntStateOf(0) }

                Column(modifier = Modifier.padding(16.dp)) {

                    Button(onClick = {
                        if (counterJob?.isActive == true) return@Button

                        counterJob = lifecycleScope.launch {
                            while (isActive) {
                                delay(1000)
                                count += 1
                            }
                        }
                    }) {
                        Text("Start Counter")
                    }

                    Spacer(Modifier.height(8.dp))

                    Button(onClick = {
                        counterJob?.cancel()
                        counterJob = null
                    }) {
                        Text("Stop Counter")
                    }

                    Spacer(Modifier.height(16.dp))

                    Text(
                        text = "Count: $count",
                        style = MaterialTheme.typography.headlineSmall
                    )
                }
            }
        }
    }
}

