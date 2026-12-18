package com.example.bikuuuuustoreeee.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import com.example.bikuuuuustoreeee.model.CategoryModel
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore

@Composable
fun CategoriesView(modifier: Modifier = Modifier) {

val catergoryList = remember {
    mutableStateOf<List<CategoryModel>>(emptyList())

}
    LaunchedEffect(Unit) {
        Firebase.firestore.collection("data").document("stock").collection("categories").get()
            .addOnSuccessListener(){

            }
    }

}