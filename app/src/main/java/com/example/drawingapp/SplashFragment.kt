package com.example.drawingapp

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.example.drawingapp.databinding.FragmentDrawingBinding
import com.example.drawingapp.databinding.FragmentSplashBinding

/**
 *
 *
 *
 */
class SplashFragment : Fragment(R.layout.fragment_splash) {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        // Access to MainActivity navigation function
        val mainActivity = activity as? MainActivity

        // Get inflated fragment view binding
        val splashBinding = FragmentSplashBinding.inflate(inflater, container, false)

        // BrowseDrawings button listener to navigate to DrawingListFragment()
        splashBinding.browseDrawing.setOnClickListener {
            // Navigate to DrawingListFragment
            mainActivity?.navigateFragment(DrawingListFragment(), "Drawings")
        }

        // NewDrawing button listener to navigate to DrawingFragment()
        splashBinding.newDrawing.setOnClickListener {
            // Navigate to DrawingFragment
            mainActivity?.navigateFragment(DrawingFragment(), "Draw")
        }

        // Inflate the layout for this fragment
        return splashBinding.root
    }
}