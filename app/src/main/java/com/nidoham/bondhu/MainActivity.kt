package com.nidoham.bondhu

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.nidoham.bondhu.ui.theme.BondhuTheme
import dagger.hilt.android.AndroidEntryPoint

/**
 * Main activity
 * Last updated: 2026-03-17
 */
@AndroidEntryPoint
class MainActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            BondhuTheme {
                // Your main app content
            }
        }
    }
}