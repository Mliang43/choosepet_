package com.cs407.choosepet.ui.view

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.cs407.choosepet.R
import com.cs407.choosepet.ui.view.com.cs407.choosepet.ui.view.ImageCard
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.joinAll
import kotlinx.coroutines.launch

@Composable
fun CardView() {

    var leftImage by remember { mutableStateOf(R.drawable.who_am_i) }
    var rightImage by remember { mutableStateOf(R.drawable.who_am_i) }

    var leftCountdown by remember { mutableStateOf<Int?>(null) }
    var rightCountdown by remember { mutableStateOf<Int?>(null) }

    var leftAlphaTarget by remember { mutableStateOf(1f) }
    var rightAlphaTarget by remember { mutableStateOf(1f) }

    val leftAlpha by animateFloatAsState(
        targetValue = leftAlphaTarget,
        animationSpec = tween(4000),
        label = "left fade"
    )
    val rightAlpha by animateFloatAsState(
        targetValue = rightAlphaTarget,
        animationSpec = tween(4000),
        label = "right fade"
    )

    val scope = rememberCoroutineScope()
    var currentJob by remember { mutableStateOf<Job?>(null) }

    val allIdle = (leftImage == R.drawable.who_am_i && rightImage == R.drawable.who_am_i)

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Choose Your Pet",
            style = MaterialTheme.typography.headlineLarge,
            modifier = Modifier.padding(bottom = 24.dp)
        )

        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // LEFT
            ImageCard(
                imageRes = leftImage,
                countdown = leftCountdown,
                onClick = {
                    currentJob?.cancel()
                    currentJob = scope.launch {
                        val jobA = launch {
                            for (i in 3 downTo 1) {
                                leftCountdown = i
                                delay(1000)
                            }
                            leftCountdown = null
                            leftImage = R.drawable.cat
                        }
                        val jobB = launch {
                            rightImage = R.drawable.dog_crying
                            rightAlphaTarget = 0f
                        }
                        joinAll(jobA, jobB)
                    }
                },
                modifier = Modifier.weight(1f),
                enabled = allIdle,
                alpha = leftAlpha
            )

            Spacer(Modifier.width(16.dp))

            // RIGHT
            ImageCard(
                imageRes = rightImage,
                countdown = rightCountdown,
                onClick = {
                    currentJob?.cancel()
                    currentJob = scope.launch {
                        val jobA = launch {
                            for (i in 3 downTo 1) {
                                rightCountdown = i
                                delay(1000)
                            }
                            rightCountdown = null
                            rightImage = R.drawable.dog
                        }
                        val jobB = launch {
                            leftImage = R.drawable.cat_crying
                            leftAlphaTarget = 0f
                        }
                        joinAll(jobA, jobB)
                    }
                },
                modifier = Modifier.weight(1f),
                enabled = allIdle,
                alpha = rightAlpha
            )
        }

        Spacer(Modifier.height(16.dp))

        Button(
            onClick = {
                currentJob?.cancel()
                leftImage = R.drawable.who_am_i
                rightImage = R.drawable.who_am_i
                leftCountdown = null
                rightCountdown = null
                leftAlphaTarget = 1f
                rightAlphaTarget = 1f
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF2196F3),
                contentColor = Color.White
            ),
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp).height(48.dp)
        ) {
            Text("Choose Again")
        }
    }
}
