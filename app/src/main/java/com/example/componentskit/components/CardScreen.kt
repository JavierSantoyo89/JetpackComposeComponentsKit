package com.example.componentskit.components

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import coil3.compose.AsyncImage

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CardScreen(navHostController: NavHostController) {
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
                    Text(text = "Card screen")
                }
            )
        }
    ) {
        Column(
            modifier = Modifier
                .padding(it)
        ) {
            Row(modifier = Modifier.horizontalScroll(rememberScrollState())) {

                Card(
                    modifier = Modifier
                        .width(120.dp)
                        .padding(8.dp)
                ) {
                    AsyncImage(
                        model = "https://purina.com.mx/sites/default/files/2023-07/CHIHUAHUEN%CC%83O%20480X684.png",
                        contentDescription = "Dog image",


                        )
                    Text(
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .padding(8.dp)
                            .fillMaxWidth(),
                        text = "Perro chihuahua"
                    )
                }

                Card(
                    modifier = Modifier
                        .width(120.dp)
                        .padding(8.dp)
                ) {
                    AsyncImage(
                        model = "https://purina.com.mx/sites/default/files/2025-10/Miller.png",
                        contentDescription = "Dog generic",


                        )
                    Text(
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .padding(8.dp)
                            .fillMaxWidth(),
                        text = "Perro mestizo"
                    )
                }
                Card(
                    modifier = Modifier
                        .width(120.dp)
                        .padding(8.dp)
                ) {
                    AsyncImage(
                        model = "https://purina.com.mx/sites/default/files/2023-07/CHIHUAHUEN%CC%83O%20480X684.png",
                        contentDescription = "Dog image",


                        )
                    Text(
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .padding(8.dp)
                            .fillMaxWidth(),
                        text = "Perro chihuahua"
                    )
                }

                Card(
                    modifier = Modifier
                        .width(120.dp)
                        .padding(8.dp)
                ) {
                    AsyncImage(
                        model = "https://purina.com.mx/sites/default/files/2025-10/Miller.png",
                        contentDescription = "Dog generic",


                        )
                    Text(
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .padding(8.dp)
                            .fillMaxWidth(),
                        text = "Perro mestizo"
                    )
                }
                Card(
                    modifier = Modifier
                        .width(120.dp)
                        .padding(8.dp)
                ) {
                    AsyncImage(
                        model = "https://purina.com.mx/sites/default/files/2023-07/CHIHUAHUEN%CC%83O%20480X684.png",
                        contentDescription = "Dog image",


                        )
                    Text(
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .padding(8.dp)
                            .fillMaxWidth(),
                        text = "Perro chihuahua"
                    )
                }

                Card(
                    modifier = Modifier
                        .width(120.dp)
                        .padding(8.dp)
                ) {
                    AsyncImage(
                        model = "https://purina.com.mx/sites/default/files/2025-10/Miller.png",
                        contentDescription = "Dog generic",


                        )
                    Text(
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .padding(8.dp)
                            .fillMaxWidth(),
                        text = "Perro mestizo"
                    )
                }
                Card(
                    modifier = Modifier
                        .width(120.dp)
                        .padding(8.dp)
                ) {
                    AsyncImage(
                        model = "https://purina.com.mx/sites/default/files/2023-07/CHIHUAHUEN%CC%83O%20480X684.png",
                        contentDescription = "Dog image",


                        )
                    Text(
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .padding(8.dp)
                            .fillMaxWidth(),
                        text = "Perro chihuahua"
                    )
                }

                Card(
                    modifier = Modifier
                        .width(120.dp)
                        .padding(8.dp)
                ) {
                    AsyncImage(
                        model = "https://purina.com.mx/sites/default/files/2025-10/Miller.png",
                        contentDescription = "Dog generic",


                        )
                    Text(
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .padding(8.dp)
                            .fillMaxWidth(),
                        text = "Perro mestizo"
                    )
                }
                Card(
                    modifier = Modifier
                        .width(120.dp)
                        .padding(8.dp)
                ) {
                    AsyncImage(
                        model = "https://purina.com.mx/sites/default/files/2023-07/CHIHUAHUEN%CC%83O%20480X684.png",
                        contentDescription = "Dog image",


                        )
                    Text(
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .padding(8.dp)
                            .fillMaxWidth(),
                        text = "Perro chihuahua"
                    )
                }

                Card(
                    modifier = Modifier
                        .width(120.dp)
                        .padding(8.dp)
                ) {
                    AsyncImage(
                        model = "https://purina.com.mx/sites/default/files/2025-10/Miller.png",
                        contentDescription = "Dog generic",
                    )
                    Text(
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .padding(8.dp)
                            .fillMaxWidth(),
                        text = "Perro mestizo"
                    )
                }
            }
        }
    }
}

