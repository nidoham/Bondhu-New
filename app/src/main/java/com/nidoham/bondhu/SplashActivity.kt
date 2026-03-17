package com.nidoham.bondhu

import android.content.Intent
import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.nidoham.bondhu.presentation.screen.splash.SplashScreen
import com.nidoham.bondhu.ui.theme.BondhuTheme

/**
 * Splash activity - entry point
 * Extends BaseActivity for global settings
 * Last updated: 2026-03-17
 */
class SplashActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            var isLoading by remember { mutableStateOf(true) }

            BondhuTheme {
                if (isLoading) {
                    SplashScreen(
                        onSplashComplete = {
                            isLoading = false
                            navigateToMain()
                        }
                    )
                }
            }
        }
    }

    private fun navigateToMain() {
        startActivity(Intent(this, MainActivity::class.java))
        finish()
    }
}