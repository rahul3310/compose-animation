package com.compose.animations.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.ui.NavDisplay
import com.compose.animations.animateContent.AnimateContentScreen
import com.compose.animations.animateContent.CrossfadeExample
import com.compose.animations.animationColors.AnimateBackgroundColor
import com.compose.animations.animationVisibiliy.AnimationAlphaVisibility
import com.compose.animations.animationVisibiliy.AnimationVisibilityScreen
import com.compose.animations.animationVisibiliy.FadeSlideManual
import com.compose.animations.sequential.SequentialAnimationScreen
import com.compose.animations.ui.MainScreen
import com.compose.animations.valueBasedAnimation.AnimateAsFloatState
import com.compose.animations.valueBasedAnimation.MultipleStateAnimation

@Composable
fun AppNavigation() {
    val backStack = remember { mutableStateListOf<Screen>(Screen.MainScreen) }

    val backPress: () -> Unit = {
        backStack.removeLastOrNull()
    }
    NavDisplay(
        backStack = backStack,
        onBack = { if (backStack.size > 1) backStack.removeLast() },
        entryProvider = { key ->
            when (key) {
                Screen.MainScreen -> NavEntry(key) {
                    MainScreen(backStack)
                }

                Screen.AnimationVisibility -> NavEntry(key) {
                    AnimationVisibilityScreen(onBackPress = backPress)
                }

                Screen.AnimateColors -> NavEntry(key) {
                    AnimateBackgroundColor(onBackPress = backPress)
                }

                Screen.AnimationAlpha -> NavEntry(key) {
                    AnimationAlphaVisibility(onBackPress = backPress)
                }

                Screen.FadeSlideManual -> NavEntry(key) {
                    FadeSlideManual(onBackPress = backPress)
                }

                Screen.SequentialAnimation -> NavEntry(key) {
                    SequentialAnimationScreen(onBackPress = backPress)
                }

                Screen.AnimateContent -> NavEntry(key) {
                    AnimateContentScreen(onBackPress = backPress)
                }

                Screen.CrossFade -> NavEntry(key) {
                    CrossfadeExample(onBackPress = backPress)
                }

                Screen.AnimateAsFloat -> NavEntry(key) {
                    AnimateAsFloatState(onBackPress = backPress)
                }
                Screen.MultipleStateAnimation -> NavEntry(key) {
                    MultipleStateAnimation(onBackPress = backPress)
                }
            }
        }
    )
}
