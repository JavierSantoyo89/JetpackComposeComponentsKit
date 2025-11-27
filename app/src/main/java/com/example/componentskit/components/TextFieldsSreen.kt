package com.example.componentskit.components


import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TextFieldsScreen(navHostController: NavHostController) {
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
                    Text(text = "TextField screen")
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
            var text by rememberSaveable() { mutableStateOf("") }
            var text2 by rememberSaveable() { mutableStateOf("") }
            var text3 by rememberSaveable() { mutableStateOf("") }
            var text4 by rememberSaveable() { mutableStateOf("") }
            var text5 by rememberSaveable() { mutableStateOf("") }
            var showPassword by rememberSaveable() { mutableStateOf(false) }
            TextField(
                value = text,
                onValueChange = { newValue ->
                    text = newValue
                }
            )
            HorizontalDivider()
            TextField(
                modifier = Modifier.padding(16.dp),
                label = { Text(text = "enter your name: ") },
                value = text2,
                onValueChange = { newValue ->
                    text2 = newValue
                }
            )
            HorizontalDivider()
            OutlinedTextField(
                modifier = Modifier.padding(16.dp),
                label = { Text(text = "enter your name: ") },
                value = text3,
                onValueChange = { newValue ->
                    text3 = newValue
                }
            )
            HorizontalDivider()
            TextField(
                modifier = Modifier.padding(16.dp),
                label = { Text(text = "enter your name: ") },
                value = text4,
                onValueChange = { newValue ->
                    text4 = newValue
                },
                singleLine = true,
                maxLines = 1
            )

            HorizontalDivider()
            TextField(

                trailingIcon = {
                    IconButton(onClick = { showPassword = !showPassword }) {

                        if (showPassword) {
                            Icon(
                                imageVector = Icons.Default.Visibility,
                                contentDescription = "Visibility"
                            )
                        } else {
                            Icon(
                                imageVector = Icons.Default.VisibilityOff,
                                contentDescription = "Visibility"
                            )
                        }
                    }
                },
                modifier = Modifier.padding(16.dp),
                label = { Text(text = "enter your name: ") },
                value = text5,
                onValueChange = { newValue ->
                    text5 = newValue
                },
                singleLine = true,
                maxLines = 1,
                visualTransformation = if (showPassword)
                    VisualTransformation.None
                else
                    PasswordVisualTransformation(mask = '*')
            )
        }
    }
}



