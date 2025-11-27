package com.example.componentskit.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SliderScreen(navHostController: NavHostController) {
    Scaffold(
        topBar = {
            TopAppBar(
                navigationIcon = {
                    IconButton(
                        onClick = { navHostController.popBackStack() }
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                title = {
                    Text(text = "Slider screen")
                }
            )
        }
    ) {
        Column(
            modifier = Modifier
                .padding(it)
        ) {
            var sliderValue by remember { mutableFloatStateOf(0.5f) }

            Slider(
                colors = SliderDefaults.colors(
                    thumbColor = Color.Red,
                    activeTrackColor = Color.Green,
                    inactiveTrackColor = Color.Blue
                ),
                value = sliderValue,
                onValueChange = {
                    sliderValue = it
                },
                valueRange = 0f..1f
            )
            Text(sliderValue.toString(), fontSize = 50.sp)

            HorizontalDivider(modifier = Modifier.padding(vertical = 20.dp))

            Slider(
                steps = 5,
                value = sliderValue,
                onValueChange = {
                    sliderValue = it
                },
                valueRange = 0f..1f,
            )

            HorizontalDivider(modifier = Modifier.padding(vertical = 20.dp))

            Slider(
                modifier = Modifier.padding(horizontal = 16.dp),
                steps = 9,
                valueRange = 0f..10f,
                value = sliderValue,
                onValueChange = {
                    sliderValue = it
                },
            )
        }
    }
}

