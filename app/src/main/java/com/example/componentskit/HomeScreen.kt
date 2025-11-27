package com.example.componentskit

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AdsClick
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.CheckBox
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Face
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.Inbox
import androidx.compose.material.icons.filled.LinearScale
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Pages
import androidx.compose.material.icons.filled.RadioButtonChecked
import androidx.compose.material.icons.filled.SpaceBar
import androidx.compose.material.icons.filled.SwitchLeft
import androidx.compose.material.icons.filled.VerticalAlignBottom
import androidx.compose.material.icons.filled.WifiProtectedSetup
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navHostController: NavHostController) {
    Scaffold(

        topBar = {
            TopAppBar(title = { Text("Components kit") })
        }

    ) { paddingValues ->

        Column(
            modifier = Modifier
                .padding(paddingValues)
                .verticalScroll(
                    rememberScrollState()
                )
        ) {
            Text("Home Screen")
            ItemComponent(
                name = "Text",

                Icons.Default.Edit,
                Modifier.clickable {
                    navHostController.navigate("text")
                }
            )
            ItemComponent(
                name = "Icons",

                Icons.Default.Face,
                Modifier.clickable {
                    navHostController.navigate("icon")
                }
            )
            ItemComponent(
                name = "Buttons",
                Icons.Default.AdsClick,
                Modifier.clickable {
                    navHostController.navigate("button")
                }

            )
            ItemComponent(
                name = "TextField",
                Icons.Default.SpaceBar,
                Modifier.clickable {
                    navHostController.navigate("textfield")
                }

            )
            ItemComponent(
                name = "CheckBox",
                Icons.Default.CheckBox,
                Modifier.clickable {
                    navHostController.navigate("checkbox")
                }

            )
            ItemComponent(
                name = "Switch",
                Icons.Default.SwitchLeft,
                Modifier.clickable {
                    navHostController.navigate("switch")
                }

            )
            ItemComponent(
                name = "Radio button",
                Icons.Default.RadioButtonChecked,
                Modifier.clickable {
                    navHostController.navigate("radios")
                }

            )
            ItemComponent(
                name = "Image button",
                Icons.Default.Image,
                Modifier.clickable {
                    navHostController.navigate("image")
                }
            )

            ItemComponent(
                name = "Indicator lineal & circle",
                Icons.Default.WifiProtectedSetup,
                Modifier.clickable {
                    navHostController.navigate("indicators")
                }
            )

            ItemComponent(
                name = "Badge & BadgeBox",
                Icons.Default.Notifications,
                Modifier.clickable {
                    navHostController.navigate("badge")
                }
            )

            ItemComponent(
                name = "Slider",
                Icons.Default.LinearScale,
                Modifier.clickable {
                    navHostController.navigate("slider")
                }
            )

            ItemComponent(
                name = "Dropdown",
                Icons.Default.ArrowDropDown,
                Modifier.clickable {
                    navHostController.navigate("dropdown")
                }
            )

            ItemComponent(
                name = "Cards",
                Icons.Default.Inbox,
                Modifier.clickable {
                    navHostController.navigate("card")
                }
            )

            ItemComponent(
                name = "Pager",
                Icons.Default.Pages,
                Modifier.clickable {
                    navHostController.navigate("page")
                }
            )

            ItemComponent(
                name = "BottomAppBar",
                Icons.Default.VerticalAlignBottom,
                Modifier.clickable {
                    navHostController.navigate("bottom")
                }
            )

            ItemComponent(
                name = "Drawer",
                Icons.Default.Menu,
                Modifier.clickable {
                    navHostController.navigate("drawer")
                }
            )
        }
    }
}