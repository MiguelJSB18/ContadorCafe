package com.example.contadorcafe

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Surface(
                modifier = Modifier.fillMaxSize(),
                color = MaterialTheme.colorScheme.background
            ) {
                CoffeeCounterScreen()
            }
        }
    }
}

@Composable
fun CoffeeCounterScreen() {
    var count by remember { mutableIntStateOf(0) }

    CoffeeContent(
        count = count,
        onIncrement = { count++ },
        onReset = { count = 0 }
    )
}

@Composable
fun CoffeeContent(
    count: Int,
    onIncrement: () -> Unit,
    onReset: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Tazas de café: $count", fontSize = 24.sp)

        Spacer(modifier = Modifier.height(16.dp))

        Row {
            Button(onClick = onIncrement) {
                Text("Añadir taza")
            }
            Spacer(modifier = Modifier.width(8.dp))
            Button(onClick = onReset) {
                Text("Reiniciar")
            }
        }

        if (count > 10) {
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "¡Demasiada cafeína!",
                color = Color.Red,
                fontSize = 33.sp
            )
        }
    }
}