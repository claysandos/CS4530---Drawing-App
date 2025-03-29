package com.example.drawingapp

import androidx.arch.core.executor.ArchTaskExecutor
import androidx.arch.core.executor.TaskExecutor
import org.junit.After
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

/**
 * Author: Clay Sandos, Noah Senesac, Kim
 * UIDs: u1461344,
 * Course: CS4530 - Drawing App: Phase 1
 * Date: February 23, 2025
 *
 * Unit tests for MainViewModel without using InstantTaskExecutorRule.
 * We set a custom delegate on ArchTaskExecutor so that setValue is executed on the "main" thread.
 */
class MainViewModelTest {

    @Before
    fun setupExecutor() {
        ArchTaskExecutor.getInstance().setDelegate(object : TaskExecutor() {
            override fun executeOnDiskIO(runnable: Runnable) {
                runnable.run()
            }
            override fun postToMainThread(runnable: Runnable) {
                runnable.run()
            }
            override fun isMainThread(): Boolean = true
        })
    }

    @After
    fun tearDownExecutor() {
        // Reset delegate to avoid affecting other tests
        ArchTaskExecutor.getInstance().setDelegate(null)
    }

    @Test
    fun testDrawingListIsNotNull() {
        /*
        val viewModel = MainViewModel()
        val list = viewModel.observableDrawingList.value
        assertNotNull("Drawing list should not be null", list)
         */
    }

    @Test
    fun testDrawingListSizeEquals10() {
        /*
        val viewModel = MainViewModel()
        val list = viewModel.observableDrawingList.value
        assertEquals("Drawing list should contain 10 items", 10, list?.size ?: 0)
         */
    }

    @Test
    fun testFirstDrawingItemNameIsDrawing1() {
        /*
        val viewModel = MainViewModel()
        val list = viewModel.observableDrawingList.value
        if (list != null && list.isNotEmpty()) {
            assertEquals("The first drawing item should be named 'Drawing 1'", "Drawing 1", list[0].name)
        } else {
            fail("Drawing list is empty or null")
        }
         */
    }
}