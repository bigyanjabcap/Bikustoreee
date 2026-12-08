package com.example.bikuuuuustoreeee

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.bikuuuuustoreeee.screen.AuthScreen
import com.example.bikuuuuustoreeee.screen.HomeScreen
import com.example.bikuuuuustoreeee.screen.LoginScreen
import com.example.bikuuuuustoreeee.screen.SignUpScreen

@Composable
fun AppNavigation(modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "auth") {
        composable("auth"){
            AuthScreen(modifier,navController)
        }

        composable("login"){
            LoginScreen(modifier,onSignup = { email, password ->{} },navController)
        }


        composable("signup"){
            SignUpScreen(modifier, onSignup = { email, name, password ->{}},navController)
        }
        composable("home") {
            HomeScreen(modifier)
        }

    }

}
