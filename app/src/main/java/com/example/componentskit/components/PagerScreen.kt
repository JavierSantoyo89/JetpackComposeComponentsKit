package com.example.componentskit.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.VerticalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavHostController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PagerScreen(navHostController: NavHostController) {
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
                    Text(text = "Page screen")
                }
            )
        }
    ) {
        Column(
            modifier = Modifier
                .padding(it)
        ) {
            val pageState = rememberPagerState(pageCount = { 5 })
            val listOfColors =
                listOf(Color.Red, Color.Green, Color.Blue, Color.Yellow, Color.Magenta)
//            HorizontalPager(state = pageState ) {
//                Box(modifier = Modifier
//                    .fillMaxSize()
//                    .background(listOfColors[it]),
//                    contentAlignment = Alignment.Center
//                ){
//                    Text(
//                        text = "Page $it"
//                    )
//                }
//
//            }
            VerticalPager(state = pageState) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(listOfColors[it]),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Page $it"
                    )
                }

            }
        }
    }
}

