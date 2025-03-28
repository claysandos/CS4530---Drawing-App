package com.example.drawingapp

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupActionBarWithNavController
import com.example.drawingapp.databinding.ActivityMainBinding

/**
 * Author: Clay Sandos, Noah Senesac, Kim
 * UIDs: u1461344, u1497967,
 * Course: CS4530 - Drawing App: Phase 1
 * Date: February 23, 2025
 *
 * MainActivity of the drawing app to:
 * - Display animated splash screen on first load
 * - Navigate to SplashFragment on first load
 * - Hold the VM to store all saved drawing data for the DrawingListFragment recycler view
 * - Navigate between fragments and set the current fragment title
 */
class MainActivity : AppCompatActivity() {
    private val activityMainBinding: ActivityMainBinding by lazy {
        ActivityMainBinding.inflate(layoutInflater)
    }

    // Obtain ViewModel instance
    val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)
        setContentView(activityMainBinding.root)

        // Set up nav logic
        val navHostFragment = supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        val navController = navHostFragment.navController

        // update fragment title based on destination
        navController.addOnDestinationChangedListener { _, destination, _ ->
            activityMainBinding.fragmentTitle.text = destination.label
        }
    }

    // Handle Up button behavior
    override fun onSupportNavigateUp(): Boolean {
        val navHostFragment =
            supportFragmentManager.findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        val navController = navHostFragment.navController
        return navController.navigateUp() || super.onSupportNavigateUp()
    }
}
