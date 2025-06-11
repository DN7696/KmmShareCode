package com.datnguyen.a76.mealideal.core.navigation.navScene

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalConfiguration
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.ui.Scene
import androidx.navigation3.ui.SceneStrategy

class TwoPaneSceneStrategy<T : Any> : SceneStrategy<T> {
    @Composable
    override fun calculateScene(
        entries: List<NavEntry<T>>,
        onBack: (Int) -> Unit
    ): Scene<T>? {

        val configuration = LocalConfiguration.current
        val screenWidth = configuration.screenWidthDp

        // Condition 1: Screen width >= 600dp for tablet
        if (screenWidth < 600) {
            return null
        }


        val lastTwoEntries = entries.takeLast(2)

        // Điều kiện 2: Có 2 entries và cả 2 đều support two-pane
        return if (lastTwoEntries.size == 2 &&
            lastTwoEntries.all { it.metadata.containsKey(TwoPaneScene.TWO_PANE_KEY) }) {

            TwoPaneScene(
                key = Pair(lastTwoEntries[0].key, lastTwoEntries[1].key),
                firstEntry = lastTwoEntries[0],
                secondEntry = lastTwoEntries[1],
                previousEntries = entries.dropLast(1) // UX decision: chỉ remove 1 entry khi back
            )
        } else {
            null // Để strategy khác handle
        }
    }
}