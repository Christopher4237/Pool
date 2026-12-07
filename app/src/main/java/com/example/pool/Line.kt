package com.example.pool

import android.graphics.Point
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.foundation.Canvas
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun Line(
    start: Point,
    end: Point,
    color: Color,
    modifier: Modifier = Modifier
) {
    Canvas(
        modifier = modifier.fillMaxSize()
    ) {
        drawLine(
            color = color,
            start = Offset(start.x.toFloat(), start.y.toFloat()),
            end = Offset(end.x.toFloat(), end.y.toFloat()),
            strokeWidth = 15f
        )
    }
}