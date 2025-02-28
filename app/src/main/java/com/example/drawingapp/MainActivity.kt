package com.example.drawingapp

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.fragment.app.Fragment
import com.example.drawingapp.databinding.ActivityMainBinding

/**
 * Author: Clay Sandos, Noah Senesac, Kim
 * UIDs: u1461344,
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
        ActivityMainBinding.inflate(
            layoutInflater
        )
    }

    // Obtain ViewModel instance
    val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()

        super.onCreate(savedInstanceState)

        // Navigate to SplashFragment initially
        navigateFragment(SplashFragment(), "Picasso App")

        // Set the content view to the main screen layout
        setContentView(activityMainBinding.root)
    }

    /**
     * Method to set current fragment and update current fragment title text
     *
     * @param fragment - fragment to navigate to
     * @param fragmentName - fragment title to set
     */
    fun navigateFragment(fragment: Fragment, fragmentName: String) {
        supportFragmentManager.beginTransaction().apply {
            replace(R.id.fragmentFrame, fragment)
            commit()
        }
        activityMainBinding.fragmentTitle.text = fragmentName
    }
}