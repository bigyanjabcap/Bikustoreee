package com.example.bikuuuuustoreeee.pages

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.bikuuuuustoreeee.components.BannerView
import com.example.bikuuuuustoreeee.components.CategoriesView
import com.example.bikuuuuustoreeee.components.HeaderView


@Composable
fun HomePage(modifier: Modifier = Modifier) {
    Column(modifier = modifier.fillMaxSize()) {
        HeaderView(modifier)
        Spacer(modifier = Modifier.height(20.dp))
        BannerView(modifier)
        Text(
            text = "Categories",
            modifier = modifier.padding(horizontal = 16.dp, vertical = 8.dp),
            color = MaterialTheme.colorScheme.onBackground,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 0.5.sp,
        )

        CategoriesView()
    }
}