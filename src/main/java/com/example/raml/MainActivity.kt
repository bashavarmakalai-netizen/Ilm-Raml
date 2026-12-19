 package com.example.raml

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MaterialTheme { SandBackground { RamlApp() } } }
    }
}

private val LINES = listOf("Fire", "Air", "Water", "Earth")

@Composable
fun RamlApp() {
    var question by remember { mutableStateOf("") }
    var chart by remember { mutableStateOf<Chart?>(null) }
    var counts by remember { mutableStateOf(listOf<Int>()) }
    var marks by remember { mutableStateOf(listOf<Offset>()) }
    val step = counts.size

    LazyColumn(
        modifier = Modifier.fillMaxSize().statusBarsPadding().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        item {
            Text("Ilm al-Raml", style = MaterialTheme.typography.headlineMedium,
                color = ink, fontWeight = FontWeight.Bold)
        }
        item {
            OutlinedTextField(
                value = question, onValueChange = { question = it },
                label = { Text("Your question") }, modifier = Modifier.fillMaxWidth()
            )
        }
        if (chart == null) {
            item {
                Text("Mother " + (step / 4 + 1) + ", line " + LINES[step % 4] +
                    " (" + (step + 1) + " of 16). Tap the sand to make marks, any number you like.",
                    color = ink)
            }
            item { SandPad(marks) { marks = marks + it } }
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(onClick = {
                        val next = counts + marks.size
                        marks = emptyList()
                        if (next.size == 16) {
                            val m = List(4) { i -> figureFromCounts(next.subList(i * 4, i * 4 + 4)) }
                            chart = chartFromMothers(m)
                            counts = emptyList()
                        } else {
                            counts = next
                        }
                    }) { Text("Next line (" + marks.size + " marks)") }
                    OutlinedButton(onClick = { marks = emptyList() }) { Text("Clear") }
                }
            }
            item {
                OutlinedButton(onClick = { chart = buildChart() }) { Text("Cast randomly instead") }
            }
        }
        chart?.let { c ->
            item { Text(verdict(c.judge), fontWeight = FontWeight.Bold, color = ink) }
            item { ChartBoard(c) }
            item { FigureCard("Judge (the answer)", c.judge) }
            item { FigureCard("Right Witness", c.rightWitness) }
            item { FigureCard("Left Witness", c.leftWitness) }
            item {
                Text("The 12 Houses", style = MaterialTheme.typography.titleLarge, color = ink)
            }
            itemsIndexed(c.houses) { i, f ->
                FigureCard("House " + (i + 1) + ": " + HOUSES[i], f)
            }
            item {
                Button(onClick = {
                    chart = null
                    counts = emptyList()
                    marks = emptyList()
                }) { Text("Cast again") }
            }
            item {
                Text("For reflection and cultural interest only.",
                    style = MaterialTheme.typography.bodySmall, color = ink)
            }
        }
    }
}
