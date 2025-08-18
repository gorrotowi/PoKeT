package com.gorrotowi.poket

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContent
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.core.graphics.toColorInt
import com.gorrotowi.poket.domain.model.PokeItem
import com.gorrotowi.poket.ui.list.PokemonItem
import com.gorrotowi.poket.ui.theme.PoKeTTheme


val pokeItems = (1..20).map { index ->
    PokeItem(
        1,
        "Bulbasaur",
        "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/$index.png",
        listOf("grass", "poison")
    )
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            PoKeTTheme {
                Scaffold(
                    modifier =
                        Modifier
                            .fillMaxSize()
                            .windowInsetsPadding(WindowInsets.safeContent),
                    content = { padding ->
                        Column(
                            modifier = Modifier
                                .padding(padding)
                        ) {
                            LazyColumn(
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                items(pokeItems.size) { index ->
                                    PokemonItem(pokeItem = pokeItems[index], onPokemonClick = {
                                        println("Click $index ")
                                    })
                                }
                            }
                        }

                    }
                )
            }
        }
    }
}
