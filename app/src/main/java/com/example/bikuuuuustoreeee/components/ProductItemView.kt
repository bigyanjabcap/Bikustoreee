package com.example.bikuuuuustoreeee.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.google.apps.card.v1.Columns


@Composable
fun ProductItemView(modifier: Modifier = Modifier,productModel: ProductModel) {
    Spacer(modifier = Modifier.height(20.dp))
    Column (modifier = modifier.padding(top = 30.dp)){
        AsyncImage(
            model = productModel.images.firstOrNull(),
            contentDescription = productModel.title,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(1f))

        Text(text = productModel.title, fontWeight = FontWeight.Bold, maxLines = 1, overflow = TextOverflow.Ellipsis,
            modifier = Modifier.padding(8.dp))

    }
}