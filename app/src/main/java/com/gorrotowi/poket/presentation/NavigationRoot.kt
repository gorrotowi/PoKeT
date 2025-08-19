package com.gorrotowi.poket.presentation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSavedStateNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import androidx.navigation3.ui.rememberSceneSetupNavEntryDecorator
import com.gorrotowi.poket.presentation.detail.DetailScreen
import com.gorrotowi.poket.presentation.detail.DetailScreenNav
import com.gorrotowi.poket.presentation.home.HomeScreen
import com.gorrotowi.poket.presentation.home.HomeScreenNav

@Composable
fun NavigationRoot(modifier: Modifier) {
    val backStack = rememberNavBackStack(HomeScreenNav)
    NavDisplay(
        modifier = modifier,
        backStack = backStack,
        entryDecorators = listOf(
            rememberSavedStateNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator(),
            rememberSceneSetupNavEntryDecorator(),
        ),
        entryProvider = { key ->
            when (key) {
                is HomeScreenNav -> {
                    NavEntry(key = key) {
                        HomeScreen() { pokemonId ->
                            backStack.add(DetailScreenNav(pokemonId))
                        }
                    }
                }

                is DetailScreenNav -> {
                    NavEntry(key = key) {
                        DetailScreen(key.id, key.name)
                    }
                }

                else -> throw RuntimeException("Unknown screen")
            }
        }
    )
}