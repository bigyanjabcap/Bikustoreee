package com.example.bikuuuuustoreeee.screen

import androidx.compose.foundation.Image
//import androidx.compose.foundation.R
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.example.bikuuuuustoreeee.R
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.example.bikuuuuustoreeee.AppUtil
import com.example.bikuuuuustoreeee.viewmdoel.AuthViewModel

@Composable
fun SignUpScreen(
    modifier: Modifier = Modifier,
    onSignup: (String, String, String) -> Unit,
    navController: NavHostController,
    authViewModel: AuthViewModel=viewModel()
) {
    var email by remember { mutableStateOf("") }
    var name by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var submitted by remember { mutableStateOf(false) }
    var isloading by remember { mutableStateOf(false) }


    val emailError = submitted && !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()
    val nameError = submitted && name.isBlank()
    val passError = submitted && password.length < 6

    val fieldColors = OutlinedTextFieldDefaults.colors(
        focusedBorderColor = Color(0xFF4A649A),
        focusedLabelColor = Color(0xFF4A649A),
        cursorColor = Color(0xFF4A649A),
        unfocusedBorderColor = Color(0xFF7C8496),
        focusedContainerColor = Color.Transparent,
        unfocusedContainerColor = Color.Transparent
    )

val context = LocalContext.current

    Surface(modifier = Modifier.fillMaxSize(), color = Color(0xFFF5F7FC)) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp, vertical = 40.dp)
                .imePadding(),
            horizontalAlignment = Alignment.Start
        ) {
            Text(
                text = "Hello there!",
                fontFamily = FontFamily.Monospace,
                fontWeight = FontWeight.Bold,
                fontSize = 28.sp
            )
            Spacer(Modifier.height(6.dp))
            Text(text = "Create an account", fontSize = 18.sp)

            Image(
                painter = painterResource(id = R.drawable.login_security_flat_illustration),
                contentDescription = "Woman next to a phone showing a login screen",
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .fillMaxWidth(0.8f)
                    .align(Alignment.CenterHorizontally)
                    .padding(vertical = 8.dp)
            )

            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Email address") },
                singleLine = true,
                isError = emailError,
                supportingText = { if (emailError) Text("Enter a valid email address") },
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Email,
                    imeAction = ImeAction.Next
                ),
                shape = RoundedCornerShape(8.dp),
                colors = fieldColors,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(8.dp))

            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Full name") },
                singleLine = true,
                isError = nameError,
                supportingText = { if (nameError) Text("Enter your full name") },
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                shape = RoundedCornerShape(8.dp),
                colors = fieldColors,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(8.dp))

            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                label = { Text("Password") },
                singleLine = true,
                isError = passError,
                supportingText = { if (passError) Text("Use at least 6 characters") },
                visualTransformation = PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Password,
                    imeAction = ImeAction.Done
                ),
                shape = RoundedCornerShape(8.dp),
                colors = fieldColors,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(24.dp))

            Button(
                onClick = {
                    isloading = true
                    submitted = true
                    val valid = !emailError && !nameError && !passError &&
                            email.isNotBlank() && name.isNotBlank() && password.length >= 6
                    if (valid) onSignup(email, name, password)
                    authViewModel.signup(email,name,password){sucess,errorMessage->
if (sucess){
    isloading =false
navController.navigate("login"){
    popUpTo("auth"){inclusive=true}
}
}
                         else{
                            isloading =false
AppUtil.showToast(context = context,"Something went wrong")
                        }
                    }

                },
                enabled = !isloading,
                shape = RoundedCornerShape(26.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4A649A)),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
            ) {
                Text(if (isloading) "Creating account" else "Sign Up", fontSize = 18.sp, fontWeight = FontWeight.Medium)
            }
        }
    }
}
