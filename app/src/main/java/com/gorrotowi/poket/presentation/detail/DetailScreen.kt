package com.gorrotowi.poket.presentation.detail

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
data class DetailScreenNav(val id: Int? = null, val name: String? = null) : NavKey

@Composable
fun DetailScreen(id: Int? = null, name: String? = null) {

    Text("Detail Screen $id $name")
}