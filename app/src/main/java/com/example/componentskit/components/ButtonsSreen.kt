package com.example.componentskit.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.CloseFullscreen
import androidx.compose.material.icons.filled.Face
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ButtonsScreen(navHostController: NavHostController) {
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
                    Text(text = "Buttons screen")
                }
            )
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(it)
                .verticalScroll(
                    state = rememberScrollState()
                )
        ) {
            Box(
                Modifier
                    .background(color = Color.Cyan)
                    .padding(16.dp)
                    .fillMaxWidth()
            ) {
                Text(text = "Icon button")
            }

            Row {
                IconButton(
                    modifier = Modifier.size(90.dp),
                    onClick = {
                        println("Soy un icon button")
                    }
                ) {
                    Text("Icon button")
                    Icon(
                        imageVector = Icons.Filled.Face,
                        contentDescription = "Face",
                        modifier = Modifier.size(90.dp)
                    )
                }
                IconButton(
                    modifier = Modifier.size(90.dp),
                    onClick = {
                        println("Soy un icon button")
                    }
                ) {
                    Text("Icon button")
                    Icon(
                        imageVector = Icons.Filled.CheckCircle,
                        contentDescription = "Face",
                        tint = Color.Green,
                        modifier = Modifier.size(90.dp)
                    )

                }
                IconButton(
                    modifier = Modifier.size(90.dp),
                    onClick = {
                        println("Soy un icon button")
                    }
                ) {
                    Text("Icon button")
                    Icon(
                        imageVector = Icons.Filled.Close,
                        contentDescription = "Face",
                        tint = Color.Red,
                        modifier = Modifier.size(90.dp)
                    )
                }
            }

            Box(
                Modifier
                    .background(color = Color.Cyan)
                    .padding(16.dp)
                    .fillMaxWidth()
            ) {
                Text(text = "Elevated button")
            }
            ElevatedButton(
                elevation = ButtonDefaults.buttonElevation(
                    defaultElevation = 10.dp,
                    pressedElevation = 15.dp,
                    disabledElevation = 0.dp
                ),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Blue,
                    contentColor = Color.White,
                ),
                modifier = Modifier
                    .padding(16.dp)
                    .width(300.dp),
                onClick = {
                    println("soy un elevated button")
                }
            ) {
                Text(text = "Elevated button")
            }
            ElevatedButton(
                elevation = ButtonDefaults.buttonElevation(
                    defaultElevation = 10.dp,
                    pressedElevation = 15.dp,
                    disabledElevation = 0.dp
                ),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Green,
                    contentColor = Color.DarkGray,
                ),
                modifier = Modifier
                    .padding(50.dp, 10.dp)
                    .width(300.dp),
                onClick = {
                    println("soy un elevated button")
                }
            ) {
                Text(text = "Elevated button")
            }

            Box(
                Modifier
                    .background(color = Color.Cyan)
                    .padding(16.dp)
                    .fillMaxWidth()
            ) {
                Text(text = "Outliner button")
            }
            OutlinedButton(
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Blue,
                    contentColor = Color.White,
                ),
                border = BorderStroke(
                    width = 40.dp,
                    color = Color.Magenta
                ),
                modifier = Modifier
                    .padding(16.dp)
                    .width(300.dp),
                onClick = {
                    println("soy un outliner button")
                })
            {
                Text(text = "Outliner button")
            }

            Box(
                Modifier
                    .background(color = Color.Cyan)
                    .padding(16.dp)
                    .fillMaxWidth()
            ) {
                Text(text = "Filled Tonal button")
            }
            FilledTonalButton(
                onClick = {
                    println("soy un filled tonal button")
                }
            ) {
                Text(text = "Filled Tonal button")

            }


            Box(
                Modifier
                    .background(color = Color.Cyan)
                    .padding(16.dp)
                    .fillMaxWidth()
            ) {
                Text(text = "Filled Icon button")
            }

            FilledIconButton(
                onClick = {
                    println("soy un filled icon button")
                }
            ) {
                Icon(
                    imageVector = Icons.Filled.CloseFullscreen,
                    contentDescription = "CloseFullscreen"
                )
            }

            Box(
                Modifier
                    .background(color = Color.Cyan)
                    .padding(16.dp)
                    .fillMaxWidth()
            ) {
                Text(text = "Elevated button")
            }
            ElevatedButton(
                enabled = false,
                onClick = {
                    println("soy un elevated button disabled")
                }
            ) {
                Text(text = "Elevated button")
            }
        }
    }
}


