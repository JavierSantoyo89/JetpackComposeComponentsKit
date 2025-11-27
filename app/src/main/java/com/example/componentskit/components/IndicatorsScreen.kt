package com.example.componentskit.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun IndicatorsScreen(navHostController: NavHostController) {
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
                    Text(text = "Indicators screen")
                }
            )
        }
    ) {
        Column(
            modifier = Modifier
                .padding(it)
        ) {
            Text("Circular indicator", modifier = Modifier.padding(16.dp))
            HorizontalDivider()
            Text("Circular progress indicator")
            CircularProgressIndicator(
                modifier = Modifier
                    .padding(16.dp),
                color = Color.Red,
                trackColor = Color.Gray,
                strokeWidth = 10.dp
            )
            HorizontalDivider()

            Text("Progress bar", modifier = Modifier.padding(16.dp))
            var progressValues by remember { mutableFloatStateOf(0.0f) }

            var loading by remember { mutableStateOf(false) }
            Column {
                Button(onClick = { loading = true }, enabled = !loading) {
                    Text("Start loading")
                }

                if (!loading) return@Column

                Button(onClick = { progressValues += 0.1f }) {
                    Text(text = "Aumentar")
                }
                Button(onClick = { progressValues -= 0.1f }) {
                    Text(text = "Disminuir")
                }
            }
            LinearProgressIndicator(
                modifier = Modifier.fillMaxWidth(),
                color = Color.Red,
                trackColor = Color.Gray,
//                progress = {0.5f}
                progress = { progressValues }

            )


        }

    }
}

