package com.gorrotowi.poket.ui.list

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.graphics.toColorInt
import coil3.compose.SubcomposeAsyncImage
import coil3.compose.SubcomposeAsyncImageContent
import com.gorrotowi.poket.domain.model.PokeItem
import com.gorrotowi.poket.ui.getTypeColor

@Composable
fun PokemonItem(pokeItem: PokeItem, onPokemonClick: (id: Int) -> Unit) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .border(2.dp, Color.Black, RoundedCornerShape(12.dp))
            .clickable { onPokemonClick(pokeItem.pokeIndex) }
            .padding(8.dp)
    ) {
        Box(
            modifier = Modifier
                .size(48.dp),
            contentAlignment = Alignment.Center
        ) {
            SubcomposeAsyncImage(
                model = pokeItem.urlSprite,
                contentDescription = "",
                loading = {
                    CircularProgressIndicator()
                },
                success = {
                    SubcomposeAsyncImageContent()
                },
                error = {
                    Text(text = "Error loading image")
                },
                contentScale = ContentScale.Fit
            )
        }

        Column {
            Row {
                Text(
                    modifier = Modifier
                        .weight(4f),
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    text = pokeItem.name
                )
                Box(
                    modifier = Modifier
                        .weight(1f),
                    contentAlignment = Alignment.CenterEnd
                ) {
                    Text(
                        modifier = Modifier
                            .background(Color.White, RoundedCornerShape(12.dp))
                            .padding(top = 4.dp, bottom = 4.dp, start = 8.dp, end = 8.dp),
                        textAlign = TextAlign.End,
                        text = "#${pokeItem.pokeIndex}"
                    )
                }
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement
                    .spacedBy(4.dp, Alignment.End)
            ) {
                for (type in pokeItem.types) {
                    TypeChip(type)
                }
            }
        }

    }

}

@Composable
private fun TypeChip(type: String) {
    val color = getTypeColor(type).toColorInt()
    Box(
        modifier = Modifier
            .background(Color(color), RoundedCornerShape(12.dp))
            .padding(start = 6.dp, end = 6.dp)
    ) {
        Text(
            type,
            modifier = Modifier,
            color = Color.White,
            fontSize = 10.sp,
            fontWeight = FontWeight.Light
        )
    }
}


@Preview
@Composable
private fun PokemonItemPreview() {
    val pokeItem = PokeItem(
        1,
        "Bulbasaur",
        "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/1.png",
        listOf("grass", "poison")
    )
    PokemonItem(pokeItem = pokeItem, onPokemonClick = {
        println("Click")
    })
}

@Preview
@Composable
private fun TypeChipPreview() {
    val color = "grass"
    TypeChip(type = color)
}