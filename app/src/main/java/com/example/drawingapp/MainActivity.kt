package com.example.drawingapp

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.navigation.fragment.NavHostFragment
import com.example.drawingapp.databinding.ActivityMainBinding

/**
 * Author: Clay Sandos, Noah Senesac, Minseo Kim
 * UIDs: u1461344, u1497967, u1430381
 * Course: CS4530 - Drawing App: Phase 2
 * Date: March 28, 2025
 *
 * MainActivity of the drawing app to:
 * - Display animated splash screen on first load
 * - Navigate to SplashFragment on first load
 * - Hold the VM to access all saved drawings data from database for DrawingListFragment composable list
 * - Navigate between fragments and set the current fragment title using navigation graph
 */
class MainActivity : AppCompatActivity() {
    private val activityMainBinding: ActivityMainBinding by lazy {
        ActivityMainBinding.inflate(layoutInflater)
    }
    // Boolean representing whether the user is authenticated in the community server
    var serverAuthentication = false

    // Get instance of VM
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
