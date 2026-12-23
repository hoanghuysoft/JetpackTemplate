package com.techfox.weyoung.ui.components.core

import androidx.navigation3.ui.NavDisplay
import androidx.navigationevent.NavigationEvent
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class Nav3MotionKitTest {

    @Test
    fun `resolveNav3PredictiveEdgeSpec mirrors pivot and direction for left vs right edge`() {
        val left = resolveNav3PredictiveEdgeSpec(NavigationEvent.EDGE_LEFT)
        val right = resolveNav3PredictiveEdgeSpec(NavigationEvent.EDGE_RIGHT)
        val none = resolveNav3PredictiveEdgeSpec(NavigationEvent.EDGE_NONE)

        assertEquals(0.85f, left.pivotX, 0.0001f)
        assertTrue(left.exitOffsetFactor > 0f)
        assertTrue(left.enterOffsetFactor < 0f)

        assertEquals(0.15f, right.pivotX, 0.0001f)
        assertTrue(right.exitOffsetFactor < 0f)
        assertTrue(right.enterOffsetFactor > 0f)

        assertEquals(left, none)
    }

    @Test
    fun `resolveNav3PredictiveBackVisuals stays inactive when idle or at root`() {
        val idle = resolveNav3PredictiveBackVisuals(
            inProgress = false,
            progress = 0.5f,
            isTopEntry = true,
            backStackSize = 2,
            wasSwipingOnEntry = false,
            swipeStartStackSize = 2,
        )
        assertEquals(0f, idle.cardFraction, 0.0001f)
        assertEquals(0f, idle.underlayScrimAlpha, 0.0001f)

        val rootOnly = resolveNav3PredictiveBackVisuals(
            inProgress = true,
            progress = 0.7f,
            isTopEntry = true,
            backStackSize = 1,
            wasSwipingOnEntry = false,
            swipeStartStackSize = 1,
        )
        assertEquals(0f, rootOnly.cardFraction, 0.0001f)
        assertEquals(0f, rootOnly.underlayScrimAlpha, 0.0001f)
    }

    @Test
    fun `resolveNav3PredictiveBackVisuals ramps cardFraction and respects custom maxUnderlayScrimAlpha`() {
        val topMid = resolveNav3PredictiveBackVisuals(
            inProgress = true,
            progress = 0.5f,
            isTopEntry = true,
            backStackSize = 3,
            wasSwipingOnEntry = true,
            swipeStartStackSize = 3,
            maxUnderlayScrimAlpha = 0.40f,
        )
        assertEquals(0.725f, topMid.cardFraction, 0.0001f)
        assertEquals(0f, topMid.underlayScrimAlpha, 0.0001f)

        val underlayStart = resolveNav3PredictiveBackVisuals(
            inProgress = true,
            progress = 0f,
            isTopEntry = false,
            backStackSize = 3,
            wasSwipingOnEntry = false,
            swipeStartStackSize = 3,
            maxUnderlayScrimAlpha = 0.40f,
        )
        val underlayEnd = resolveNav3PredictiveBackVisuals(
            inProgress = true,
            progress = 1f,
            isTopEntry = false,
            backStackSize = 3,
            wasSwipingOnEntry = false,
            swipeStartStackSize = 3,
            maxUnderlayScrimAlpha = 0.40f,
        )
        assertEquals(0.40f, underlayStart.underlayScrimAlpha, 0.0001f)
        assertEquals(0f, underlayEnd.underlayScrimAlpha, 0.0001f)
    }

    @Test
    fun `resolveNav3PredictiveBackVisuals holds card corners on commit and clears on cancel`() {
        val committedExit = resolveNav3PredictiveBackVisuals(
            inProgress = false,
            progress = 0f,
            isTopEntry = false,
            backStackSize = 1,
            wasSwipingOnEntry = true,
            swipeStartStackSize = 2,
        )
        assertEquals(1f, committedExit.cardFraction, 0.0001f)

        val cancelledTop = resolveNav3PredictiveBackVisuals(
            inProgress = false,
            progress = 0f,
            isTopEntry = true,
            backStackSize = 2,
            wasSwipingOnEntry = false,
            swipeStartStackSize = 2,
        )
        assertEquals(0f, cancelledTop.cardFraction, 0.0001f)
    }

    @Test
    fun `Nav3Transitions builds metadata and transforms for every preset`() {
        val customConfig = Nav3MotionConfig(
            forwardDurationMs = 300,
            popDurationMs = 260,
            fadeInDurationMs = 150,
            predictiveMinScale = 0.80f,
        )

        Nav3TransitionPreset.entries.forEach { preset ->
            val metadata = Nav3Transitions.metadata(preset = preset, config = customConfig)
            assertEquals("Expected 3 metadata entries for $preset", 3, metadata.size)
            assertNotNull(Nav3Transitions.forward(preset = preset, config = customConfig))
            assertNotNull(Nav3Transitions.pop(preset = preset, config = customConfig))
            assertNotNull(
                Nav3Transitions.predictivePop(
                    swipeEdge = NavigationEvent.EDGE_LEFT,
                    preset = preset,
                    config = customConfig,
                ),
            )
            assertNotNull(
                Nav3Transitions.predictivePop(
                    swipeEdge = NavigationEvent.EDGE_RIGHT,
                    preset = preset,
                    config = customConfig,
                ),
            )
        }

        assertTrue(NavDisplay.TransitionKey != NavDisplay.PopTransitionKey)
    }
}
