package com.example.coroutinesapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.coroutinesapp.ui.theme.CoroutinesAppTheme

class MainActivity : ComponentActivity() {

    private val vm: CounterViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            CoroutinesAppTheme {
                CounterScreen(
                    vm = vm
                )
            }
        }
    }
}

@Composable
fun CounterScreen(vm: CounterViewModel) {
    val count by vm.count.observeAsState(0)

    Column(modifier = Modifier.padding(16.dp)) {

        Button(onClick = { vm.startCounter() }) {
            Text("Start Counter")
        }

        Spacer(Modifier.height(8.dp))

        Button(onClick = { vm.stopCounter() }) {
            Text("Stop Counter")
        }

        Spacer(Modifier.height(16.dp))

        Text(
            text = "Count: $count",
            style = MaterialTheme.typography.headlineSmall
        )
    }
}