package com.example.bikuuuuustoreeee.screen


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavHostController
import com.example.bikuuuuustoreeee.pages.CartPage
import com.example.bikuuuuustoreeee.pages.FavoritePage
import com.example.bikuuuuustoreeee.pages.HomePage
import com.example.bikuuuuustoreeee.pages.ProfilePage
import com.google.firebase.Firebase
import com.google.firebase.auth.auth

@Composable
fun HomeScreen(modifier: Modifier = Modifier,navController: NavHostController) {


    val navItemList = listOf(
        NavItem("Home", Icons.Default.Home),
        NavItem("Cart", Icons.Default.Favorite),
        NavItem("Profile", Icons.Default.ShoppingCart),
        NavItem("Profile", Icons.Default.Person)
    )

    var selectedindex by remember {
        mutableStateOf(0)
    }
    Scaffold(
        bottomBar = {
            NavigationBar {
                navItemList.forEachIndexed { index, navItem ->
                    NavigationBarItem(
                        selected = index == selectedindex,
                        onClick = { selectedindex=index},
                        icon = {
                            Icon(imageVector = navItem.icon, contentDescription =navItem.label)
                        },
                        label = {
                            Text(text = navItem.label)
                        }
                        )
                }
            }
        }

    )
    {
        ContentScreen(modifier.padding(it),selectedindex)
    }
}

@Composable
fun ContentScreen(modifier: Modifier= Modifier,selectedIndex: Int){
when(selectedIndex){
    0-> HomePage()
    1-> CartPage()
    2-> ProfilePage()
    3-> FavoritePage()
}
}


data class NavItem(val label: String,val icon: ImageVector)

