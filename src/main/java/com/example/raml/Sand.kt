package com.example.raml

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
import kotlin.random.Random

private data class Grain(val x: Float, val y: Float, val r: Float, val dark: Boolean)

fun DrawScope.sandDot(c: Offset, r: Float) {
    drawCircle(Color(0x66FFFFFF), r, Offset(c.x + r * 0.25f, c.y + r * 0.25f))
    drawCircle(Color(0xFF7A5524), r, c)
    drawCircle(Color(0xFF4E3416), r * 0.6f, Offset(c.x - r * 0.1f, c.y - r * 0.1f))
}

@Composable
fun SandFigure(f: Figure, modifier: Modifier = Modifier.size(56.dp, 64.dp)) {
    Canvas(modifier) {
        val r = minOf(size.width, size.height) * 0.11f
        f.dots.forEachIndexed { i, n ->
            val y = size.height * (i + 0.5f) / 4f
            if (n == 1) {
                sandDot(Offset(size.width / 2f, y), r)
            } else {
                sandDot(Offset(size.width * 0.3f, y), r)
                sandDot(Offset(size.width * 0.7f, y), r)
            }
        }
    }
}

@Composable
fun SandBackground(content: @Composable () -> Unit) {
    val grains = remember {
        val rnd = Random(7)
        List(900) { Grain(rnd.nextFloat(), rnd.nextFloat(), 0.6f + rnd.nextFloat() * 1.4f, rnd.nextBoolean()) }
    }
    Box(
        Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(Color(0xFFEBD7A8), Color(0xFFD9BB7D), Color(0xFFC8A263))))
            .drawBehind {
                grains.forEach { g ->
                    drawCircle(
                        if (g.dark) Color(0x33704A18) else Color(0x44FFFFFF),
                        g.r * density,
                        Offset(g.x * size.width, g.y * size.height)
                    )
                }
            }
    ) { content() }
}

@Composable
fun SandPad(marks: List<Offset>, onMark: (Offset) -> Unit) {
    Box(
        Modifier
            .fillMaxWidth()
            .height(200.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(Color(0x22704A18))
            .pointerInput(Unit) { detectTapGestures { onMark(it) } }
    ) {
        Canvas(Modifier.fillMaxSize()) {
            marks.forEach { sandDot(it, 7.dp.toPx()) }
        }
    }
}
