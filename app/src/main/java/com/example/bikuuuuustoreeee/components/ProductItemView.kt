package com.example.bikuuuuustoreeee.components

import android.R
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.google.apps.card.v1.Card
import com.google.apps.card.v1.Columns


@Composable
fun ProductItemView(modifier: Modifier = Modifier,productModel: ProductModel) {
    Card(modifier = modifier.padding(15.dp), shape = RoundedCornerShape(12.dp), elevation =
        CardDefaults.cardElevation(8.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
        Column(modifier = Modifier.padding(12.dp)) {
            AsyncImage(
                model = productModel.images.firstOrNull(),
                contentDescription = productModel.title,
                contentScale = ContentScale.Crop,
                modifier = Modifier.padding(10.dp)
                    .fillMaxWidth()
                    .aspectRatio(1f)
            )

            Text(
                text = productModel.title,
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.padding(8.dp)
            )

        }
    }
}