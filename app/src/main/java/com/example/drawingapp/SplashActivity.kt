package com.example.drawingapp

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen

/**
 *  Loading screen using the AndroidX SplashScreen API.
 */
class SplashActivity : AppCompatActivity() {

    // Flag to control when to hide the splash screen
    private var keepSplashScreen = true

    override fun onCreate(savedInstanceState: Bundle?) {
        // Install the system-provided splash screen.
        val splashScreen = installSplashScreen()
        // Keep the splash screen visible until the condition returns false.
        splashScreen.setKeepOnScreenCondition { keepSplashScreen }
        super.onCreate(savedInstanceState)

        // Simulate initialization work by delaying for 2 seconds.
        Handler(Looper.getMainLooper()).postDelayed({
            // After initialization is complete, allow the splash screen to disappear.
            keepSplashScreen = false
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }, 2000)
    }
}