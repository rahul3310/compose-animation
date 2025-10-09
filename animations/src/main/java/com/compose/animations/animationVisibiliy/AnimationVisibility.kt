package com.compose.animations.animationVisibiliy

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Easing
import androidx.compose.animation.core.FastOutLinearInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandHorizontally
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkHorizontally
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

/**Use [AnimatedVisibility] to hide or show a Composable.
 * Children inside [AnimatedVisibility] can use [Modifier].animateEnterExit()]
 * for their own enter or exit transition.*/
@Preview(showSystemUi = true, showBackground = true)
@Composable
fun AnimationVisibilityScreen() {

    var isBox1Visible by remember { mutableStateOf(true) }
    var isBox2Visible by remember { mutableStateOf(true) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        AnimatedVisibility(
            visible = isBox1Visible,
            modifier = Modifier.clip(RoundedCornerShape(16.dp)),
            enter = expandVertically(
                animationSpec = tween(
                    durationMillis = 400,
                    easing = LinearEasing
                )
            ),
            exit = shrinkVertically(
                shrinkTowards = Alignment.Bottom,
                animationSpec = tween(
                    durationMillis = 400,
                    easing = LinearEasing
                )
            )
        ) {
            BoxContainer(
                modifier = Modifier
                    .background(MaterialTheme.colorScheme.primary)
                    .clickable {
                        isBox2Visible = !isBox2Visible
                    },
                text = "Box 1"
            )
        }

        AnimatedVisibility(
            visible = isBox2Visible,
            modifier = Modifier.clip(RoundedCornerShape(16.dp)),
            enter = expandVertically(
                expandFrom = Alignment.CenterVertically,
                animationSpec = tween(
                    durationMillis = 300,
                    delayMillis = 100,
                    easing = LinearEasing
                )
            ),
            exit = shrinkVertically(
                shrinkTowards = Alignment.Bottom,
                animationSpec = tween(
                    durationMillis = 400,
                    easing = LinearEasing
                )
            )

        ) {
            BoxContainer(
                modifier = Modifier
                    .background(MaterialTheme.colorScheme.secondary)
                    .clickable {
                        isBox1Visible = !isBox1Visible
                    },
                text = "Box 2"
            )
        }
    }

}

@Composable
fun BoxContainer(modifier: Modifier, text: String) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(200.dp)
            .clip(RoundedCornerShape(16.dp)),
        contentAlignment = Alignment.Center
    ) {
        Text(text = text)

    }
}