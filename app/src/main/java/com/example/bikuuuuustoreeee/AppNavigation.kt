package com.example.bikuuuuustoreeee

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.bikuuuuustoreeee.pages.CategoryProductPage
import com.example.bikuuuuustoreeee.screen.AuthScreen
import com.example.bikuuuuustoreeee.screen.HomeScreen
import com.example.bikuuuuustoreeee.screen.LoginScreen
import com.example.bikuuuuustoreeee.screen.SignUpScreen
import com.google.firebase.Firebase
import com.google.firebase.auth.auth

@Composable
fun AppNavigation(modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    GlobalNavigation.navController = navController
    val loogedin = Firebase.auth.currentUser!=null
    val firstpage = if (loogedin) "home" else "auth"
    NavHost(navController = navController, startDestination = firstpage) {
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
            HomeScreen(modifier,navController)
        }

        composable("category/{categoryId}"){
            val categoryId = it.arguments?.getString("categoryId")
            CategoryProductPage(modifier,categoryId?:"")
        }
    }

}

object GlobalNavigation {
    lateinit var navController: NavHostController
}
