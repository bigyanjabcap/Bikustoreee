package com.example.bikuuuuustoreeee.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun HeaderView(modifier: Modifier = Modifier) {
    LaunchedEffect(Unit) {

    }
    Column(modifier = modifier.padding(20.dp)) {
        Text(text = "welcome")
    }
}