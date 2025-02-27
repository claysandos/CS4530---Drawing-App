package com.example.drawingapp

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.drawingapp.databinding.FragmentSplashBinding

/**
 * Author: Clay Sandos, Noah Senesac, Kim
 * UIDs: u1461344,
 * Course: CS4530 - Drawing App: Phase 1
 * Date: February 23, 2025
 *
 * SplashFragment class to:
 * - Display "Splash" screen on first load
 * - Navigate to DrawingListFragment on "Browse Drawings" button click
 * - Navigate to DrawingFragment on "New Drawing" button click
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