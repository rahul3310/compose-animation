package com.compose.animations.animateContent

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.FastOutLinearInEasing
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkHorizontally
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.compose.animations.ComposeScaffold

enum class UiState {
    Loading, Button
}

@Composable
fun AnimateContentScreen(onBackPress: () -> Unit) {
    var state by remember { mutableStateOf(UiState.Button) }

    ComposeScaffold(
        title = "Animate Content",
        onBackPress = onBackPress
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.fillMaxSize()
        ) {
            AnimatedContent(
                targetState = state,
                transitionSpec = {
                    // define how the outgoing & incoming content animate
                    fadeIn(
                        animationSpec = tween(durationMillis = 50, easing = LinearOutSlowInEasing)
                    ) + slideInHorizontally(
                        animationSpec = tween(durationMillis = 500, easing = LinearOutSlowInEasing),
                        initialOffsetX = { fullHeight -> fullHeight / 3 } // from bottom
                    ) togetherWith
                            fadeOut(
                                animationSpec = tween(
                                    durationMillis = 300,
                                    easing = FastOutLinearInEasing
                                )
                            ) + slideOutHorizontally(
                        animationSpec = tween(durationMillis = 300, easing = FastOutLinearInEasing),
                        targetOffsetX = { -it / 3 } // slide up
                    )
                },
                label = "Animated Content",
                modifier = Modifier
                    .align(Alignment.Center)
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null
                    ) {
                        state = when (state) {
                            UiState.Button -> UiState.Loading
                            UiState.Loading -> UiState.Button
                        }
                    }
            ) { targetState ->
                when (targetState) {
                    UiState.Loading -> CircularProgressIndicator()
                    UiState.Button -> Button(onClick = {
                        state = when (state) {
                            UiState.Button -> UiState.Loading
                            UiState.Loading -> UiState.Button
                        }
                    }) {
                        Text("Start")
                    }
                }
            }
        }
    }
}

