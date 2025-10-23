package com.compose.animations.sequential

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.dp
import com.compose.animations.ComposeScaffold

@Composable
fun SequentialAnimationScreen(onBackPress: () -> Unit) {
    val alphaAnimation = remember { Animatable(0f) }
    val xAnimation = remember { Animatable(0f) }

    LaunchedEffect(Unit) {
        // Step 1: Fade in
        alphaAnimation.animateTo(
            targetValue = 1f,
            animationSpec = tween(durationMillis = 500, easing = LinearOutSlowInEasing)
        )

        // Step 2: Slide down
        xAnimation.animateTo(
            targetValue = 200f,
            animationSpec = tween(durationMillis = 300, easing = FastOutSlowInEasing)
        )

        // Step 3: Quick bounce (optional)
        xAnimation.animateTo(
            targetValue = 20f,
            animationSpec = tween(durationMillis = 200, easing = LinearEasing)
        )
    }
    ComposeScaffold(
        title = "Animate Sequentially",
        onBackPress = onBackPress
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Box(
                modifier = Modifier
                    .graphicsLayer {
                        alpha = alphaAnimation.value // apply fade
                        translationX = xAnimation.value // apply slide
                    }
                    .size(100.dp)
                    .clip(CircleShape)
                    .background(Color.Magenta),
                contentAlignment = Alignment.Center
            ) {
                Text("Animated!", color = Color.White)
            }
        }
    }
}
