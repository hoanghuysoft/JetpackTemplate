package com.techfox.weyoung.ui.components.core

/*
 * Reusable Navigation 3 Transition & Predictive Back Kit
 *
 * Drop this file into any Jetpack Compose project using Navigation 3
 * (`androidx.navigation3:navigation3-runtime` & `androidx.navigation3:navigation3-ui`).
 * Change only the package declaration above to reuse across apps.
 *
 * Quick Hook (Drop-in):
 *   PredictiveNavDisplay(
 *       backStack = backStack,
 *       onBack = { backStack.removeLastOrNull() },
 *       entryDecorators = listOf(
 *           rememberSaveableStateHolderNavEntryDecorator(),
 *           rememberViewModelStoreNavEntryDecorator(),
 *       ),
 *       entryProvider = entryProvider {
 *           entry<Route.Home> { HomeScreen() }
 *           entry<Route.Viewer>(
 *               metadata = Nav3Transitions.metadata(Nav3TransitionPreset.ImmersiveZoom),
 *           ) { ViewerScreen() }
 *       },
 *   )
 *
 * Manual Hook (Existing NavDisplay):
 *   NavDisplay(
 *       backStack = backStack,
 *       onBack = { backStack.removeLastOrNull() },
 *       entryDecorators = listOf(
 *           rememberSaveableStateHolderNavEntryDecorator(),
 *           rememberNav3PredictiveBackDecorator(backStack),
 *       ),
 *       transitionSpec = { Nav3Transitions.forward() },
 *       popTransitionSpec = { Nav3Transitions.pop() },
 *       predictivePopTransitionSpec = { edge -> Nav3Transitions.predictivePop(edge) },
 *       entryProvider = entryProvider { ... },
 *   )
 */

import androidx.compose.animation.ContentTransform
import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.snap
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.takeOrElse
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.NavEntryDecorator
import androidx.navigation3.runtime.metadata
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import androidx.navigationevent.NavigationEvent
import androidx.navigationevent.NavigationEventTransitionState
import androidx.navigationevent.compose.LocalNavigationEventDispatcherOwner

/**
 * Material 3 Expressive easing curves tuned for screen transitions and 1:1 predictive back scrubbing.
 */
object Nav3MotionEasing {
    val EmphasizedDecelerate = CubicBezierEasing(0.05f, 0.7f, 0.1f, 1.0f)
    val EmphasizedAccelerate = CubicBezierEasing(0.3f, 0.0f, 0.8f, 0.15f)

    /** Keeps swiped content readable until near commit, then fades cleanly. */
    val PredictiveFadeExit = CubicBezierEasing(0.65f, 0.0f, 1.0f, 1.0f)
}

/**
 * Tunable timings, floating card geometry, and depth scales for [Nav3Transitions] and
 * [rememberNav3PredictiveBackDecorator].
 */
@Immutable
data class Nav3MotionConfig(
    val forwardDurationMs: Int = 380,
    val popDurationMs: Int = 340,
    val fadeInDurationMs: Int = 180,
    val cancelSettleDurationMs: Int = 220,
    val cardCornerRadius: Dp = 28.dp,
    val cardShadowElevation: Dp = 16.dp,
    val cardBorderWidth: Dp = 1.dp,
    val cardBorderAlpha: Float = 0.34f,
    val maxUnderlayScrimAlpha: Float = 0.24f,
    val predictiveMinScale: Float = 0.82f,
    val depthRecedeScale: Float = 0.94f,
    val depthRecedeAlpha: Float = 0.45f,
)

/**
 * Built-in transition personalities selectable globally via [PredictiveNavDisplay] or per-route
 * via [Nav3Transitions.metadata].
 */
enum class Nav3TransitionPreset {
    DepthSlide,
    ImmersiveZoom,
    ModalRise,
    CrossFade,
}

@Immutable
data class Nav3PredictiveEdgeSpec(
    val pivotX: Float,
    val exitOffsetFactor: Float,
    val enterOffsetFactor: Float,
)

@Immutable
data class Nav3PredictiveSurfaceVisuals(
    val cardFraction: Float,
    val underlayScrimAlpha: Float,
)

/**
 * Maps a [NavigationEvent] swipe edge (`EDGE_LEFT` / `EDGE_RIGHT` / `EDGE_NONE`) to
 * edge-aware scale pivot and horizontal travel factors.
 */
fun resolveNav3PredictiveEdgeSpec(swipeEdge: Int): Nav3PredictiveEdgeSpec = when (swipeEdge) {
    NavigationEvent.EDGE_RIGHT -> Nav3PredictiveEdgeSpec(
        pivotX = 0.15f,
        exitOffsetFactor = -0.18f,
        enterOffsetFactor = 0.08f,
    )
    else -> Nav3PredictiveEdgeSpec(
        pivotX = 0.85f,
        exitOffsetFactor = 0.18f,
        enterOffsetFactor = -0.08f,
    )
}

/**
 * Computes floating card rounding progress (`cardFraction`) and underlay depth scrim (`underlayScrimAlpha`)
 * for a single [NavEntry] while dragging, cancelling, or committing a predictive back gesture.
 */
fun resolveNav3PredictiveBackVisuals(
    inProgress: Boolean,
    progress: Float,
    isTopEntry: Boolean,
    backStackSize: Int,
    wasSwipingOnEntry: Boolean,
    swipeStartStackSize: Int,
    maxUnderlayScrimAlpha: Float = 0.24f,
): Nav3PredictiveSurfaceVisuals {
    val clamped = progress.coerceIn(0f, 1f)
    val clampedMaxScrim = maxUnderlayScrimAlpha.coerceIn(0f, 1f)
    val isDraggingTop = inProgress && isTopEntry && backStackSize > 1
    val isCommittingExit = wasSwipingOnEntry && !isTopEntry && backStackSize < swipeStartStackSize

    val cardFraction = when {
        isDraggingTop -> (clamped * 1.45f).coerceIn(0f, 1f)
        isCommittingExit -> 1f
        else -> 0f
    }
    val underlayScrimAlpha = if (inProgress && !isTopEntry && backStackSize > 1) {
        ((1f - clamped) * clampedMaxScrim).coerceIn(0f, clampedMaxScrim)
    } else {
        0f
    }

    return Nav3PredictiveSurfaceVisuals(
        cardFraction = cardFraction,
        underlayScrimAlpha = underlayScrimAlpha,
    )
}

/**
 * Reusable [ContentTransform] factories and per-route [NavDisplay] metadata builders.
 */
object Nav3Transitions {

    fun forward(
        preset: Nav3TransitionPreset = Nav3TransitionPreset.DepthSlide,
        config: Nav3MotionConfig = Nav3MotionConfig(),
    ): ContentTransform = when (preset) {
        Nav3TransitionPreset.DepthSlide ->
            (slideInHorizontally(
                initialOffsetX = { (it * 0.85f).toInt() },
                animationSpec = tween(config.forwardDurationMs, easing = Nav3MotionEasing.EmphasizedDecelerate),
            ) + fadeIn(
                animationSpec = tween(config.fadeInDurationMs, easing = LinearOutSlowInEasing),
            )) togetherWith (slideOutHorizontally(
                targetOffsetX = { -(it * 0.22f).toInt() },
                animationSpec = tween(config.forwardDurationMs, easing = Nav3MotionEasing.EmphasizedDecelerate),
            ) + scaleOut(
                targetScale = config.depthRecedeScale,
                animationSpec = tween(config.forwardDurationMs, easing = Nav3MotionEasing.EmphasizedDecelerate),
            ) + fadeOut(
                animationSpec = tween(
                    durationMillis = (config.forwardDurationMs * 0.84f).toInt().coerceAtLeast(120),
                    easing = Nav3MotionEasing.EmphasizedDecelerate,
                ),
                targetAlpha = config.depthRecedeAlpha,
            ))

        Nav3TransitionPreset.ImmersiveZoom ->
            (scaleIn(
                initialScale = 0.90f,
                animationSpec = tween(config.forwardDurationMs, easing = Nav3MotionEasing.EmphasizedDecelerate),
            ) + fadeIn(
                animationSpec = tween(
                    durationMillis = (config.forwardDurationMs * 0.65f).toInt().coerceAtLeast(120),
                    easing = Nav3MotionEasing.EmphasizedDecelerate,
                ),
            )) togetherWith (scaleOut(
                targetScale = 0.96f,
                animationSpec = tween(config.forwardDurationMs, easing = Nav3MotionEasing.EmphasizedDecelerate),
            ) + fadeOut(
                animationSpec = tween(
                    durationMillis = (config.forwardDurationMs * 0.7f).toInt().coerceAtLeast(120),
                    easing = Nav3MotionEasing.EmphasizedDecelerate,
                ),
                targetAlpha = 0.35f,
            ))

        Nav3TransitionPreset.ModalRise -> {
            val modalDuration = (config.forwardDurationMs * 1.1f).toInt()
            (slideInVertically(
                initialOffsetY = { (it * 0.22f).toInt() },
                animationSpec = tween(modalDuration, easing = Nav3MotionEasing.EmphasizedDecelerate),
            ) + scaleIn(
                initialScale = config.depthRecedeScale,
                animationSpec = tween(modalDuration, easing = Nav3MotionEasing.EmphasizedDecelerate),
            ) + fadeIn(
                animationSpec = tween(
                    durationMillis = (config.fadeInDurationMs * 1.3f).toInt(),
                    easing = LinearOutSlowInEasing,
                ),
            )) togetherWith (scaleOut(
                targetScale = config.depthRecedeScale,
                animationSpec = tween(config.forwardDurationMs, easing = Nav3MotionEasing.EmphasizedDecelerate),
            ) + fadeOut(
                animationSpec = tween(
                    durationMillis = (config.forwardDurationMs * 0.78f).toInt().coerceAtLeast(120),
                    easing = Nav3MotionEasing.EmphasizedDecelerate,
                ),
                targetAlpha = 0.40f,
            ))
        }

        Nav3TransitionPreset.CrossFade ->
            fadeIn(
                animationSpec = tween(config.fadeInDurationMs, easing = LinearOutSlowInEasing),
            ) togetherWith fadeOut(
                animationSpec = tween(config.fadeInDurationMs, easing = Nav3MotionEasing.EmphasizedAccelerate),
            )
    }

    fun pop(
        preset: Nav3TransitionPreset = Nav3TransitionPreset.DepthSlide,
        config: Nav3MotionConfig = Nav3MotionConfig(),
    ): ContentTransform = when (preset) {
        Nav3TransitionPreset.DepthSlide ->
            (slideInHorizontally(
                initialOffsetX = { -(it * 0.22f).toInt() },
                animationSpec = tween(config.popDurationMs, easing = Nav3MotionEasing.EmphasizedDecelerate),
            ) + scaleIn(
                initialScale = config.depthRecedeScale,
                animationSpec = tween(config.popDurationMs, easing = Nav3MotionEasing.EmphasizedDecelerate),
            ) + fadeIn(
                animationSpec = tween(
                    durationMillis = (config.popDurationMs * 0.76f).toInt().coerceAtLeast(100),
                    easing = Nav3MotionEasing.EmphasizedDecelerate,
                ),
                initialAlpha = config.depthRecedeAlpha,
            )) togetherWith (slideOutHorizontally(
                targetOffsetX = { it },
                animationSpec = tween(config.popDurationMs, easing = Nav3MotionEasing.EmphasizedDecelerate),
            ) + fadeOut(
                animationSpec = tween(
                    durationMillis = config.fadeInDurationMs,
                    delayMillis = (config.popDurationMs * 0.28f).toInt(),
                    easing = Nav3MotionEasing.EmphasizedAccelerate,
                ),
            ))

        Nav3TransitionPreset.ImmersiveZoom ->
            (scaleIn(
                initialScale = 0.96f,
                animationSpec = tween(config.popDurationMs, easing = Nav3MotionEasing.EmphasizedDecelerate),
            ) + fadeIn(
                animationSpec = tween(
                    durationMillis = (config.popDurationMs * 0.65f).toInt().coerceAtLeast(100),
                    easing = Nav3MotionEasing.EmphasizedDecelerate,
                ),
                initialAlpha = 0.35f,
            )) togetherWith (scaleOut(
                targetScale = 0.88f,
                animationSpec = tween(
                    durationMillis = (config.popDurationMs * 0.88f).toInt().coerceAtLeast(100),
                    easing = Nav3MotionEasing.EmphasizedDecelerate,
                ),
            ) + fadeOut(
                animationSpec = tween(
                    durationMillis = (config.popDurationMs * 0.65f).toInt().coerceAtLeast(100),
                    easing = Nav3MotionEasing.EmphasizedAccelerate,
                ),
            ))

        Nav3TransitionPreset.ModalRise ->
            (scaleIn(
                initialScale = config.depthRecedeScale,
                animationSpec = tween(config.popDurationMs, easing = Nav3MotionEasing.EmphasizedDecelerate),
            ) + fadeIn(
                animationSpec = tween(
                    durationMillis = (config.popDurationMs * 0.76f).toInt().coerceAtLeast(100),
                    easing = Nav3MotionEasing.EmphasizedDecelerate,
                ),
                initialAlpha = 0.40f,
            )) togetherWith (slideOutVertically(
                targetOffsetY = { (it * 0.26f).toInt() },
                animationSpec = tween(config.popDurationMs, easing = Nav3MotionEasing.EmphasizedDecelerate),
            ) + scaleOut(
                targetScale = 0.90f,
                animationSpec = tween(config.popDurationMs, easing = Nav3MotionEasing.EmphasizedDecelerate),
            ) + fadeOut(
                animationSpec = tween(
                    durationMillis = (config.popDurationMs * 0.65f).toInt().coerceAtLeast(100),
                    easing = Nav3MotionEasing.EmphasizedAccelerate,
                ),
            ))

        Nav3TransitionPreset.CrossFade ->
            fadeIn(
                animationSpec = tween(config.fadeInDurationMs, easing = Nav3MotionEasing.EmphasizedDecelerate),
            ) togetherWith fadeOut(
                animationSpec = tween(config.fadeInDurationMs, easing = Nav3MotionEasing.EmphasizedAccelerate),
            )
    }

    fun predictivePop(
        swipeEdge: Int,
        preset: Nav3TransitionPreset = Nav3TransitionPreset.DepthSlide,
        config: Nav3MotionConfig = Nav3MotionConfig(),
    ): ContentTransform {
        val edge = resolveNav3PredictiveEdgeSpec(swipeEdge)
        return when (preset) {
            Nav3TransitionPreset.DepthSlide ->
                (scaleIn(
                    initialScale = (config.depthRecedeScale - 0.01f).coerceIn(0.8f, 0.99f),
                    animationSpec = tween(easing = LinearEasing),
                ) + slideInHorizontally(
                    initialOffsetX = { (it * edge.enterOffsetFactor).toInt() },
                    animationSpec = tween(easing = LinearEasing),
                ) + fadeIn(
                    initialAlpha = 0.55f,
                    animationSpec = tween(easing = LinearEasing),
                )) togetherWith (scaleOut(
                    targetScale = config.predictiveMinScale,
                    transformOrigin = TransformOrigin(edge.pivotX, 0.5f),
                    animationSpec = tween(easing = LinearEasing),
                ) + slideOutHorizontally(
                    targetOffsetX = { (it * edge.exitOffsetFactor).toInt() },
                    animationSpec = tween(easing = LinearEasing),
                ) + fadeOut(
                    animationSpec = tween(easing = Nav3MotionEasing.PredictiveFadeExit),
                ))

            Nav3TransitionPreset.ImmersiveZoom ->
                (scaleIn(
                    initialScale = 0.95f,
                    animationSpec = tween(easing = LinearEasing),
                ) + fadeIn(
                    initialAlpha = 0.60f,
                    animationSpec = tween(easing = LinearEasing),
                )) togetherWith (scaleOut(
                    targetScale = (config.predictiveMinScale - 0.04f).coerceAtLeast(0.70f),
                    transformOrigin = TransformOrigin(edge.pivotX, 0.5f),
                    animationSpec = tween(easing = LinearEasing),
                ) + slideOutHorizontally(
                    targetOffsetX = { (it * edge.exitOffsetFactor * 0.65f).toInt() },
                    animationSpec = tween(easing = LinearEasing),
                ) + fadeOut(
                    animationSpec = tween(easing = Nav3MotionEasing.PredictiveFadeExit),
                ))

            Nav3TransitionPreset.ModalRise ->
                (scaleIn(
                    initialScale = (config.depthRecedeScale - 0.01f).coerceIn(0.8f, 0.99f),
                    animationSpec = tween(easing = LinearEasing),
                ) + fadeIn(
                    initialAlpha = 0.55f,
                    animationSpec = tween(easing = LinearEasing),
                )) togetherWith (slideOutVertically(
                    targetOffsetY = { (it * 0.14f).toInt() },
                    animationSpec = tween(easing = LinearEasing),
                ) + slideOutHorizontally(
                    targetOffsetX = { (it * edge.exitOffsetFactor * 0.55f).toInt() },
                    animationSpec = tween(easing = LinearEasing),
                ) + scaleOut(
                    targetScale = config.predictiveMinScale,
                    transformOrigin = TransformOrigin(edge.pivotX, 0.58f),
                    animationSpec = tween(easing = LinearEasing),
                ) + fadeOut(
                    animationSpec = tween(easing = Nav3MotionEasing.PredictiveFadeExit),
                ))

            Nav3TransitionPreset.CrossFade ->
                fadeIn(
                    initialAlpha = 0.45f,
                    animationSpec = tween(easing = LinearEasing),
                ) togetherWith (scaleOut(
                    targetScale = (config.predictiveMinScale + 0.06f).coerceAtMost(0.95f),
                    transformOrigin = TransformOrigin(edge.pivotX, 0.5f),
                    animationSpec = tween(easing = LinearEasing),
                ) + fadeOut(
                    animationSpec = tween(easing = Nav3MotionEasing.PredictiveFadeExit),
                ))
        }
    }

    /**
     * Builds per-entry [NavDisplay] transition metadata for a specific route [preset].
     */
    fun metadata(
        preset: Nav3TransitionPreset,
        config: Nav3MotionConfig = Nav3MotionConfig(),
    ): Map<String, Any> = androidx.navigation3.runtime.metadata {
        put(NavDisplay.TransitionKey) { forward(preset = preset, config = config) }
        put(NavDisplay.PopTransitionKey) { pop(preset = preset, config = config) }
        put(NavDisplay.PredictivePopTransitionKey) { swipeEdge ->
            predictivePop(swipeEdge = swipeEdge, preset = preset, config = config)
        }
    }
}

private class Nav3SwipeSurfaceLatch(
    var wasSwiping: Boolean = false,
    var startStackSize: Int = 0,
)

/**
 * Reusable [NavEntryDecorator] that renders the active predictive-back destination as an elevated
 * rounded floating card with a hairline rim and applies a depth scrim to the destination underneath.
 */
@Composable
fun <T : Any> rememberNav3PredictiveBackDecorator(
    backStack: List<T>,
    config: Nav3MotionConfig = Nav3MotionConfig(),
    borderColor: Color = Color.Unspecified,
): NavEntryDecorator<T> {
    val dispatcher = LocalNavigationEventDispatcherOwner.current?.navigationEventDispatcher
    val transitionStateState = dispatcher?.transitionState?.collectAsState()

    return remember(backStack, transitionStateState, config, borderColor) {
        NavEntryDecorator { entry ->
            val transitionState = transitionStateState?.value ?: NavigationEventTransitionState.Idle
            val inProgressState = transitionState as? NavigationEventTransitionState.InProgress
            val inProgress = inProgressState != null
            val rawProgress = inProgressState?.latestEvent?.progress ?: 0f

            val topKey = backStack.lastOrNull()
            val topContentKey = remember(topKey) {
                topKey?.let { NavEntry(it) {}.contentKey }
            }
            val isTopEntry = topContentKey != null && entry.contentKey == topContentKey
            val backStackSize = backStack.size

            val swipeLatch = remember(entry.contentKey) { Nav3SwipeSurfaceLatch() }
            val visuals = resolveNav3PredictiveBackVisuals(
                inProgress = inProgress,
                progress = rawProgress,
                isTopEntry = isTopEntry,
                backStackSize = backStackSize,
                wasSwipingOnEntry = swipeLatch.wasSwiping,
                swipeStartStackSize = swipeLatch.startStackSize,
                maxUnderlayScrimAlpha = config.maxUnderlayScrimAlpha,
            )

            SideEffect {
                if (inProgress && isTopEntry && backStackSize > 1) {
                    swipeLatch.wasSwiping = true
                    swipeLatch.startStackSize = backStackSize
                } else if (!inProgress && (isTopEntry || backStackSize >= swipeLatch.startStackSize)) {
                    swipeLatch.wasSwiping = false
                    swipeLatch.startStackSize = backStackSize
                }
            }

            val animatedCardFraction by animateFloatAsState(
                targetValue = visuals.cardFraction,
                animationSpec = if (inProgress) {
                    snap()
                } else {
                    tween(
                        durationMillis = config.cancelSettleDurationMs,
                        easing = Nav3MotionEasing.EmphasizedDecelerate,
                    )
                },
                label = "nav3_predictive_card_fraction",
            )
            val resolvedBorderColor = borderColor.takeOrElse { MaterialTheme.colorScheme.outlineVariant }

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .graphicsLayer {
                        if (animatedCardFraction > 0.002f) {
                            val cornerRadius = config.cardCornerRadius * animatedCardFraction
                            shape = RoundedCornerShape(cornerRadius)
                            clip = true
                            shadowElevation = (config.cardShadowElevation * animatedCardFraction).toPx()
                        }
                    }
                    .drawWithContent {
                        drawContent()
                        if (animatedCardFraction > 0.002f) {
                            val radiusPx = (config.cardCornerRadius * animatedCardFraction).toPx()
                            val strokePx = config.cardBorderWidth.toPx()
                            drawRoundRect(
                                color = resolvedBorderColor.copy(
                                    alpha = config.cardBorderAlpha * animatedCardFraction,
                                ),
                                cornerRadius = CornerRadius(radiusPx, radiusPx),
                                style = Stroke(width = strokePx),
                            )
                        }
                        if (visuals.underlayScrimAlpha > 0.002f) {
                            drawRect(Color.Black.copy(alpha = visuals.underlayScrimAlpha))
                        }
                    },
            ) {
                entry.Content()
            }
        }
    }
}

/**
 * Drop-in [NavDisplay] wrapper with Material 3 Expressive screen transitions and a live
 * floating-card predictive back surface decorator pre-configured.
 */
@Composable
fun <T : Any> PredictiveNavDisplay(
    backStack: List<T>,
    onBack: () -> Unit,
    entryProvider: (T) -> NavEntry<T>,
    modifier: Modifier = Modifier,
    entryDecorators: List<NavEntryDecorator<T>> = listOf(rememberSaveableStateHolderNavEntryDecorator()),
    defaultPreset: Nav3TransitionPreset = Nav3TransitionPreset.DepthSlide,
    config: Nav3MotionConfig = Nav3MotionConfig(),
    cardBorderColor: Color = Color.Unspecified,
) {
    val predictiveDecorator = rememberNav3PredictiveBackDecorator(
        backStack = backStack,
        config = config,
        borderColor = cardBorderColor,
    )
    NavDisplay(
        backStack = backStack,
        onBack = onBack,
        entryDecorators = entryDecorators + predictiveDecorator,
        modifier = modifier,
        transitionSpec = { Nav3Transitions.forward(preset = defaultPreset, config = config) },
        popTransitionSpec = { Nav3Transitions.pop(preset = defaultPreset, config = config) },
        predictivePopTransitionSpec = { swipeEdge ->
            Nav3Transitions.predictivePop(swipeEdge = swipeEdge, preset = defaultPreset, config = config)
        },
        entryProvider = entryProvider,
    )
}
