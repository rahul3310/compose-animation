package com.compose.animations.valueBasedAnimation

import android.R
import androidx.compose.animation.animateColor
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateDp
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.core.updateTransition
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.compose.animations.ComposeScaffold

@Composable
fun MultipleStateAnimation(onBackPress: () -> Unit) {
    var enable by remember { mutableStateOf(BoxState.Expanded) }
    val transitionState = updateTransitionState(enable)
    ComposeScaffold(
        title = "Multi State Animation",
        onBackPress = onBackPress
    ) {
        Box(
            modifier = Modifier
                .padding(it)
                .size(200.dp)
                .graphicsLayer(alpha = transitionState.alpha)
                .background(transitionState.color, RoundedCornerShape(transitionState.borderStroke))
                .clickable {
                    enable = when (enable) {
                        BoxState.Collapsed -> BoxState.Expanded
                        BoxState.Expanded -> BoxState.Collapsed
                    }
                }
        )
    }
}

private class TransitionState(
    color: State<Color>,
    borderStroke: State<Dp>,
    alpha: State<Float>
) {
    val color by color
    val borderStroke by borderStroke
    val alpha by alpha
}

private enum class BoxState {
    Collapsed, Expanded
}

@Composable
private fun updateTransitionState(boxState: BoxState): TransitionState {
    val transition = updateTransition(boxState, label = "box state")
    val color = transition.animateColor(
        label = "Color",
        transitionSpec = { tween(durationMillis = 600, easing = FastOutSlowInEasing) }) { state ->
        when (state) {
            BoxState.Collapsed -> Color.Red
            BoxState.Expanded -> Color.Cyan
        }
    }
    val borderStroke = transition.animateDp(
        label = "borderStroke",
        transitionSpec = { tween(durationMillis = 600, easing = FastOutSlowInEasing) }) { state ->
        when (state) {
            BoxState.Collapsed -> 32.dp
            BoxState.Expanded -> 8.dp
        }
    }
    val alpha = transition.animateFloat(label = "alpha") { state ->
        when (state) {
            BoxState.Collapsed -> 1f
            BoxState.Expanded -> 0.5f
        }
    }

    return remember(transition) { TransitionState(color, borderStroke, alpha) }
}