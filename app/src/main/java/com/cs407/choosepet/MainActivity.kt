package com.cs407.choosepet

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.cs407.choosepet.ui.view.CardView
import com.cs407.choosepet.ui.theme.ChoosepetTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ChoosepetTheme {
                CardView()   // 🚀 show our custom pet chooser screen
            }
        }
    }
}
