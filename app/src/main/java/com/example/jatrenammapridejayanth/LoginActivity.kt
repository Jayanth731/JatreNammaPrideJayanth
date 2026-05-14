package com.example.jatrenammapridejayanth

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.google.firebase.auth.FirebaseAuth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock

class LoginActivity : ComponentActivity() {

    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        auth = FirebaseAuth.getInstance()

        setContent {
            LoginScreen()
        }
    }

    @Composable
    fun LoginScreen() {

        var email by remember {
            mutableStateOf("")
        }

        var password by remember {
            mutableStateOf("")
        }

        val gradient = Brush.verticalGradient(
            colors = listOf(
                Color(0xFFF6F3FF),
                Color(0xFFEDE7FF)
            )
        )

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(gradient)
                .padding(20.dp),
            contentAlignment = Alignment.Center
        ) {

            Card(

                modifier = Modifier.fillMaxWidth(),

                shape = RoundedCornerShape(30.dp),

                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                ),

                elevation = CardDefaults.cardElevation(
                    defaultElevation = 10.dp
                )
            ) {

                Column(

                    modifier = Modifier.padding(24.dp),

                    horizontalAlignment = Alignment.CenterHorizontally

                ) {

                    Text(
                        text = "🎉",
                        fontSize = 60.sp
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = "Jatre – Namma Pride",
                        fontSize = 30.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF5B3FD0)
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = "AI Powered Festival Management",
                        color = Color.Gray,
                        fontSize = 15.sp
                    )

                    Spacer(modifier = Modifier.height(30.dp))

                    OutlinedTextField(

                        value = email,

                        onValueChange = {
                            email = it
                        },

                        modifier = Modifier.fillMaxWidth(),

                        shape = RoundedCornerShape(18.dp),

                        label = {
                            Text("Email Address")
                        },

                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Email,
                                contentDescription = null,
                                tint = Color(0xFF6C3BFF)
                            )
                        }
                    )

                    Spacer(modifier = Modifier.height(18.dp))

                    OutlinedTextField(

                        value = password,

                        onValueChange = {
                            password = it
                        },

                        modifier = Modifier.fillMaxWidth(),

                        shape = RoundedCornerShape(18.dp),

                        label = {
                            Text("Password")
                        },

                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Lock,
                                contentDescription = null,
                                tint = Color(0xFF6C3BFF)
                            )
                        }
                    )

                    Spacer(modifier = Modifier.height(28.dp))

                    Button(

                        onClick = {

                            auth.signInWithEmailAndPassword(
                                email,
                                password
                            )
                                .addOnCompleteListener { task ->

                                    if (task.isSuccessful) {

                                        Toast.makeText(
                                            this@LoginActivity,
                                            "Login Successful",
                                            Toast.LENGTH_SHORT
                                        ).show()

                                        startActivity(
                                            Intent(
                                                this@LoginActivity,
                                                MainActivity::class.java
                                            )
                                        )

                                        finish()

                                    } else {

                                        auth.createUserWithEmailAndPassword(
                                            email,
                                            password
                                        )
                                            .addOnCompleteListener { registerTask ->

                                                if (registerTask.isSuccessful) {

                                                    Toast.makeText(
                                                        this@LoginActivity,
                                                        "Account Created",
                                                        Toast.LENGTH_SHORT
                                                    ).show()

                                                    startActivity(
                                                        Intent(
                                                            this@LoginActivity,
                                                            MainActivity::class.java
                                                        )
                                                    )

                                                    finish()

                                                } else {

                                                    Toast.makeText(
                                                        this@LoginActivity,
                                                        registerTask.exception?.message,
                                                        Toast.LENGTH_LONG
                                                    ).show()
                                                }
                                            }
                                    }
                                }

                        },

                        modifier = Modifier
                            .fillMaxWidth()
                            .height(58.dp),

                        shape = RoundedCornerShape(18.dp),

                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF6C3BFF)
                        )

                    ) {

                        Text(
                            text = "Login / Register",
                            color = Color.White,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    OutlinedButton(

                        onClick = {

                            startActivity(
                                Intent(
                                    this@LoginActivity,
                                    MainActivity::class.java
                                )
                            )

                        },

                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp),

                        shape = RoundedCornerShape(18.dp)

                    ) {

                        Text(
                            text = "Continue as Guest",
                            color = Color(0xFF6C3BFF),
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(modifier = Modifier.height(18.dp))

                    Text(
                        text = "Experience Karnataka Culture Digitally",
                        color = Color.Gray,
                        fontSize = 13.sp
                    )
                }
            }
        }
    }
}