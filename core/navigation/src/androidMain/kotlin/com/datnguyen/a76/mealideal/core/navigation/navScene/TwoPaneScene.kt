package com.datnguyen.a76.mealideal.core.navigation.navScene

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.ui.Scene

class TwoPaneScene<T : Any>(
    override val key: Any,
    override val previousEntries: List<NavEntry<T>>,
    val firstEntry: NavEntry<T>,
    val secondEntry: NavEntry<T>
) : Scene<T> {
    override val entries: List<NavEntry<T>> = listOf(firstEntry, secondEntry)

    override val content: @Composable () -> Unit
        get() = {
            Row(modifier = Modifier.fillMaxSize()) {
                // Panel trái: First entry
                Column(modifier = Modifier.weight(0.5f)) {
                    firstEntry.content.invoke(firstEntry.key)
                }

                // Panel phải: Second entry
                Column(modifier = Modifier.weight(0.5f)) {
                    secondEntry.content.invoke(secondEntry.key)
                }
            }
        }

    companion object {
        const val TWO_PANE_KEY = "TwoPane"
        fun twoPane() = mapOf(TWO_PANE_KEY to true) // Metadata helper
    }
}