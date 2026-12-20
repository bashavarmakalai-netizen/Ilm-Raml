package com.example.raml

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

val ink = Color(0xFF3B2A10)
val paper = Color(0xCCFFF6E0)

@Composable
fun FigureCard(title: String, f: Figure) {
    val info = FIGURES.getValue(f.id)
    Card(Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = paper)) {
        Row(Modifier.padding(12.dp)) {
            SandFigure(f)
            Spacer(Modifier.width(12.dp))
            Column {
                Text(title, fontWeight = FontWeight.Bold, color = ink)
                Text(info.name + " (" + info.nature + ")", color = ink)
                Text(info.meaning, style = MaterialTheme.typography.bodySmall, color = ink)
            }
        }
    }
}

@Composable
fun ChartRow(label: String, figs: List<Figure>) {
    Column(Modifier.fillMaxWidth().padding(vertical = 6.dp)) {
        Text(label, fontWeight = FontWeight.Bold, color = ink)
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
            figs.forEach { SandFigure(it) }
        }
    }
}

@Composable
fun ChartBoard(c: Chart) {
    Card(Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = paper)) {
        Column(Modifier.padding(12.dp)) {
            ChartRow("Mothers", c.mothers)
            ChartRow("Daughters", c.daughters)
            ChartRow("Nieces", c.nieces)
            ChartRow("Right Witness, Left Witness, Judge", listOf(c.rightWitness, c.leftWitness, c.judge, c.reconciler))
        }
    }
}
