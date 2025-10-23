package com.compose.animations.animationVisibiliy

import androidx.compose.animation.animateColor
import androidx.compose.animation.core.InfiniteRepeatableSpec
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateIntOffsetAsState
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.layout
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.compose.animations.ComposeScaffold

@Composable
fun FadeSlideManual(onBackPress :()-> Unit) {
    val infiniteTransition = rememberInfiniteTransition(label = "infinite transition")
    val scale by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 8f,
        animationSpec = InfiniteRepeatableSpec(
            tween(2500, easing = LinearEasing),
            RepeatMode.Reverse
        )
    )
    var visible by remember { mutableStateOf(true) }

    val offset by animateIntOffsetAsState(
        targetValue = if (visible) IntOffset(0, 0) else IntOffset(200, 200),
        animationSpec = tween(durationMillis = 2500, easing = LinearEasing)
    )

    val animateColor by infiniteTransition.animateColor(
        initialValue = MaterialTheme.colorScheme.primary,
        targetValue = MaterialTheme.colorScheme.error,
        animationSpec = InfiniteRepeatableSpec(tween(200), RepeatMode.Reverse)
    )

    ComposeScaffold(
        title = "Animate Fade Slide Manual",
        onBackPress = onBackPress
    ) {
        Box(
            modifier = Modifier
                .padding(50.dp)
                .offset { offset }
                .layout { measurable, constraints ->
                    val offsetValue = if (isLookingAhead) IntOffset(100, 500) else offset
                    val placeable = measurable.measure(constraints)
                    layout(placeable.width + offsetValue.x, placeable.height + offsetValue.y) {
                        placeable.placeRelative(offsetValue)
                    }
                }
                .size(150.dp)
                .background(color = animateColor, RoundedCornerShape(50.dp))
                .clickable {
                    visible = !visible
                },
            contentAlignment = Alignment.Center
        ) {
            Text(
                "Hello",
                color = Color.White,
            )
        }

        Text(
            "Hello",
            color = Color.Black,
            modifier = Modifier
                .padding(top = 200.dp, start = 150.dp)
                .graphicsLayer(
                    scaleX = scale,
                    scaleY = scale,
                    transformOrigin = TransformOrigin.Center
                )
        )
    }
}
