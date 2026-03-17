package com.nidoham.bondhu

import android.app.Application
import dagger.hilt.android.HiltAndroidApp
import timber.log.Timber

/**
 * Application class for Bondhu app
 * Initializes global dependencies
 * Last updated: 2026-03-17
 */
@HiltAndroidApp
class BondhuApplication : Application() {

    override fun onCreate() {
        super.onCreate()

        // Initialize Timber for logging
        if (BuildConfig.DEBUG) {
            Timber.plant(Timber.DebugTree())
        }

        Timber.d("BondhuApplication initialized")
    }
}