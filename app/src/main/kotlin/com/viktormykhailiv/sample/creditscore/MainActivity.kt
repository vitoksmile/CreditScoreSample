package com.viktormykhailiv.sample.creditscore

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.viktormykhailiv.sample.creditscore.overview.CreditScoreScreen
import com.viktormykhailiv.sample.creditscore.theme.AppTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            AppTheme {
                CreditScoreScreen()
            }
        }
    }
}
