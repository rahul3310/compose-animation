package com.compose.animations.animationColors

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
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
import androidx.compose.ui.unit.dp
import com.compose.animations.ComposeScaffold
import com.compose.animations.animationVisibiliy.BoxContainer

@Composable
fun AnimateBackgroundColor(  onBackPress :()-> Unit) {

    var clicked by remember { mutableStateOf(0) }
    val color by animateColorAsState(
        targetValue = when (clicked) {
            0 -> MaterialTheme.colorScheme.primary
            1 -> MaterialTheme.colorScheme.surfaceVariant
            2 -> MaterialTheme.colorScheme.error
            3 -> MaterialTheme.colorScheme.secondary
            4 -> MaterialTheme.colorScheme.error
            else -> MaterialTheme.colorScheme.primary
        },
        animationSpec = spring(
            dampingRatio = 10f,
            stiffness = Spring.StiffnessLow
        )
    )
    ComposeScaffold(
        title = "Animate Color",
        onBackPress = onBackPress
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
                .padding(it),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            BoxContainer(
                text = "Color",
                modifier = Modifier
                    .background(color)

            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 24.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Button(
                    onClick = {
                        if (clicked > 0)
                            clicked--
                    },
                    enabled = clicked != 0
                ) {
                    Text("Prev")
                }

                Button(
                    onClick = {
                        if (clicked < 5)
                            clicked++
                    },
                    enabled = clicked <= 4
                ) {
                    Text("Next")
                }
            }
        }
    }

}