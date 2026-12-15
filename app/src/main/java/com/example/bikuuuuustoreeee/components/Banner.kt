package com.example.bikuuuuustoreeee.components

import android.R
import android.util.Log
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.firestore
import com.tbuonomo.viewpagerdotsindicator.DotsIndicator
import com.tbuonomo.viewpagerdotsindicator.compose.DotsIndicator
import com.tbuonomo.viewpagerdotsindicator.compose.model.DotGraphic
import com.tbuonomo.viewpagerdotsindicator.compose.type.SpringIndicatorType

@Composable
fun BannerView(modifier: Modifier = Modifier) {

    var bannerlist by remember {
        mutableStateOf<List<String>>(emptyList())
    }
    LaunchedEffect(Unit) {
        Firebase.firestore.collection("data").document("banners").get()
            .addOnSuccessListener { doc ->
                bannerlist = (doc.get("urls") as? List<*>)?.filterIsInstance<String>().orEmpty()
                Log.d("Banner", "URLs: $bannerlist")
            }
            .addOnFailureListener { Log.e("Banner", "Firestore failed", it) }
    }
        Column(modifier = modifier) {

            val pagerState = rememberPagerState(0) {
                bannerlist.size
            }
            HorizontalPager(state = pagerState, pageSpacing = 24.dp) {
                AsyncImage(
                    model = bannerlist[it],
                    contentDescription = "Banner image",
                    contentScale = ContentScale.Crop,
                    onError = { state -> Log.e("Banner", "Image failed", state.result.throwable) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(2f).padding(10.dp)
                        .clip(RoundedCornerShape(16.dp))
                )
            }
            Spacer(modifier = Modifier.padding(10.dp))

            DotsIndicator(
                dotCount = bannerlist.size,
                type = SpringIndicatorType(
                    dotsGraphic = DotGraphic(
                        size = 16.dp,
                        borderWidth = 2.dp,
                        borderColor = MaterialTheme.colorScheme.primary,
                        color = Color.Transparent
                    ),
                    selectorDotGraphic = DotGraphic(
                        size = 14.dp,
                        color = MaterialTheme.colorScheme.primary
                    )
                ),
                pagerState = pagerState
            )
        }

}