package com.example.componentskit.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DropdownScreen(navHostController: NavHostController) {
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
                    Text(text = "Dropdown screen")
                }
            )
        }
    ) {
        Column(
            modifier = Modifier
                .padding(it)
        ) {
            var valueText by remember { mutableStateOf("") }
            var expandedDropdown by remember { mutableStateOf(false) }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {

                TextField(
                    label = { Text("Select option") },
                    modifier = Modifier
                        .fillMaxWidth(),
                    value = valueText,
                    onValueChange = {},
                    trailingIcon = {
                        IconButton(onClick = { expandedDropdown = true }) {
                            Icon(
                                imageVector = Icons.Default.ArrowDropDown,
                                contentDescription = "Arrow dropdown"
                            )
                        }
                    }
                )
                DropdownMenu(
                    modifier = Modifier.fillMaxWidth(fraction = .9f),
                    expanded = expandedDropdown,
                    onDismissRequest = { },
                ) {
                    DropdownMenuItem(
                        text = { Text(text = "Option 1") },
                        onClick = {
                            valueText = "Option 1"
                            expandedDropdown = false
                        })
                    DropdownMenuItem(
                        text = { Text(text = "Option 2") },
                        onClick = {
                            valueText = "Option 2"
                            expandedDropdown = false
                        })
                    DropdownMenuItem(
                        text = { Text(text = "Option 3") },
                        onClick = {
                            valueText = "Option 3"
                            expandedDropdown = false
                        })
                }
            }
        }
    }
}

