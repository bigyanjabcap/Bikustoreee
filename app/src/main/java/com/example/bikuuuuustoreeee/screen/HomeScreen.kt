package com.example.bikuuuuustoreeee.screen


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import com.google.firebase.Firebase
import com.google.firebase.auth.auth

@Composable
fun HomeScreen(modifier: Modifier = Modifier,navController: NavHostController) {

    Scaffold(bottomBar = {NavigationBar() {
NavigationBarItem(selected = false, onClick = {}, icon = {
Icon(imageVector = Icons.Default.ShoppingCart, contentDescription ="Cart")

}, label = { Text(text = "Cart") })

        NavigationBarItem(selected = false, onClick = {}, icon = {
            Icon(imageVector = Icons.Default.ShoppingCart, contentDescription ="Cart")

        }, label = { Text(text = "Cart") })

        NavigationBarItem(selected = false, onClick = {}, icon = {
            Icon(imageVector = Icons.Default.ShoppingCart, contentDescription ="Cart")

        }, label = { Text(text = "Cart") })
    }})


    {
        ContentScreen(modifier.padding(it))
    }
}

@Composable
fun ContentScreen(modifier: Modifier= Modifier){

}


