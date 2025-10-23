package com.compose.animations.animateContent

import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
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
import androidx.compose.ui.unit.dp
import com.compose.animations.ComposeScaffold

@Composable
fun CrossfadeExample(
    onBackPress: () -> Unit
) {
    var currentPage by remember { mutableStateOf("A") }
    ComposeScaffold(
        title = "Cross Fade Animation",
        onBackPress = onBackPress
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(it),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Toggle button to change page
            Button(
                onClick = {
                    currentPage = if (currentPage == "A") "B" else "A"
                }
            ) {
                Text("Switch Page")
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Animate between Page A and Page B
            Crossfade(
                targetState = currentPage,
                animationSpec = tween(
                    durationMillis = 600,
                    easing = LinearOutSlowInEasing
                ),
                label = "cross fade"
            ) { screen ->
                when (screen) {
                    "A" -> PageA()
                    "B" -> PageB()
                }
            }
        }
    }
}

@Composable
fun PageA() {
    Box(
        modifier = Modifier
            .size(150.dp)
            .background(Color(0xFF4CAF50), shape = RoundedCornerShape(12.dp)),
        contentAlignment = Alignment.Center
    ) {
        Text("Page A", color = Color.White, style = MaterialTheme.typography.titleMedium)
    }
}

@Composable
fun PageB() {
    Box(
        modifier = Modifier
            .size(150.dp)
            .background(Color(0xFF2196F3), shape = RoundedCornerShape(12.dp)),
        contentAlignment = Alignment.Center
    ) {
        Text("Page B", color = Color.White, style = MaterialTheme.typography.titleMedium)
    }
}
