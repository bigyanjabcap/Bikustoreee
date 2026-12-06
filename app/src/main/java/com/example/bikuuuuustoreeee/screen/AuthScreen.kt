package com.example.bikuuuuustoreeee.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.bikuuuuustoreeee.R
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController


@Composable
fun AuthScreen(modifier: Modifier = Modifier, navController: NavHostController){
    Column(modifier = modifier.fillMaxSize().padding(32.dp),
verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
        ){
        Image(painter = painterResource(id = R.drawable.biku),
            contentDescription = "Banner", modifier = Modifier.height(300.dp))

        Spacer(modifier = Modifier.height(20.dp))

        Text(text = "Welcome to Bikuuuuustore", style = TextStyle(fontSize = 30.sp,
            fontFamily = FontFamily.Monospace, fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center ))

        Spacer(modifier=Modifier.height(20.dp))

        Text(text = "Best Ecommerce application with best price",
            style = TextStyle(fontSize = 20.sp,
            fontFamily = FontFamily.Monospace, fontWeight = FontWeight.SemiBold,
            textAlign = TextAlign.Center ))

        Spacer(modifier=Modifier.height(40.dp))

        Button(onClick = {navController.navigate("login")}, modifier = Modifier.fillMaxWidth()) {
            Text(text = "Login", style = TextStyle(fontSize = 20.sp,
                fontFamily = FontFamily.Monospace, fontWeight = FontWeight.SemiBold,
                textAlign = TextAlign.Center ))

        }

        Spacer(modifier=Modifier.height(40.dp))

        OutlinedButton(onClick = {navController.navigate("signup")},
            modifier = Modifier.fillMaxWidth()) {
            Text(text = "Sign Up", style = TextStyle(fontSize = 20.sp,
                fontFamily = FontFamily.Monospace, fontWeight = FontWeight.SemiBold,
                textAlign = TextAlign.Center ))

        }

    }

}


@Preview(showBackground = true, showSystemUi = true)
@Composable
fun AuthScreenPreview() {
    val navController = rememberNavController()
    AuthScreen(navController = navController)
}
