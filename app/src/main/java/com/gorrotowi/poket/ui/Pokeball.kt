package com.gorrotowi.poket.ui

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun Pokeball(modifier: Modifier = Modifier, isLoader: Boolean = false) {

    val infiniteTransition = rememberInfiniteTransition()
    val rotationAngle by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 3000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        )
    )

    Canvas(
        modifier = Modifier
            .padding(2.dp)
            .graphicsLayer {
                if (isLoader) {
                    rotationZ = rotationAngle
                }
            }
            .then(modifier)
    ) {
        val radius = size.minDimension / 2f
        val center = Offset(size.width / 2f, size.height / 2f)

        // External circle (black outline)
        drawCircle(
            color = Color.Black,
            radius = radius, // Adjust size as needed
            center = center,
            style = Stroke(width = 10f) // Adjust thickness as needed
        )

        // Top half (red)
        drawArc(
            color = Color.Red,
            startAngle = 180f,
            sweepAngle = 180f,
            useCenter = true,
            topLeft = Offset(center.x - radius, center.y - radius),
            size = Size(radius * 2, radius * 2)
        )

        // Bottom half (white)
        drawArc(
            color = Color.White,
            startAngle = 0f,
            sweepAngle = 180f,
            useCenter = true,
            topLeft = Offset(center.x - radius, center.y - radius),
            size = Size(radius * 2, radius * 2)
        )

        // Middle line (black)
        drawLine(
            color = Color.Black,
            start = Offset(center.x - radius, center.y),
            end = Offset(center.x + radius, center.y),
            strokeWidth = 10f // Adjust thickness as needed
        )

        // Inner circle (black outline)
        drawCircle(
            color = Color.Black,
            radius = radius * 0.2f, // Adjust size as needed
            center = center,
            style = Stroke(width = 10f) // Adjust thickness as needed
        )

        // Inner circle (white fill)
        drawCircle(
            color = Color.White,
            radius = radius * 0.2f, // Adjust size as needed
            center = center
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PokeballPreview() {
    Column(
        modifier = Modifier
            .windowInsetsPadding(WindowInsets.safeDrawing),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Pokeball(modifier = Modifier.size(45.dp))
        Pokeball(modifier = Modifier.size(45.dp), true)
    }
}