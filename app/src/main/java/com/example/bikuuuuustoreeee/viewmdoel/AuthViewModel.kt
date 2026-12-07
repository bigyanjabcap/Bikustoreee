package com.example.bikuuuuustoreeee.viewmdoel

import com.example.bikuuuuustoreeee.model.UserModel
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.google.firebase.firestore.firestore

class AuthViewModel {

    private val auth = Firebase.auth
    private val firestore = Firebase.firestore


    fun signup(email: String,name: String,password: String,onResult:(Boolean, String?)-> Unit){
auth.createUserWithEmailAndPassword(email, password).addOnCompleteListener {
    if (it.isSuccessful){
        var userID = it.result?.user?.uid
val userModel = UserModel(name,email,userID!!)
        firestore.collection("users").document(userID).set(userModel).addOnCompleteListener { dbTask->
            if (dbTask.isSuccessful){
                onResult(true,null)
            }
            else{
                onResult(false,"Something went wtong")
            }
        }
    }
    else{
        onResult(false,it.exception?.localizedMessage)
    }
}
    }

    fun login(){

    }
}