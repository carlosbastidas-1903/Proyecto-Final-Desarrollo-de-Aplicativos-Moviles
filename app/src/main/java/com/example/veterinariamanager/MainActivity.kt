package com.example.veterinariamanager

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.veterinariamanager.ui.theme.VeterinariaManagerTheme
import com.example.veterinariamanager.view.NavView

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            VeterinariaManagerTheme {
                NavView()
            }
        }
    }
}