package com.example.componentskit.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.DrawerValue

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import coil3.compose.AsyncImage
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DrawerScreen(navHostController: NavHostController) {
    val drawerState = rememberDrawerState(
        initialValue = DrawerValue.Closed
    )
    val scope = rememberCoroutineScope()
    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                ) {
                    AsyncImage(
                        modifier = Modifier
                            .padding(20.dp)
                            .clip(CircleShape)
                            .size(100.dp),
                        model = "https://avatars.githubusercontent.com/u/85984516?v=4",
                        contentDescription = "avatar"
                    )
                    Text(text = "Hola drawer")
                    HorizontalDivider(modifier = Modifier.padding(8.dp))
                    Text(text = "Option 1")
                    HorizontalDivider(modifier = Modifier.padding(8.dp))
                    Text(text = "Option 2")
                    HorizontalDivider(modifier = Modifier.padding(8.dp))
                    Text(text = "Option 3")
                    HorizontalDivider(modifier = Modifier.padding(8.dp))
                    Text(text = "Option 4")
                    HorizontalDivider(modifier = Modifier.padding(8.dp))
                    Text(text = "Option 5")
                    HorizontalDivider(modifier = Modifier.padding(8.dp))
                    TextButton(onClick = { navHostController.popBackStack() }) {
                        Text(text = "Close drawer")
                    }

                }
            }
        }
    ) {
        Scaffold(
            topBar = {
                TopAppBar(
                    navigationIcon = {
                        IconButton(
                            onClick = {
                                scope.launch {
                                    drawerState.apply {
                                        if (isClosed) open() else close()
                                    }
                                }
                            }
                        ) {
                            Icon(
                                imageVector = Icons.Default.Menu,
                                contentDescription = "Back"
                            )
                        }
                    },
                    title = {
                        Text(text = "Drawer screen")
                    }
                )
            }
        ) {
            Column(
                modifier = Modifier
                    .padding(it)
            ) {


            }
        }
    }
}