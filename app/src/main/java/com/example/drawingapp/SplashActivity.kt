package com.example.drawingapp

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import android.widget.Button

/**
 *  Loading screen using the AndroidX SplashScreen API.
 */
class SplashActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        // Install the system-provided splash screen.
        installSplashScreen()
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        // Button to open MainActivity
        findViewById<Button>(R.id.browseDrawing).setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
        }

        // Button to open DrawingActivity
        findViewById<Button>(R.id.newDrawing).setOnClickListener {
            startActivity(Intent(this, DrawingActivity::class.java))
        }
    }
}
