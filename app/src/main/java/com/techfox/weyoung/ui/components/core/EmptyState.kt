package com.techfox.weyoung.ui.components.core

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.Article
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.ChatBubbleOutline
import androidx.compose.material.icons.outlined.Explore
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.FolderOpen
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.HourglassEmpty
import androidx.compose.material.icons.outlined.Inbox
import androidx.compose.material.icons.outlined.InsertChartOutlined
import androidx.compose.material.icons.outlined.PermMedia
import androidx.compose.material.icons.outlined.PersonOutline
import androidx.compose.material.icons.outlined.SearchOff
import androidx.compose.material.icons.outlined.Tv
import androidx.compose.material.icons.outlined.VideoLibrary
import androidx.compose.material.icons.outlined.WifiOff
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Clear
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.techfox.weyoung.ui.theme.AppMotion

/**
 * Size scale for the Empty State component.
 */
enum class EmptyStateSize {
    /** Full-screen or full-tab empty state with generous typography and 64dp icon */
    Default,

    /** Compact/inline empty state suitable for bottom sheets, dialogs, or embedded cards */
    Compact,

    /** Minimal inline empty state with subtle 28dp icon */
    Minimal
}

/**
 * Color tone styling mapping directly to Material Design 3 semantic color tokens.
 */
enum class EmptyStateTone {
    /** Surface container neutral tone */
    Neutral,

    /** Primary tonal highlight */
    Primary,

    /** Secondary tonal highlight */
    Secondary,

    /** Tertiary tonal highlight */
    Tertiary,

    /** Error tonal highlight for error/offline states */
    Error
}

/**
 * Action model for Empty State Call-to-Actions (CTAs).
 */
@Immutable
data class EmptyStateAction(
    val label: String,
    val onClick: () -> Unit,
    val icon: ImageVector? = null,
    val isTonal: Boolean = false,
    val enabled: Boolean = true
)

/**
 * Material Design 3 Global Empty State Component.
 *
 * Provides a standardized, highly accessible, and visually stunning empty state layout
 * across the application. Ensures consistent UX, expressive MD3 animations, proper tonal
 * contrast pairing, responsive padding, and comfortable readability constraints.
 *
 * @param title Primary title describing what is missing or what state the view is in.
 * @param modifier Modifier applied to the outer layout container.
 * @param description Optional supportive message explaining context or suggesting next steps.
 * @param icon Optional ImageVector displayed directly (uncontained).
 * @param tone Tone applied to the icon and action accents (Neutral, Primary, Secondary, Tertiary, Error).
 * @param size Layout size variant (Default, Compact, Minimal).
 * @param primaryAction Optional primary Call to Action button (uses ExpressiveButton / ExpressiveIconButton).
 * @param secondaryAction Optional secondary recovery button.
 * @param customBadge Optional custom composable for the hero area (e.g., custom animated illustration).
 * @param extraContent Optional arbitrary composable rendered below actions.
 */
@Composable
fun EmptyState(
    title: String,
    modifier: Modifier = Modifier,
    description: String? = null,
    icon: ImageVector? = null,
    tone: EmptyStateTone = EmptyStateTone.Neutral,
    size: EmptyStateSize = EmptyStateSize.Default,
    primaryAction: EmptyStateAction? = null,
    secondaryAction: EmptyStateAction? = null,
    customBadge: (@Composable () -> Unit)? = null,
    extraContent: (@Composable () -> Unit)? = null
) {
    val shouldReduceMotion = AppMotion.shouldReduceMotion()
    val enterAnimProgress = remember { Animatable(if (shouldReduceMotion) 1f else 0f) }

    LaunchedEffect(Unit) {
        if (!shouldReduceMotion) {
            enterAnimProgress.animateTo(
                targetValue = 1f,
                animationSpec = spring(
                    dampingRatio = 0.82f,
                    stiffness = Spring.StiffnessMediumLow
                )
            )
        }
    }

    val iconColor = when (tone) {
        EmptyStateTone.Neutral -> MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.85f)
        EmptyStateTone.Primary -> MaterialTheme.colorScheme.primary
        EmptyStateTone.Secondary -> MaterialTheme.colorScheme.secondary
        EmptyStateTone.Tertiary -> MaterialTheme.colorScheme.tertiary
        EmptyStateTone.Error -> MaterialTheme.colorScheme.error
    }

    val iconSize = when (size) {
        EmptyStateSize.Default -> 64.dp
        EmptyStateSize.Compact -> 44.dp
        EmptyStateSize.Minimal -> 28.dp
    }

    val contentSpacing = when (size) {
        EmptyStateSize.Default -> 16.dp
        EmptyStateSize.Compact -> 12.dp
        EmptyStateSize.Minimal -> 8.dp
    }

    val outerPadding = when (size) {
        EmptyStateSize.Default -> PaddingValues(horizontal = 32.dp, vertical = 24.dp)
        EmptyStateSize.Compact -> PaddingValues(horizontal = 20.dp, vertical = 16.dp)
        EmptyStateSize.Minimal -> PaddingValues(horizontal = 12.dp, vertical = 8.dp)
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .padding(outerPadding),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = if (size == EmptyStateSize.Default) 360.dp else 300.dp)
                .graphicsLayer {
                    val p = enterAnimProgress.value
                    scaleX = p
                    scaleY = p
                    alpha = p
                },
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(contentSpacing, Alignment.CenterVertically)
        ) {
            // 1. Hero Icon (Direct, uncontained icon)
            if (customBadge != null) {
                customBadge()
            } else if (icon != null) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = iconColor,
                    modifier = Modifier.size(iconSize)
                )
            }

            // 2. Texts (Title & Supporting Description)
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(if (size == EmptyStateSize.Minimal) 4.dp else 8.dp)
            ) {
                Text(
                    text = title,
                    style = when (size) {
                        EmptyStateSize.Default -> MaterialTheme.typography.titleLarge
                        EmptyStateSize.Compact -> MaterialTheme.typography.titleMedium
                        EmptyStateSize.Minimal -> MaterialTheme.typography.titleSmall
                    }.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.semantics { heading() }
                )

                if (!description.isNullOrBlank()) {
                    Text(
                        text = description,
                        style = when (size) {
                            EmptyStateSize.Default -> MaterialTheme.typography.bodyMedium
                            EmptyStateSize.Compact -> MaterialTheme.typography.bodySmall
                            EmptyStateSize.Minimal -> MaterialTheme.typography.labelSmall
                        },
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center,
                        lineHeight = if (size == EmptyStateSize.Default) 20.sp else 18.sp
                    )
                }
            }

            // 3. Action Buttons (Using ExpressiveButton / ExpressiveIconButton)
            if (primaryAction != null || secondaryAction != null) {
                Spacer(modifier = Modifier.height(if (size == EmptyStateSize.Default) 8.dp else 4.dp))

                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    if (primaryAction != null) {
                        val (primaryContainerColor, primaryContentColor) = when {
                            tone == EmptyStateTone.Error -> Pair(
                                MaterialTheme.colorScheme.errorContainer,
                                MaterialTheme.colorScheme.onErrorContainer
                            )
                            primaryAction.isTonal -> Pair(
                                MaterialTheme.colorScheme.surfaceContainerHigh,
                                MaterialTheme.colorScheme.onSurface
                            )
                            tone == EmptyStateTone.Primary -> Pair(
                                MaterialTheme.colorScheme.primary,
                                MaterialTheme.colorScheme.onPrimary
                            )
                            tone == EmptyStateTone.Secondary -> Pair(
                                MaterialTheme.colorScheme.secondary,
                                MaterialTheme.colorScheme.onSecondary
                            )
                            tone == EmptyStateTone.Tertiary -> Pair(
                                MaterialTheme.colorScheme.tertiary,
                                MaterialTheme.colorScheme.onTertiary
                            )
                            else -> Pair(
                                MaterialTheme.colorScheme.primary,
                                MaterialTheme.colorScheme.onPrimary
                            )
                        }

                        if (primaryAction.label.isNotBlank()) {
                            ExpressiveButton(
                                onClick = primaryAction.onClick,
                                text = primaryAction.label,
                                icon = primaryAction.icon,
                                containerColor = primaryContainerColor,
                                contentColor = primaryContentColor,
                                enabled = primaryAction.enabled
                            )
                        } else if (primaryAction.icon != null) {
                            ExpressiveIconButton(
                                onClick = primaryAction.onClick,
                                icon = primaryAction.icon,
                                contentDescription = primaryAction.label.ifEmpty { null },
                                containerColor = primaryContainerColor,
                                contentColor = primaryContentColor
                            )
                        }
                    }

                    if (secondaryAction != null) {
                        if (secondaryAction.label.isNotBlank()) {
                            ExpressiveButton(
                                onClick = secondaryAction.onClick,
                                text = secondaryAction.label,
                                icon = secondaryAction.icon,
                                containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
                                contentColor = MaterialTheme.colorScheme.onSurface,
                                enabled = secondaryAction.enabled
                            )
                        } else if (secondaryAction.icon != null) {
                            ExpressiveIconButton(
                                onClick = secondaryAction.onClick,
                                icon = secondaryAction.icon,
                                contentDescription = secondaryAction.label.ifEmpty { null },
                                containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
                                contentColor = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }

            // 4. Custom slot content
            if (extraContent != null) {
                extraContent()
            }
        }
    }
}

/**
 * Compact inline variant of Empty State for bottom sheets, cards, and smaller modules.
 */
@Composable
fun CompactEmptyState(
    title: String,
    modifier: Modifier = Modifier,
    description: String? = null,
    icon: ImageVector? = null,
    tone: EmptyStateTone = EmptyStateTone.Neutral,
    action: EmptyStateAction? = null
) {
    EmptyState(
        title = title,
        modifier = modifier,
        description = description,
        icon = icon,
        tone = tone,
        size = EmptyStateSize.Compact,
        primaryAction = action
    )
}

/**
 * Backwards compatible drop-in replacement for existing EmptyStateView calls.
 */
@Composable
fun EmptyStateView(
    title: String,
    modifier: Modifier = Modifier,
    description: String = "Add some videos and they will show up here.",
    icon: ImageVector = Icons.Outlined.FolderOpen,
    action: EmptyStateAction? = null
) {
    EmptyState(
        title = title,
        description = description,
        icon = icon,
        modifier = modifier,
        primaryAction = action
    )
}

typealias EmptyStateDefaults = EmptyStatePresets

/**
 * Ready-to-use semantic presets covering the most common scenarios across Cubu.
 */
object EmptyStatePresets {

    @Composable
    fun NoSearchResults(
        modifier: Modifier = Modifier,
        query: String? = null,
        onClear: (() -> Unit)? = null
    ) {
        val description = if (!query.isNullOrBlank()) {
            "We couldn't find anything matching \"$query\". Try checking for typos or using different keywords."
        } else {
            "No results found for your search query. Try different keywords or filters."
        }

        EmptyState(
            title = "No results found",
            description = description,
            icon = Icons.Outlined.SearchOff,
            tone = EmptyStateTone.Neutral,
            modifier = modifier,
            primaryAction = if (onClear != null) {
                EmptyStateAction(
                    label = "Clear Search",
                    onClick = onClear,
                    icon = Icons.Rounded.Clear,
                    isTonal = true
                )
            } else null
        )
    }

    @Composable
    fun NoPlaylists(
        modifier: Modifier = Modifier,
        onCreatePlaylist: (() -> Unit)? = null
    ) {
        EmptyState(
            title = "No Playlists Yet",
            description = "Organize your favorite videos into custom playlists for seamless watching.",
            icon = Icons.Outlined.VideoLibrary,
            tone = EmptyStateTone.Primary,
            modifier = modifier,
            primaryAction = if (onCreatePlaylist != null) {
                EmptyStateAction(
                    label = "New Playlist",
                    onClick = onCreatePlaylist,
                    icon = Icons.Rounded.Add
                )
            } else null
        )
    }

    @Composable
    fun NoWatchlist(
        modifier: Modifier = Modifier,
        onExplore: (() -> Unit)? = null
    ) {
        EmptyState(
            title = "Your Watchlist is Empty",
            description = "Save interesting videos to your watchlist to watch them later whenever you want.",
            icon = Icons.Outlined.BookmarkBorder,
            tone = EmptyStateTone.Primary,
            modifier = modifier,
            primaryAction = if (onExplore != null) {
                EmptyStateAction(
                    label = "Explore Videos",
                    onClick = onExplore,
                    icon = Icons.Outlined.Explore,
                    isTonal = true
                )
            } else null
        )
    }

    @Composable
    fun NoLikedVideos(
        modifier: Modifier = Modifier,
        onExplore: (() -> Unit)? = null
    ) {
        EmptyState(
            title = "No Liked Videos",
            description = "Videos you like will appear here for quick access anytime.",
            icon = Icons.Outlined.FavoriteBorder,
            tone = EmptyStateTone.Tertiary,
            modifier = modifier,
            primaryAction = if (onExplore != null) {
                EmptyStateAction(
                    label = "Find Videos",
                    onClick = onExplore,
                    icon = Icons.Outlined.Explore,
                    isTonal = true
                )
            } else null
        )
    }

    @Composable
    fun NoHistory(
        modifier: Modifier = Modifier,
        onExplore: (() -> Unit)? = null
    ) {
        EmptyState(
            title = "No Watch History",
            description = "Videos you start watching will be remembered here so you can pick up right where you left off.",
            icon = Icons.Outlined.History,
            tone = EmptyStateTone.Neutral,
            modifier = modifier,
            primaryAction = if (onExplore != null) {
                EmptyStateAction(
                    label = "Browse Videos",
                    onClick = onExplore,
                    icon = Icons.Outlined.Explore,
                    isTonal = true
                )
            } else null
        )
    }

    @Composable
    fun NoRecords(
        modifier: Modifier = Modifier,
        onExplore: (() -> Unit)? = null
    ) {
        EmptyState(
            title = "No Records Yet",
            description = "Special events and recorded items will appear here once logged.",
            icon = Icons.Outlined.HourglassEmpty,
            tone = EmptyStateTone.Secondary,
            modifier = modifier,
            primaryAction = if (onExplore != null) {
                EmptyStateAction(
                    label = "Explore",
                    onClick = onExplore,
                    icon = Icons.Outlined.Explore,
                    isTonal = true
                )
            } else null
        )
    }

    @Composable
    fun NoPhotos(
        modifier: Modifier = Modifier,
        onRefresh: (() -> Unit)? = null
    ) {
        EmptyState(
            title = "No Photos Found",
            description = "There are no photo albums in this section. Pull down or tap below to refresh.",
            icon = Icons.Outlined.PermMedia,
            tone = EmptyStateTone.Neutral,
            modifier = modifier,
            primaryAction = if (onRefresh != null) {
                EmptyStateAction(
                    label = "Refresh",
                    onClick = onRefresh,
                    icon = Icons.Rounded.Refresh,
                    isTonal = true
                )
            } else null
        )
    }

    @Composable
    fun NoModels(
        modifier: Modifier = Modifier,
        onRefresh: (() -> Unit)? = null
    ) {
        EmptyState(
            title = "No Models Found",
            description = "No profiles found in this category. Try checking back later or refreshing.",
            icon = Icons.Outlined.PersonOutline,
            tone = EmptyStateTone.Neutral,
            modifier = modifier,
            primaryAction = if (onRefresh != null) {
                EmptyStateAction(
                    label = "Refresh",
                    onClick = onRefresh,
                    icon = Icons.Rounded.Refresh,
                    isTonal = true
                )
            } else null
        )
    }

    @Composable
    fun NoShows(
        modifier: Modifier = Modifier,
        onRefresh: (() -> Unit)? = null
    ) {
        EmptyState(
            title = "No Shows Found",
            description = "There are no shows available in this view. Pull down or tap to refresh.",
            icon = Icons.Outlined.Tv,
            tone = EmptyStateTone.Neutral,
            modifier = modifier,
            primaryAction = if (onRefresh != null) {
                EmptyStateAction(
                    label = "Refresh",
                    onClick = onRefresh,
                    icon = Icons.Rounded.Refresh,
                    isTonal = true
                )
            } else null
        )
    }

    @Composable
    fun NoMagazines(
        modifier: Modifier = Modifier,
        onRefresh: (() -> Unit)? = null
    ) {
        EmptyState(
            title = "No Magazines Found",
            description = "There are no magazines or issues in this section. Tap to refresh.",
            icon = Icons.AutoMirrored.Outlined.Article,
            tone = EmptyStateTone.Neutral,
            modifier = modifier,
            primaryAction = if (onRefresh != null) {
                EmptyStateAction(
                    label = "Refresh",
                    onClick = onRefresh,
                    icon = Icons.Rounded.Refresh,
                    isTonal = true
                )
            } else null
        )
    }

    @Composable
    fun NoComments(
        modifier: Modifier = Modifier
    ) {
        CompactEmptyState(
            title = "No Comments Yet",
            description = "Comments are not available for this video right now.",
            icon = Icons.Outlined.ChatBubbleOutline,
            tone = EmptyStateTone.Neutral,
            modifier = modifier
        )
    }

    @Composable
    fun NoSessions(
        modifier: Modifier = Modifier
    ) {
        CompactEmptyState(
            title = "No Sessions Recorded",
            description = "Lock & unlock the phone while the app is active to record your first analytics session!",
            icon = Icons.Outlined.InsertChartOutlined,
            tone = EmptyStateTone.Primary,
            modifier = modifier
        )
    }

    @Composable
    fun NetworkError(
        modifier: Modifier = Modifier,
        message: String = "Unable to connect. Please check your internet connection and try again.",
        onRetry: (() -> Unit)? = null
    ) {
        EmptyState(
            title = "Connection Error",
            description = message,
            icon = Icons.Outlined.WifiOff,
            tone = EmptyStateTone.Error,
            modifier = modifier,
            primaryAction = if (onRetry != null) {
                EmptyStateAction(
                    label = "Try Again",
                    onClick = onRetry,
                    icon = Icons.Rounded.Refresh
                )
            } else null
        )
    }

    @Composable
    fun GenericEmpty(
        modifier: Modifier = Modifier,
        title: String,
        description: String? = null,
        icon: ImageVector = Icons.Outlined.Inbox,
        tone: EmptyStateTone = EmptyStateTone.Neutral,
        actionLabel: String? = null,
        onAction: (() -> Unit)? = null
    ) {
        EmptyState(
            title = title,
            description = description,
            icon = icon,
            tone = tone,
            modifier = modifier,
            primaryAction = if (actionLabel != null && onAction != null) {
                EmptyStateAction(
                    label = actionLabel,
                    onClick = onAction,
                    isTonal = true
                )
            } else null
        )
    }
}
