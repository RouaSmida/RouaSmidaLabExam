package com.example.labexam

import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.lifecycle.Lifecycle
import androidx.test.ext.junit.rules.ActivityScenarioRule
import com.example.labexam.ui.theme.LabExamTheme
import org.junit.Rule
import org.junit.Test

/**
 * Instrumentation tests for Activity Lifecycle
 * Tests activity creation, resume, pause states
 */
class ActivityLifecycleTest {

    @get:Rule
    val activityScenarioRule = ActivityScenarioRule(MainActivity::class.java)

    @Test
    fun testActivityIsCreated() {
        activityScenarioRule.scenario.onActivity { activity ->
            // Activity should be running
            assert(activity != null)
        }
    }

    @Test
    fun testActivityLifecycle() {
        val scenario = activityScenarioRule.scenario

        // Test onCreate transition
        scenario.onActivity { activity ->
            assertEquals(Lifecycle.State.RESUMED, scenario.state)
        }
    }

    @Test
    fun testActivityStateTransition() {
        val scenario = activityScenarioRule.scenario

        // Move to CREATED state
        scenario.moveToState(Lifecycle.State.CREATED)
        scenario.onActivity { activity ->
            assertEquals(Lifecycle.State.CREATED, scenario.state)
        }

        // Move back to RESUMED state
        scenario.moveToState(Lifecycle.State.RESUMED)
        scenario.onActivity { activity ->
            assertEquals(Lifecycle.State.RESUMED, scenario.state)
        }
    }

    @Test
    fun testActivityPaused() {
        val scenario = activityScenarioRule.scenario

        // Pause activity
        scenario.moveToState(Lifecycle.State.STARTED)
        scenario.onActivity { activity ->
            // Activity should be in STARTED state
            assertTrue(scenario.state == Lifecycle.State.STARTED)
        }
    }

    @Test
    fun testActivityResumedOnRestart() {
        val scenario = activityScenarioRule.scenario

        // Verify resumed
        assertTrue(scenario.state == Lifecycle.State.RESUMED)

        // Pause and then resume
        scenario.moveToState(Lifecycle.State.CREATED)
        scenario.moveToState(Lifecycle.State.RESUMED)

        assertTrue(scenario.state == Lifecycle.State.RESUMED)
    }

    @Test
    fun testActivityDestroyed() {
        val scenario = activityScenarioRule.scenario

        // Move to DESTROYED state
        scenario.moveToState(Lifecycle.State.DESTROYED)
        assertTrue(scenario.state == Lifecycle.State.DESTROYED)
    }

    // Helper functions
    private fun assertEquals(expected: Lifecycle.State, actual: Lifecycle.State) {
        assert(expected == actual) { "Expected: $expected, Actual: $actual" }
    }

    private fun assertTrue(condition: Boolean) {
        assert(condition) { "Expected true but was false" }
    }
}

