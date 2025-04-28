package com.example.drawingapp

import androidx.compose.ui.test.isNotDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.GeneralLocation
import androidx.test.espresso.action.GeneralSwipeAction
import androidx.test.espresso.action.Press
import androidx.test.espresso.action.Swipe
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.action.ViewActions.closeSoftKeyboard
import androidx.test.espresso.action.ViewActions.replaceText
import androidx.test.espresso.action.ViewActions.typeText
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import androidx.test.rule.ActivityTestRule
import org.junit.Rule
import org.junit.Test
import java.util.Random

/**
 * Author: Clay Sandos, Noah Senesac, Minseo Kim
 * UIDs: u1461344, u1497967, u1430381
 * Course: CS4530 - Drawing App: Phase 3
 * Date: April 28, 2025
 *
 *  * Run server in terminal before running these tests:
 *  * .\gradlew :network:run
 *
 * UITest class to test:
 * - Navigating the UI
 * - Creating a drawing in the UI
 * - Editing a drawing in the UI
 * - Deleting a drawing in the UI
 * - Logging in to the server
 * - Signing up for the server
 */
class UITest {
    @get:Rule
    var activityScenarioRule = ActivityTestRule(MainActivity::class.java)

    @get:Rule(order = 2)
    val rule = createAndroidComposeRule<MainActivity>()

    /**
     * Navigation Tests
     */
    @Test
    fun splashFragmentOnLaunch() {
        // Check that fragment title displays "Picasso App" fragment title on launch
        onView(withId(R.id.fragmentTitle)).check(matches(withText("Picasso App")))
    }

    @Test
    fun splashFragmentNewNavigation() {
        // Click "New Drawing" button
        onView(withId(R.id.newLocalDrawing)).perform(click())
        // Check that fragment title displays "Draw" fragment title on navigation to DrawingFragment
        onView(withId(R.id.fragmentTitle)).check(matches(withText("Draw")))
    }

    @Test
    fun splashFragmentBrowseNavigation() {
        // Click "Browse Drawings" button
        onView(withId(R.id.browseLocalDrawing)).perform(click())
        // Check that fragment title displays "Drawings" fragment title on navigation to DrawingListFragment
        onView(withId(R.id.fragmentTitle)).check(matches(withText("Drawings")))
    }

    @Test
    fun splashFragmentBrowseCommunityNavigation() {
        // Click "Browse Community Drawings" button
        onView(withId(R.id.browseCommunityDrawing)).perform(click())
        // Check that fragment title displays "Shared Drawings" fragment title on navigation to CommunityDrawingListFragment
        onView(withId(R.id.fragmentTitle)).check(matches(withText("Shared Drawings")))
    }

    @Test
    fun communityDrawingListFragmentLocalNavigation() {
        // Click "Browse Community Drawings" button
        onView(withId(R.id.browseCommunityDrawing)).perform(click())
        // Click "Local Drawings" button
        rule.onNodeWithTag("NavigateToDrawingListButton").performClick()
        // Check that fragment title displays "Drawings" fragment title on navigation to DrawingListFragment
        onView(withId(R.id.fragmentTitle)).check(matches(withText("Drawings")))
    }

    @Test
    fun drawingFragmentBackNavigation() {
        // Click "New Drawing" button to navigate to DrawingFragment
        onView(withId(R.id.newLocalDrawing)).perform(click())
        // Click "Back" button to navigate to DrawingListFragment
        onView(withId(R.id.backButton)).perform(click())
        // Check that fragment title displays "Drawings" fragment title on navigation to DrawingListFragment
        onView(withId(R.id.fragmentTitle)).check(matches(withText("Drawings")))
    }

    @Test
    fun drawingListFragmentCommunityNavigation() {
        // Click "Browse Drawings" button to navigate to DrawingListFragment
        onView(withId(R.id.browseLocalDrawing)).perform(click())
        // Click "Community Drawings" button
        rule.onNodeWithTag("NavigateToCommunityDrawingsButton").performClick()
        // Check that fragment title displays "Shared Drawings" fragment title on navigation to CommunityDrawingListFragment
        onView(withId(R.id.fragmentTitle)).check(matches(withText("Shared Drawings")))
    }

    @Test
    fun drawingListFragmentNewNavigation() {
        // Click "Browse Drawings" button to navigate to DrawingListFragment
        onView(withId(R.id.browseLocalDrawing)).perform(click())
        // Click "New" compose button to navigate to DrawingFragment
        rule.onNodeWithTag("NewComposeButton").performClick()
        // Check that fragment title displays "Draw" fragment title on navigation to DrawingFragment
        onView(withId(R.id.fragmentTitle)).check(matches(withText("Draw")))
    }

    /**
     * Drawing Tests
     */
    @Test
    fun addDrawing() {
        // Click "Browse Drawings" button to navigate to DrawingListFragment
        onView(withId(R.id.browseLocalDrawing)).perform(click())
        // Click "New" compose button to navigate to DrawingFragment
        rule.onNodeWithTag("NewComposeButton").performClick()
        // Draw on canvas
        onView(withId(R.id.canvas)).perform(
            GeneralSwipeAction(
                Swipe.SLOW,
                GeneralLocation.CENTER,
                GeneralLocation.TOP_CENTER,
                Press.FINGER
            )
        )
        // Set drawing title
        onView(withId(R.id.drawingTitle)).perform(
            click(),
            typeText("TestDrawing1"),
            closeSoftKeyboard()
        )
        // Click "Save" button to save drawing
        onView(withId(R.id.saveButton)).perform(click())
        // Confirm dialog to save drawing
        onView(withText("Save")).perform(click())
        // Check if drawing was saved
        rule.onNodeWithTag("tag_TestDrawing1").assertExists()

        // Delete drawing after test
        onView(withId(R.id.deleteButton)).perform(click())
    }

    @Test
    fun deleteDrawing() {
        // Click "Browse Drawings" button to navigate to DrawingListFragment
        onView(withId(R.id.browseLocalDrawing)).perform(click())
        // Click "New" compose button to navigate to DrawingFragment
        rule.onNodeWithTag("NewComposeButton").performClick()
        // Draw on canvas
        onView(withId(R.id.canvas)).perform(
            GeneralSwipeAction(
                Swipe.SLOW,
                GeneralLocation.CENTER,
                GeneralLocation.TOP_CENTER,
                Press.FINGER
            )
        )
        // Set drawing title
        onView(withId(R.id.drawingTitle)).perform(
            click(),
            typeText("TestDrawing2"),
            closeSoftKeyboard()
        )
        // Click "Save" button to save drawing
        onView(withId(R.id.saveButton)).perform(click())
        // Confirm dialog to save drawing
        onView(withText("Save")).perform(click())

        // Click "Delete" button to delete drawing
        onView(withId(R.id.deleteButton)).perform(click())

        // Check if drawing was deleted
        rule.onNodeWithTag("tag_TestDrawing2").assertDoesNotExist()
    }

    @Test
    fun editExistingDrawing() {
        // Click "Browse Drawings" button to navigate to DrawingListFragment
        onView(withId(R.id.browseLocalDrawing)).perform(click())
        // Click "New" compose button to navigate to DrawingFragment
        rule.onNodeWithTag("NewComposeButton").performClick()
        // Draw on canvas
        onView(withId(R.id.canvas)).perform(
            GeneralSwipeAction(
                Swipe.SLOW,
                GeneralLocation.CENTER,
                GeneralLocation.TOP_CENTER,
                Press.FINGER
            )
        )
        // Set drawing title
        onView(withId(R.id.drawingTitle)).perform(
            click(),
            typeText("TestDrawing3"),
            closeSoftKeyboard()
        )
        // Click "Save" button to save drawing
        onView(withId(R.id.saveButton)).perform(click())
        // Confirm dialog to save drawing
        onView(withText("Save")).perform(click())

        // Click "Edit" button to load saved drawing in DrawingFragment
        onView(withId(R.id.editButton)).perform(click())
        // Change drawing title
        onView(withId(R.id.drawingTitle)).perform(
            click(),
            replaceText("NewName"),
            closeSoftKeyboard()
        )
        // Click "Save" button to save drawing
        onView(withId(R.id.saveButton)).perform(click())
        // Confirm dialog to save drawing
        onView(withText("Save")).perform(click())
        // Check if drawing was re-saved with new drawing title
        rule.onNodeWithTag("tag_NewName").assertExists()

        // Delete drawing after test
        onView(withId(R.id.deleteButton)).perform(click())
    }

    /**
     * User Authentication Tests
     */
    @Test
    fun signUp() {
        // Click "Browse Community Drawings" button to navigate to DrawingListFragment
        onView(withId(R.id.browseCommunityDrawing)).perform(click())

        val randomNum = Random().nextInt()

        // Set email
        rule.onNodeWithTag("EmailField").performTextInput("test${randomNum}@gmail.com")
        // Set password
        rule.onNodeWithTag("PasswordField").performTextInput("test${randomNum}")
        // Click "Sign Up" button to sign up for an account
        rule.onNodeWithTag("SignUpButton").performClick()
        Thread.sleep(7000)
        // Check if shared drawing list is now displayed
        if (rule.onNodeWithTag("CommunityList").isNotDisplayed())
            rule.onNodeWithTag("EmptyCommunityMessage").assertExists()
        else
            rule.onNodeWithTag("CommunityList").assertExists()
    }

    @Test
    fun logIn() {
        // Click "Browse Community Drawings" button to navigate to DrawingListFragment
        onView(withId(R.id.browseCommunityDrawing)).perform(click())

        // Set email
        rule.onNodeWithTag("EmailField").performTextInput("noahtest1@gmail.com")
        // Set password
        rule.onNodeWithTag("PasswordField").performTextInput("test123")
        // Click "Log In" button to sign up for an account
        rule.onNodeWithTag("LogInButton").performClick()
        Thread.sleep(7000)
        // Check if shared drawing list is now displayed
        if (rule.onNodeWithTag("CommunityList").isNotDisplayed())
            rule.onNodeWithTag("EmptyCommunityMessage").assertExists()
        else
            rule.onNodeWithTag("CommunityList").assertExists()
    }
}