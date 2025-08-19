package com.gorrotowi.poket.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.graphics.toColorInt

@Composable
fun TypeChip(type: String, size: Int = 24) {
    val color = getTypeColor(type).toColorInt()
    Box(
        modifier = Modifier
            .background(Color(color), RoundedCornerShape(12.dp))
            .padding(start = 8.dp, end = 8.dp)
    ) {
        Text(
            type,
            modifier = Modifier,
            color = Color.White,
            fontSize = size.sp,
            fontWeight = FontWeight.Light
        )
    }
}

@Preview
@Composable
private fun TypeChipPreview() {
    val color = "grass"
    TypeChip(type = color)
}