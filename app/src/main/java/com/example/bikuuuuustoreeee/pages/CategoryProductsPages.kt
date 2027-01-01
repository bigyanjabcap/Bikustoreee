package com.example.bikuuuuustoreeee.pages

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.bikuuuuustoreeee.components.ProductItemView
import com.example.bikuuuuustoreeee.components.ProductModel
import com.example.bikuuuuustoreeee.model.CategoryModel
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore
import java.nio.file.WatchEvent
import kotlin.collections.emptyList

@Composable
fun CategoryProductPage(modifier: Modifier = Modifier,categoryId: String) {

    val ProductModelList = remember {
        mutableStateOf<List<ProductModel>>(emptyList())

    }
    LaunchedEffect(Unit) { //this is code of firebase where we extract the information
        Firebase.firestore.collection("data").document("stock").collection("products").
        whereEqualTo("category",categoryId)
            .get().addOnCompleteListener{
                if (it.isSuccessful) {
                    val resultList = it.result.documents.mapNotNull { doc->
                        doc.toObject(ProductModel::class.java)

                    }
                    ProductModelList.value=resultList

                }
            }
    }

    LazyColumn(modifier = Modifier.fillMaxWidth().padding(16.dp)){
items(ProductModelList.value.chunked(2)){ rowItems->

    Row {
        rowItems.forEach {
            ProductItemView(productModel = it, modifier = Modifier.weight(1f))
        }
        if (rowItems.size==1){
Spacer(modifier = Modifier.weight(1f))
        }
    }
}
    }

}