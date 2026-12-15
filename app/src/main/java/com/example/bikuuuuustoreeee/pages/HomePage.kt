package com.example.bikuuuuustoreeee.pages

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.bikuuuuustoreeee.components.BannerView
import com.example.bikuuuuustoreeee.components.HeaderView


@Composable
fun HomePage(modifier: Modifier = Modifier) {
    Column(modifier = modifier.fillMaxSize()) {
        HeaderView(modifier)
        Spacer(modifier = Modifier.height(20.dp))
        BannerView(modifier)
    }
}