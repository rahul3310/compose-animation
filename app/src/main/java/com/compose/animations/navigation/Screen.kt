package com.compose.animations.navigation

sealed class Screen {
    data object MainScreen : Screen()
    data object AnimateContent : Screen()
    data object AnimateColors : Screen()
    data object CrossFade : Screen()
    data object AnimationVisibility : Screen()
    data object AnimationAlpha : Screen()
    data object FAdeSlideManual : Screen()
    data object SequentialAnimation : Screen()
}