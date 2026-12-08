package com.example.bikuuuuustoreeee.viewmdoel
/*
import com.example.bikuuuuustoreeee.model.UserModel
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.google.firebase.firestore.firestore
import com.google.firebase.auth.FirebaseAuth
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

 */

import androidx.lifecycle.ViewModel
import com.example.bikuuuuustoreeee.model.UserModel
import com.google.android.gms.tasks.Task
import com.google.firebase.auth.AuthResult
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class AuthViewModel : ViewModel() {

    private val auth: FirebaseAuth = FirebaseAuth.getInstance()
    private val firestore: FirebaseFirestore = FirebaseFirestore.getInstance()

    fun signup(
        email: String,
        name: String,
        password: String,
        onResult: (Boolean, String?) -> Unit
    ) {
        auth.createUserWithEmailAndPassword(email, password)
            .addOnCompleteListener { task: Task<AuthResult> ->
                if (task.isSuccessful) {
                    val userId = task.result?.user?.uid
                    if (userId != null) {
                        val userModel = UserModel(name, email, userId)
                        firestore.collection("users").document(userId).set(userModel)
                            .addOnCompleteListener { dbTask ->
                                if (dbTask.isSuccessful) {
                                    onResult(true, null)
                                } else {
                                    onResult(false, "Something went wrong")
                                }
                            }
                    } else {
                        onResult(false, "User ID not found")
                    }
                } else {
                    onResult(false, task.exception?.localizedMessage)
                }
            }
    }


    fun login(
        email: String,
        password: String,
        onResult: (Boolean, String?) -> Unit
    ) {
        auth.signInWithEmailAndPassword(email, password)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    onResult(true, null)
                } else {
                    onResult(false, task.exception?.localizedMessage)
                }
            }
    }
}