package com.codewithmandyal.contentresolverexample.screens

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun AppNavigation(modifier: Modifier = Modifier) {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "home",
        modifier = modifier
    ){
        composable("home"){
            HomeScreen(
                onContacts = {
                    navController.navigate("contacts")
                },
                onGallery = {
                    navController.navigate("gallery")
                }
            )
        }


        composable("contacts"){
            ContactsScreen()
        }

        composable("gallery"){
            GalleryScreen()
        }

    }
}