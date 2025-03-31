package com.example.drawingapp

import android.util.Log
import androidx.compose.ui.test.assertAny
import androidx.compose.ui.test.assertTextContains
import androidx.compose.ui.test.hasParent
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onChild
import androidx.compose.ui.test.onChildAt
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.core.app.ApplicationProvider
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.GeneralLocation
import androidx.test.espresso.action.GeneralSwipeAction
import androidx.test.espresso.action.Press
import androidx.test.espresso.action.Swipe
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.action.ViewActions.closeSoftKeyboard
import androidx.test.espresso.action.ViewActions.doubleClick
import androidx.test.espresso.action.ViewActions.replaceText
import androidx.test.espresso.action.ViewActions.typeText
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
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
    val app = ApplicationProvider.getApplicationContext<android.app.Application>()
    var viewModel: MainViewModel = MainViewModel(app)

    @get:Rule(order = 2)
    val rule = createAndroidComposeRule<MainActivity>()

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
        onView(withId(R.id.backButton)).perform(click())
    }

    @Test
    fun splashFragmentBrowseNavigation(){
        // Click "Browse Drawings" button
        onView(withId(R.id.browseDrawing)).perform(click())
        // Check that fragment title displays correct new fragment title (navigated to fragment)
        onView(withId(R.id.fragmentTitle)).check(matches(withText("Drawings")))
    }

    // Drawing List Tests
    @Test
    fun drawingFragmentBackNavigation(){
        // Click "new" button
        onView(withId(R.id.newDrawing)).perform(click())
        // Click back to DrawingList
        onView(withId(R.id.backButton)).perform(click())
        // Check that fragment title displays correct new fragment title (navigated to fragment)
        onView(withId(R.id.fragmentTitle)).check(matches(withText("Drawings")))
    }

    @Test
    fun drawingListFragmentNewNavigation(){
        // Click "Browse Drawings" button
        onView(withId(R.id.browseDrawing)).perform(click())
        // Click "new" button
        rule.onNodeWithTag("NewComposeButton").performClick()
        // Check that fragment title displays correct new fragment title (navigated to fragment)
        onView(withId(R.id.fragmentTitle)).check(matches(withText("Draw")))
        onView(withId(R.id.backButton)).perform(click())
    }

    @Test
    fun addDrawing(){
        // Click "Browse Drawings" button
        onView(withId(R.id.browseDrawing)).perform(click())
        // Click "new" compose button
        rule.onNodeWithTag("NewComposeButton").performClick()
        // Simulate drawing on canvas
        onView(withId(R.id.canvas)).perform(
            GeneralSwipeAction(
                Swipe.SLOW,
                GeneralLocation.CENTER,
                GeneralLocation.TOP_CENTER,
                Press.FINGER
            )
        )
        // Change title of drawing
        onView(withId(R.id.drawingTitle)).perform(click(), typeText("TestDrawing1"), closeSoftKeyboard())
        // save drawing
        onView(withId(R.id.saveButton)).perform(click())
        // confirm dialog
        onView(withText("Save")).perform(click())
        // check if drawing has been added
        rule.onNodeWithTag("tag_TestDrawing1").assertExists()

        // Delete Drawing after test
        onView(withId(R.id.deleteButton)).perform(click())
    }

    @Test
    fun editExistingDrawing(){
        // Click "Browse Drawings" button
        onView(withId(R.id.browseDrawing)).perform(click())
        // Click "new" compose button
        rule.onNodeWithTag("NewComposeButton").performClick()
        // Simulate drawing on canvas
        onView(withId(R.id.canvas)).perform(
            GeneralSwipeAction(
                Swipe.SLOW,
                GeneralLocation.CENTER,
                GeneralLocation.TOP_CENTER,
                Press.FINGER
            )
        )
        // Change title of drawing
        onView(withId(R.id.drawingTitle)).perform(click(), typeText("TestDrawing2"), closeSoftKeyboard())
        // save drawing
        onView(withId(R.id.saveButton)).perform(click())
        // confirm dialog
        onView(withText("Save")).perform(click())

        // click edit button
        onView(withId(R.id.editButton)).perform(click())
        // change title
        onView(withId(R.id.drawingTitle)).perform(
            click(),
            replaceText("NewName"),
            closeSoftKeyboard()
        )

        // save drawing
        onView(withId(R.id.saveButton)).perform(click())
        // confirm dialog
        onView(withText("Save")).perform(click())
        // check if drawing name has been changed in list
        rule.onNodeWithTag("tag_NewName").assertExists()


        // clean up list after assert
        onView(withId(R.id.deleteButton)).perform(click())
    }
}