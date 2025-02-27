package com.example.drawingapp

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.fragment.app.Fragment
import com.example.drawingapp.databinding.ActivityMainBinding

/**
 * MainActivity of the drawing app.
 * Displays 2 rows of pictures with thumbnails and button to edit, remove, or share them.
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
     * Function to set current fragment and update fragment title text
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