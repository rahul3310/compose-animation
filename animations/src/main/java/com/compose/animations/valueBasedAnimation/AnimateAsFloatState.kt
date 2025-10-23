package com.compose.animations.valueBasedAnimation

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.dp
import com.compose.animations.ComposeScaffold

@Composable
fun AnimateAsFloatState(
    onBackPress : ()-> Unit
) {

    var enable by remember { mutableStateOf(true) }
    val animateAlpha = animateFloatAsState(if (enable) 1.0f else 0.5f, label = "alpha")
    ComposeScaffold(
        title = "Animate As Float",
        onBackPress = onBackPress
    ) {
        Box(
            modifier = Modifier
                .padding(it)
                .size(200.dp)
                .graphicsLayer(alpha = animateAlpha.value)
                .background(Color.Red)
                .clickable {
                    enable = !enable
                }
        )
    }
}