package com.example.drawingapp

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import com.example.drawingapp.databinding.FragmentSplashBinding

/**
 * Author: Clay Sandos, Noah Senesac, Minseo Kim
 * UIDs: u1461344, u1497967, u1430381
 * Course: CS4530 - Drawing App: Phase 2
 * Date: March 28, 2025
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
            findNavController().navigate(R.id.action_splashFragment_to_drawingListFragment)
        }

        // NewDrawing button listener to navigate to DrawingFragment()
        splashBinding.newDrawing.setOnClickListener {
            // Navigate to DrawingFragment
            findNavController().navigate(R.id.action_splashFragment_to_drawingFragment)
        }

        // Inflate the layout for this fragment
        return splashBinding.root
    }
}