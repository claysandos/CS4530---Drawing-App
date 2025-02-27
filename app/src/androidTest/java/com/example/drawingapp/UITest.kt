package com.example.drawingapp

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import androidx.test.rule.ActivityTestRule
import org.junit.Rule
import org.junit.Test

/**
 * Author: Clay Sandos, Noah Senesac, Kim
 * UIDs: u1461344,
 * Course: CS4530 - Drawing App: Phase 1
 * Date: February 23, 2025
 *
 * UITest class to test navigation of the UI
 */
class UITest {
    @get:Rule
    var activityScenarioRule = ActivityTestRule(MainActivity::class.java)

    @Test
    fun fragmentTitleOnLaunch() {
        // Check that fragment title displays correctly on launch
        onView(withId(R.id.fragmentTitle)).check(matches(withText("Picasso App")))
    }

    @Test
    fun splashFragmentNewNavigation(){
        // Click "new" button
        onView(withId(R.id.newDrawing)).perform(click())
        // Check that fragment title displays correct new fragment title (navigated to fragment)
        onView(withId(R.id.fragmentTitle)).check(matches(withText("Draw")))
    }

    @Test
    fun splashFragmentBrowseNavigation(){
        // Click "Browse Drawings" button
        onView(withId(R.id.browseDrawing)).perform(click())
        // Check that fragment title displays correct new fragment title (navigated to fragment)
        onView(withId(R.id.fragmentTitle)).check(matches(withText("Drawings")))
    }

    @Test
    fun drawingFragmentBackNavigation(){
        // Click "new" button
        onView(withId(R.id.newDrawing)).perform(click())
        // Click canvas
        onView(withId(R.id.backButton)).perform(click())
        // Check that fragment title displays correct new fragment title (navigated to fragment)
        onView(withId(R.id.fragmentTitle)).check(matches(withText("Drawings")))
    }

    @Test
    fun drawingListFragmentNewNavigation(){
        // Click "Browse Drawings" button
        onView(withId(R.id.browseDrawing)).perform(click())
        // Click "new" button
        onView(withId(R.id.newButton)).perform(click())
        // Check that fragment title displays correct new fragment title (navigated to fragment)
        onView(withId(R.id.fragmentTitle)).check(matches(withText("Draw")))
    }
}