package com.example.jatrenammapridejayanth

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import kotlinx.coroutines.delay

class SplashActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContent {

            LaunchedEffect(Unit) {

                delay(800)

                startActivity(
                    Intent(
                        this@SplashActivity,
                        LoginActivity::class.java
                    )
                )

                finish()
            }

            Image(
                painter = painterResource(
                    id = R.drawable.jatre_logo
                ),

                contentDescription = null,

                modifier = Modifier.fillMaxSize(),

                contentScale = ContentScale.FillBounds
            )
        }
    }
}