package com.gorrotowi.poket.ui.list

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ProgressIndicatorDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun StatItem(stat: String, statValue: Int) {
    Column(
        modifier = Modifier.size(96.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Box {
            CircularProgressIndicator(
                progress = { statValue / 255f },
                modifier = Modifier
                    .size(48.dp),
                color = ProgressIndicatorDefaults.circularColor,
                trackColor = ProgressIndicatorDefaults.circularDeterminateTrackColor,
                strokeCap = ProgressIndicatorDefaults.CircularDeterminateStrokeCap,
            )
            Text(
                modifier = Modifier
                    .align(Alignment.Center),
                text = statValue.toString(),
                fontWeight = FontWeight.Black,
            )
        }

        Text(
            modifier = Modifier,
            text = stat,
            textAlign = TextAlign.Center,
            fontWeight = FontWeight.Light,
        )
    }
}


@Preview
@Composable
private fun StatItemPreview() {
    StatItem("hp", 45)
    StatItem("attack", 49)
    StatItem("defense", 49)
    StatItem("special-attack", 65)
    StatItem("special-defense", 65)
    StatItem("speed", 45)
}