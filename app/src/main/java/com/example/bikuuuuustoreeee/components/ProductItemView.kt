package com.example.bikuuuuustoreeee.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import coil3.compose.AsyncImage
import com.google.apps.card.v1.Columns


@Composable
fun ProductItemView(modifier: Modifier = Modifier,productModel: ProductModel) {
    Column {
        AsyncImage(
            model = productModel.images.firstOrNull(),
            contentDescription = productModel.title,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(1f))

    }
}