package com.example.componentskit.components


import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RadiosScreen(navHostController: NavHostController) {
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
                    Text(text = "Radio button screen")
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
        )
        {
            var selectedOption by remember { mutableStateOf(false) }
            var selectedOption2 by remember { mutableStateOf(false) }
//            var selectedOption3 by remember { mutableStateOf(false) }
            var optionSelected by remember { mutableStateOf(2) }
            RadioButton(
                selected = selectedOption,
                onClick = { selectedOption = !selectedOption }
            )
            HorizontalDivider()

            Row(verticalAlignment = Alignment.CenterVertically) {
                RadioButton(
                    selected = selectedOption2,
                    onClick = { selectedOption2 = !selectedOption2 }
                )
                Text(
                    text = "Radio button 2",
                    modifier = Modifier
                        .clickable { selectedOption2 = !selectedOption2 }
                )
            }
            HorizontalDivider()

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = optionSelected == 1,
                    onClick = { optionSelected = 1 }
                )
                Text(
                    text = "Radio button 1",
                    modifier = Modifier
                        .clickable { optionSelected = 1 }
                )
            }

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = optionSelected == 2,
                    onClick = { optionSelected = 2 }
                )
                Text(
                    text = "Radio button 2",
                    modifier = Modifier
                        .clickable { optionSelected = 2 }
                )
            }

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = optionSelected == 3,
                    onClick = { optionSelected = 3 }
                )
                Text(
                    text = "Radio button 3",
                    modifier = Modifier
                        .clickable { optionSelected = 3 }
                )
            }
            Text(
                text = optionSelected.toString(),
                fontSize = 50.sp,
                modifier = Modifier
                    .padding(24.dp)
            )


            HorizontalDivider()
            Row(verticalAlignment = Alignment.CenterVertically) {
                RadioButton(
                    selected = true,
                    onClick = { /*TODO*/ },
                    colors = RadioButtonDefaults.colors(
                        selectedColor = Color.Green,
                        unselectedColor = Color.Red,
                        disabledSelectedColor = Color.Blue,
                        disabledUnselectedColor = Color.Cyan
                    )
                )
                Text(text = "Prueba de propiedades")
            }
        }
    }
}



