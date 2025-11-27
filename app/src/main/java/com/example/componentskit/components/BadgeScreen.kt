package com.example.componentskit.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BadgeScreen(navHostController: NavHostController) {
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
                    Text(text = "Badge screen")
                }
            )
        }
    ) {
        var counter by remember { mutableIntStateOf(0) }
        Column(
            modifier = Modifier
                .padding(it)
        ) {
            BadgedBox(
                modifier = Modifier.padding(16.dp),
                badge = {
                Badge(
                    containerColor = Color.Red,
                    contentColor = Color.Cyan,
                    modifier = Modifier
                        .padding(4.dp)
                        .size(28.dp)
                ) {
                    Text(text = counter.toString(), color = Color.White)
                }
            }) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(6.dp),
                    ){
                   Icon(
                       imageVector = Icons.Default.Notifications,
                       contentDescription = "Notification")
                    Text(
                        text= "Notifications")
                }
            }
            Text(text = "Counter: $counter")
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement =Arrangement.SpaceAround){
                Button(onClick = {counter+=1}) {
                    Text(text = "Aumentar")
                }
                Button(onClick = {counter-=1}) {
                    Text(text = "Disminuir")
                }
            }

        }
    }
}

