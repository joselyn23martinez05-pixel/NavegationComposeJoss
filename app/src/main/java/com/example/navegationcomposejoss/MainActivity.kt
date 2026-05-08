package com.example.navegationcomposejoss

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.navegationcomposejoss.navigation.AppNavigation
import com.example.navegationcomposejoss.ui.theme.NavegationComposeJossTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            NavegationComposeJossTheme {
                AppNavigation()
            }
        }
    }
}