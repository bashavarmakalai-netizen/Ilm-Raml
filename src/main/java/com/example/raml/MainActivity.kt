 package com.example.raml

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MaterialTheme { RamlApp() } }
    }
}

@Composable
fun FigureCard(title: String, f: Figure) {
    val info = FIGURES.getValue(f.id)
    Card(Modifier.fillMaxWidth()) {
        Row(Modifier.padding(12.dp)) {
            Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.width(48.dp)) {
                f.dots.forEach { Text(if (it == 1) "●" else "●  ●", fontSize = 16.sp) }
            }
            Spacer(Modifier.width(12.dp))
            Column {
                Text(title, fontWeight = FontWeight.Bold)
                Text(info.name + " (" + info.nature + ")")
                Text(info.meaning, style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}

@Composable
fun RamlApp() {
    var question by remember { mutableStateOf("") }
    var chart by remember { mutableStateOf<Chart?>(null) }
    Surface(Modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier.statusBarsPadding().padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            item { Text("Ilm al-Raml", style = MaterialTheme.typography.headlineMedium) }
            item {
                OutlinedTextField(
                    value = question, onValueChange = { question = it },
                    label = { Text("Your question") }, modifier = Modifier.fillMaxWidth()
                )
            }
            item { Button(onClick = { chart = buildChart() }) { Text("Cast the sand") } }
            chart?.let { c ->
                item { Text(verdict(c.judge), fontWeight = FontWeight.Bold) }
                item { FigureCard("Judge (the answer)", c.judge) }
                item { FigureCard("Right Witness", c.rightWitness) }
                item { FigureCard("Left Witness", c.leftWitness) }
                item { Text("The 12 Houses", style = MaterialTheme.typography.titleLarge) }
                itemsIndexed(c.houses) { i, f ->
                    FigureCard("House " + (i + 1) + ": " + HOUSES[i], f)
                }
                item {
                    Text(
                        "For reflection and cultural interest only.",
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
        }
    }
}
