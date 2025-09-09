package com.example.belajardb

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.belajardb.ui.screen.HomeScreen
import com.example.belajardb.ui.screen.LoginUi
import com.example.belajardb.ui.screen.RegisterScreen
import com.example.belajardb.ui.theme.BelajarDbTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            BelajarDbTheme {
                LoginUi(
                    onLoginClick = {
                        startActivity(Intent(this, HomeScreen::class.java))
                        finish()
                    },
                    onGoToRegist = {
                        startActivity(Intent(this, RegisterScreen::class.java))
                    }
                )
            }
        }
    }
}
