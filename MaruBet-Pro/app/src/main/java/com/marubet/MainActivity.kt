package com.marubet

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.foundation.layout.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaruBetApp()
        }
    }
}

@Composable
fun MaruBetApp() {

    var prob by remember { mutableStateOf("") }
    var odds by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(16.dp)) {

        Text("🔥 MaruBet PRO", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = prob,
            onValueChange = { prob = it },
            label = { Text("Probabilitate %") }
        )

        OutlinedTextField(
            value = odds,
            onValueChange = { odds = it },
            label = { Text("Cota") }
        )

        Spacer(modifier = Modifier.height(10.dp))

        Button(onClick = {
            val p = prob.toDoubleOrNull()?.div(100)
            val o = odds.toDoubleOrNull()

            if (p != null && o != null) {
                val value = ValueEngine.calculateValue(p, o)

                result = if (ValueEngine.isValueBet(value)) {
                    "✅ VALUE BET: $value"
                } else {
                    "❌ No value: $value"
                }
            } else {
                result = "Date invalide"
            }
        }) {
            Text("Calculează")
        }

        Spacer(modifier = Modifier.height(10.dp))

        Text(result)
    }
}