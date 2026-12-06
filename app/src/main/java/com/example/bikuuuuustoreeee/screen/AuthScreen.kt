package com.example.bikuuuuustoreeee.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.bikuuuuustoreeee.R
import androidx.compose.ui.tooling.preview.Preview



@Composable
fun AuthScreen(modifier: Modifier = Modifier){
    Column(modifier = modifier.fillMaxSize().padding(32.dp),
verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
        ){
        Image(painter = painterResource(id = R.drawable.biku),
            contentDescription = "Banner", modifier = Modifier.height(300.dp))

        Spacer(modifier = Modifier.height(20.dp))



    }

}


@Preview(showBackground = true, showSystemUi = true)
@Composable
fun AuthScreenPreview() {
    AuthScreen()
}