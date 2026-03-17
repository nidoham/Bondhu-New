package com.nidoham.bondhu.presentation.screen.splash

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.nidoham.bondhu.R
import com.nidoham.bondhu.ui.theme.BondhuTheme
import kotlinx.coroutines.delay

/**
 * Splash screen with custom PNG logo and developer credit
 * Auto-navigates after delay
 * Last updated: 2026-03-17
 */

private const val SPLASH_DURATION_MS = 2500L
private val LOGO_SIZE = 140.dp

@Composable
fun SplashScreen(
    onSplashComplete: () -> Unit = {}
) {
    LaunchedEffect(Unit) {
        delay(SPLASH_DURATION_MS)
        onSplashComplete()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentAlignment = Alignment.Center
    ) {
        // Center Content - Logo & App Name
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Custom PNG Logo
            Image(
                painter = painterResource(id = R.drawable.ic_launcher),
                contentDescription = "Bondhu Logo",
                modifier = Modifier.size(LOGO_SIZE)
            )
        }

        // Developer Credit - Bottom
        Column(
            modifier = Modifier.align(Alignment.BottomCenter),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Developed by",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Text(
                text = "nidoham",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.SemiBold
            )

            Spacer(modifier = Modifier.height(40.dp))
        }
    }
}

@Preview(showSystemUi = true)
@Composable
private fun SplashScreenPreview() {
    BondhuTheme {
        SplashScreen()
    }
}

@Preview(showSystemUi = true)
@Composable
private fun SplashScreenDarkPreview() {
    BondhuTheme(darkTheme = true) {
        SplashScreen()
    }
}