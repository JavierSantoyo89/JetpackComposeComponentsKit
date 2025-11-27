package com.example.componentskit.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Bathtub
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Face
import androidx.compose.material.icons.outlined.Face
import androidx.compose.material.icons.sharp.Face
import androidx.compose.material.icons.twotone.Bathtub

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
fun IconsScreen(navHostController: NavHostController) {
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
                    Text(text = "Icons screen")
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
            Icon(
                imageVector = Icons.Default.Edit,
                contentDescription = "Edit",
                tint = Color.Green,
                modifier = Modifier
                    .padding(16.dp)
                    .size(100.dp)
            )
            HorizontalDivider()
            Row(
                horizontalArrangement = Arrangement.SpaceEvenly,
                modifier = Modifier
                    .fillMaxWidth()
            ) {
                Icon(
                    imageVector = Icons.Default.Face,
                    contentDescription = "Edit",
                    modifier = Modifier
                        .padding(16.dp)
                        .size(100.dp)
                )
                Icon(
                    imageVector = Icons.Outlined.Face,
                    contentDescription = "Edit",
                    modifier = Modifier
                        .padding(16.dp)
                        .size(100.dp)
                )
                Icon(
                    imageVector = Icons.Sharp.Face,
                    contentDescription = "Edit",
                    modifier = Modifier
                        .padding(16.dp)
                        .size(100.dp)
                )
            }
            Row(
                horizontalArrangement = Arrangement.SpaceEvenly,
                modifier = Modifier
                    .fillMaxWidth()
            ) {
                Icon(
                    imageVector = Icons.Sharp.Face,
                    contentDescription = "Edit",
                    modifier = Modifier
                        .padding(16.dp)
                        .size(100.dp)
                )
                Icon(
                    imageVector = Icons.Default.Bathtub,
                    contentDescription = "Bathtub",
                    modifier = Modifier
                        .padding(16.dp)
                        .size(100.dp)
                )
                Icon(
                    imageVector = Icons.TwoTone.Bathtub,

                    contentDescription = "Bathtub",
                    modifier = Modifier
                        .padding(16.dp)
                        .size(100.dp)
                )
            }
            Row(
                horizontalArrangement = Arrangement.SpaceEvenly,
                modifier = Modifier
                    .fillMaxWidth()
            ) {
                Icon(
                    imageVector = Icons.Sharp.Face,
                    contentDescription = "Edit",
                    modifier = Modifier
                        .padding(16.dp)
                        .size(100.dp)
                )
                Icon(
                    imageVector = Icons.Default.Bathtub,
                    contentDescription = "Bathtub",
                    modifier = Modifier
                        .padding(16.dp)
                        .size(100.dp)
                )
                Icon(
                    imageVector = Icons.TwoTone.Bathtub,

                    contentDescription = "Bathtub",
                    modifier = Modifier
                        .padding(16.dp)
                        .size(100.dp)
                )
            }
            Row(
                horizontalArrangement = Arrangement.SpaceEvenly,
                modifier = Modifier
                    .fillMaxWidth()
            ) {
                Icon(
                    imageVector = Icons.Sharp.Face,
                    contentDescription = "Edit",
                    modifier = Modifier
                        .padding(16.dp)
                        .size(100.dp)
                )
                Icon(
                    imageVector = Icons.Default.Bathtub,
                    contentDescription = "Bathtub",
                    modifier = Modifier
                        .padding(16.dp)
                        .size(100.dp)
                )
                Icon(
                    imageVector = Icons.TwoTone.Bathtub,

                    contentDescription = "Bathtub",
                    modifier = Modifier
                        .padding(16.dp)
                        .size(100.dp)
                )
            }
            Row(
                horizontalArrangement = Arrangement.SpaceEvenly,
                modifier = Modifier
                    .fillMaxWidth()
            ) {
                Icon(
                    imageVector = Icons.Sharp.Face,
                    contentDescription = "Edit",
                    modifier = Modifier
                        .padding(16.dp)
                        .size(100.dp)
                )
                Icon(
                    imageVector = Icons.Default.Bathtub,
                    contentDescription = "Bathtub",
                    modifier = Modifier
                        .padding(16.dp)
                        .size(100.dp)
                )
                Icon(
                    imageVector = Icons.TwoTone.Bathtub,

                    contentDescription = "Bathtub",
                    modifier = Modifier
                        .padding(16.dp)
                        .size(100.dp)
                )
            }
            Row(
                horizontalArrangement = Arrangement.SpaceEvenly,
                modifier = Modifier
                    .fillMaxWidth()
            ) {
                Icon(
                    imageVector = Icons.Sharp.Face,
                    contentDescription = "Edit",
                    modifier = Modifier
                        .padding(16.dp)
                        .size(100.dp)
                )
                Icon(
                    imageVector = Icons.Default.Bathtub,
                    contentDescription = "Bathtub",
                    modifier = Modifier
                        .padding(16.dp)
                        .size(100.dp)
                )
                Icon(
                    imageVector = Icons.TwoTone.Bathtub,

                    contentDescription = "Bathtub",
                    modifier = Modifier
                        .padding(16.dp)
                        .size(100.dp)
                )
            }
            Row(
                horizontalArrangement = Arrangement.SpaceEvenly,
                modifier = Modifier
                    .fillMaxWidth()
            ) {
                Icon(
                    imageVector = Icons.Sharp.Face,
                    contentDescription = "Edit",
                    modifier = Modifier
                        .padding(16.dp)
                        .size(100.dp)
                )
                Icon(
                    imageVector = Icons.Default.Bathtub,
                    contentDescription = "Bathtub",
                    modifier = Modifier
                        .padding(16.dp)
                        .size(100.dp)
                )
                Icon(
                    imageVector = Icons.TwoTone.Bathtub,

                    contentDescription = "Bathtub",
                    modifier = Modifier
                        .padding(16.dp)
                        .size(100.dp)
                )
            }
            Row(
                horizontalArrangement = Arrangement.SpaceEvenly,
                modifier = Modifier
                    .fillMaxWidth()
            ) {
                Icon(
                    imageVector = Icons.Sharp.Face,
                    contentDescription = "Edit",
                    modifier = Modifier
                        .padding(16.dp)
                        .size(100.dp)
                )
                Icon(
                    imageVector = Icons.Default.Bathtub,
                    contentDescription = "Bathtub",
                    modifier = Modifier
                        .padding(16.dp)
                        .size(100.dp)
                )
                Icon(
                    imageVector = Icons.TwoTone.Bathtub,

                    contentDescription = "Bathtub",
                    modifier = Modifier
                        .padding(16.dp)
                        .size(100.dp)
                )
            }
            Row(
                horizontalArrangement = Arrangement.SpaceEvenly,
                modifier = Modifier
                    .fillMaxWidth()
            ) {
                Icon(
                    imageVector = Icons.Sharp.Face,
                    contentDescription = "Edit",
                    modifier = Modifier
                        .padding(16.dp)
                        .size(100.dp)
                )
                Icon(
                    imageVector = Icons.Default.Bathtub,
                    contentDescription = "Bathtub",
                    modifier = Modifier
                        .padding(16.dp)
                        .size(100.dp)
                )
                Icon(
                    imageVector = Icons.TwoTone.Bathtub,

                    contentDescription = "Bathtub",
                    modifier = Modifier
                        .padding(16.dp)
                        .size(100.dp)
                )
            }
        }
    }
}

