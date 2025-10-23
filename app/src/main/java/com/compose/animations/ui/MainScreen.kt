package com.compose.animations.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.compose.animations.navigation.Screen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(backStack: SnapshotStateList<Screen>) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Composable Animations",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            )
        }
    ) {
        LazyColumn(
            modifier = Modifier
                .padding(it)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.Start
        ) {
            item {
                ListItem(title = "Animate Visibility") {
                    backStack.add(Screen.AnimationVisibility)
                }
            }
            item {
                ListItem(title = "Animate Alpha Visibility") {
                    backStack.add(Screen.AnimationAlpha)
                }
            }
            item {
                ListItem(title = "Fade Slide Manual") {
                    backStack.add(Screen.FadeSlideManual)
                }
            }
            item {
                ListItem(title = "Animate Cross fade") {
                    backStack.add(Screen.CrossFade)
                }
            }
            item {
                ListItem(title = "Animate Color") {
                    backStack.add(Screen.AnimateColors)
                }
            }
            item {
                ListItem(title = "Animate Content") {
                    backStack.add(Screen.AnimateContent)
                }
            }
            item {
                ListItem(title = "Animate Sequence") {
                    backStack.add(Screen.SequentialAnimation)
                }
            }
            item {
                ListItem(title = "Animate As Float") {
                    backStack.add(Screen.AnimateAsFloat)
                }
            }
            item {
                ListItem(title = "Multi State Animation") {
                    backStack.add(Screen.MultipleStateAnimation)
                }
            }


        }
    }


}

@Composable
private fun ListItem(
    title: String,
    onClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                onClick()
            },
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.Start
    ) {
        Text(
            title,
            fontSize = 16.sp,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(horizontal = 16.dp)
        )

        HorizontalDivider(modifier = Modifier.padding(top = 16.dp))
    }
}