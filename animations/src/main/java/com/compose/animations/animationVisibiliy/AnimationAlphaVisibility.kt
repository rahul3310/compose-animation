package com.compose.animations.animationVisibiliy

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.unit.dp
import com.compose.animations.ComposeScaffold

@Composable
fun AnimationAlphaVisibility(
    onBackPress: () -> Unit
) {
    var isBox1Visible by remember { mutableStateOf(true) }
    var isBox2Visible by remember { mutableStateOf(true) }

    val alpha1 by animateFloatAsState(
        targetValue = if (isBox1Visible) 1f else 0f,
        animationSpec = tween(
            durationMillis = 1000,
            easing = LinearEasing
        )
    )
    val alpha2 by animateFloatAsState(
        targetValue = if (isBox2Visible) 1f else 0f,
        animationSpec = tween(
            durationMillis = 1000,
            easing = LinearOutSlowInEasing
        )
    )
    ComposeScaffold(
        title = "Animate Alpha",
        onBackPress = onBackPress
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(it),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            BoxContainer(
                modifier = Modifier
                    .alpha(alpha1)
                    .background(MaterialTheme.colorScheme.primary)
                    .clickable {
                        isBox2Visible = !isBox2Visible
                    },
                text = "Box 1"
            )

            BoxContainer(
                modifier = Modifier
                    .alpha(alpha2)
                    .background(MaterialTheme.colorScheme.secondary)
                    .clickable {
                        isBox1Visible = !isBox1Visible
                    },
                text = "Box 2"
            )

        }
    }

}