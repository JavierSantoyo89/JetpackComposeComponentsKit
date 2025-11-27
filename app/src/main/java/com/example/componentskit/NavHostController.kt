package com.example.componentskit

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.componentskit.components.BadgeScreen
import com.example.componentskit.components.BottomAppBarScreen
import com.example.componentskit.components.ButtonsScreen
import com.example.componentskit.components.CardScreen
import com.example.componentskit.components.Checkboxscreen
import com.example.componentskit.components.DrawerScreen
import com.example.componentskit.components.DropdownScreen
import com.example.componentskit.components.IconsScreen
import com.example.componentskit.components.ImageScreen
import com.example.componentskit.components.IndicatorsScreen
import com.example.componentskit.components.PagerScreen
import com.example.componentskit.components.RadiosScreen
import com.example.componentskit.components.SliderScreen
import com.example.componentskit.components.SwitchScreen
import com.example.componentskit.components.TextFieldsScreen
import com.example.componentskit.components.TextScreen

@Composable
fun NavHostController(


) {
    val navHostController = rememberNavController()

    NavHost(navController = navHostController, startDestination = "Home") {
        composable("Home") { HomeScreen(navHostController) }
        composable(route = "text") { TextScreen(navHostController) }
        composable(route = "icon") { IconsScreen(navHostController) }
        composable(route = "button") { ButtonsScreen(navHostController) }
        composable(route = "textfield") { TextFieldsScreen(navHostController) }
        composable(route = "checkbox") { Checkboxscreen(navHostController) }
        composable(route = "switch") { SwitchScreen(navHostController) }
        composable(route = "radios") { RadiosScreen(navHostController) }
        composable(route = "image") { ImageScreen(navHostController) }
        composable(route = "indicators") { IndicatorsScreen(navHostController) }
        composable(route = "badge") { BadgeScreen(navHostController) }
        composable(route = "slider") { SliderScreen(navHostController) }
        composable(route = "dropdown") { DropdownScreen(navHostController) }
        composable(route = "card") { CardScreen(navHostController) }
        composable(route = "page") { PagerScreen(navHostController) }
        composable(route = "bottom") { BottomAppBarScreen(navHostController) }
        composable(route = "drawer") { DrawerScreen(navHostController) }
    }

}

