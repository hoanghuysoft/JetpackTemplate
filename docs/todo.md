# Jetpack Compose Performance Optimization Checklist

> Generated from audit following `/jetpack-compose-performance` guidelines.
> Track and check off tasks as they are implemented and verified.

---

## 🚀 Priority 1: Phase Deferral & Animation Optimization
*Eliminates recomposition of entire composable subtrees on every animation frame (60–120 FPS).*

- [x] **1.1 Defer Press Scale Animation to Draw Phase in Gallery & Card Components**
  - **Files:**
    - [`PhotoItemCard.kt:L53-L64`](file:///e:/Projects/Android%20Studio%20Project/Cubu/app/src/main/java/com/techfox/cubu/ui/gallery/components/PhotoItemCard.kt#L53-L64)
    - [`ModelItemCard.kt:L56-L67`](file:///e:/Projects/Android%20Studio%20Project/Cubu/app/src/main/java/com/techfox/cubu/ui/gallery/components/ModelItemCard.kt#L56-L67)
    - [`PhotoGalleryCard.kt:L53-L61`](file:///e:/Projects/Android%20Studio%20Project/Cubu/app/src/main/java/com/techfox/cubu/ui/gallery/components/PhotoGalleryCard.kt#L53-L61)
    - [`ModelGalleryCard.kt:L52-L60`](file:///e:/Projects/Android%20Studio%20Project/Cubu/app/src/main/java/com/techfox/cubu/ui/gallery/components/ModelGalleryCard.kt#L52-L60)
    - [`ModelVideoGridCard.kt:L53-L61`](file:///e:/Projects/Android%20Studio%20Project/Cubu/app/src/main/java/com/techfox/cubu/ui/gallery/components/ModelVideoGridCard.kt#L53-L61)
    - [`ExploreChip.kt:L43-L64`](file:///e:/Projects/Android%20Studio%20Project/Cubu/app/src/main/java/com/techfox/cubu/ui/explore/components/ExploreChip.kt#L43-L64)
  - **Status:** Completed. Replaced `Modifier.scale(scale)` with `Modifier.graphicsLayer { scaleX = scale; scaleY = scale }` to defer state reads directly to the Draw phase and skip composition during animations.

- [x] **1.2 Defer Alpha Animations to Draw Phase**
  - **Files:**
    - [`CubuSplashScreen.kt:L114, L156`](file:///e:/Projects/Android%20Studio%20Project/Cubu/app/src/main/java/com/techfox/cubu/ui/components/CubuSplashScreen.kt#L114)
    - [`EmptyState.kt:L186`](file:///e:/Projects/Android%20Studio%20Project/Cubu/app/src/main/java/com/techfox/cubu/ui/components/core/EmptyState.kt#L186)
  - **Status:** Completed. Replaced `.alpha(...)` and `.scale(...)` with `Modifier.graphicsLayer { ... }` in both splash screen and empty state transitions.

- [x] **1.3 Pass Lambda Provider for Animated Luminance to Avoid Recomposing Parent**
  - **Files:**
    - [`SavedListActivity.kt:L259, L524`](file:///e:/Projects/Android%20Studio%20Project/Cubu/app/src/main/java/com/techfox/cubu/ui/profile/SavedListActivity.kt#L259)
    - [`SavedListSearchBar.kt:L50, L77`](file:///e:/Projects/Android%20Studio%20Project/Cubu/app/src/main/java/com/techfox/cubu/ui/profile/components/SavedListSearchBar.kt#L50)
  - **Status:** Completed. Converted `luminance: Float` to `luminanceProvider: () -> Float`. State is now read strictly inside the `drawBackdrop` effects lambda during the graphics phase.

- [x] **1.4 Defer Animated Luminance Read to Draw Phase in SearchScreen**
  - **File:** [`SearchScreen.kt:L169, L503`](file:///e:/Projects/Android%20Studio%20Project/Cubu/app/src/main/java/com/techfox/cubu/ui/search/SearchScreen.kt#L169)
  - **Status:** Completed. Converted `luminanceState` from delegated `by` property to `State<Float>` and deferred the read to `luminanceState.value` strictly inside `drawBackdrop`'s `effects = { ... }` lambda. Composition is no longer triggered on each frame of the 600ms theme transition animation.

---

## 🎨 Priority 2: Graphics & Drawing Loop Allocations
*Prevents GC allocation churn and native memory reallocation in 60/120 FPS render loops.*

- [x] **2.1 Replace `Path.reset()` with `Path.rewind()` in 60/120 FPS Wavy Seekbar**
  - **File:** [`Seekbar.kt:L163, L987`](file:///e:/Projects/Android%20Studio%20Project/Cubu/app/src/main/java/com/techfox/cubu/ui/components/player/Seekbar.kt#L163)
  - **Status:** Completed. Replaced `reusablePath.reset()` and `wavyPath.reset()` with `rewind()`. Retains allocated native geometry buffers between frames in the 60/120 FPS render loops.

- [x] **2.2 Eliminate Per-Draw `Path` Allocation in Chat Bubbles**
  - **File:** [`ChatItemRow.kt:L140-L162`](file:///e:/Projects/Android%20Studio%20Project/Cubu/app/src/main/java/com/techfox/cubu/ui/chat/components/ChatItemRow.kt#L140-L162)
  - **Status:** Completed. Replaced `Canvas` and continuous `Path()` constructor allocations with `Spacer` and `Modifier.drawWithCache`, caching the triangle `Path` across draw passes.

- [x] **2.3 Migrate Legacy `Modifier.composed` in Shimmer Effect**
  - **File:** [`Shimmer.kt:L1-L38`](file:///e:/Projects/Android%20Studio%20Project/Cubu/app/src/main/java/com/techfox/cubu/ui/components/core/Shimmer.kt#L1-L38)
  - **Status:** Completed. Replaced legacy `Modifier.composed { ... }` with direct `@Composable` modifier factory overloads, removing artificial subcomposition overhead across all 42 placeholder call sites.

---

## 📜 Priority 3: Lazy Layouts & List Virtualization
*Ensures composition slot reuse during flings and eliminates list recomposition spikes.*

- [x] **3.1 Add Missing `key` and `contentType` to Virtualized Containers**
  - **Files & Locations:**
    - [`SearchScreen.kt:L264, L303`](file:///e:/Projects/Android%20Studio%20Project/Cubu/app/src/main/java/com/techfox/cubu/ui/search/SearchScreen.kt#L264): Added `key = { it.videoUrl }`, `contentType = { "search_result" }` for search results and `key = { it.slug }`, `contentType = { "category_pill" }` for categories.
    - [`PlaylistBottomSheet.kt:L80`](file:///e:/Projects/Android%20Studio%20Project/Cubu/app/src/main/java/com/techfox/cubu/ui/main/PlaylistBottomSheet.kt#L80): Added `key = { it.id }`, `contentType = { "playlist_item" }`.
    - [`CommentsBottomSheet.kt:L104`](file:///e:/Projects/Android%20Studio%20Project/Cubu/app/src/main/java/com/techfox/cubu/ui/main/CommentsBottomSheet.kt#L104): Added `key = { "${it.author}_${it.text.hashCode()}" }`, `contentType = { "comment_item" }`.
    - [`FullscreenPlayerControls.kt:L1140`](file:///e:/Projects/Android%20Studio%20Project/Cubu/app/src/main/java/com/techfox/cubu/ui/main/FullscreenPlayerControls.kt#L1140): Added `key = { it.videoUrl }`, `contentType = { "related_video_card" }`.
    - [`SavedVideoListGrid.kt:L37, L65`](file:///e:/Projects/Android%20Studio%20Project/Cubu/app/src/main/java/com/techfox/cubu/ui/profile/components/SavedVideoListGrid.kt#L37): Added `contentType = { "saved_video_grid" }` and `contentType = { "saved_video_row" }`.
    - [`ModelsListScreen.kt:L170`](file:///e:/Projects/Android%20Studio%20Project/Cubu/app/src/main/java/com/techfox/cubu/ui/gallery/ModelsListScreen.kt#L170): Added `contentType = { "model_item" }`.
    - [`PhotosListScreen.kt:L171`](file:///e:/Projects/Android%20Studio%20Project/Cubu/app/src/main/java/com/techfox/cubu/ui/gallery/PhotosListScreen.kt#L171): Added `contentType = { "photo_item" }`.
    - [`MagazinesListScreen.kt:L171`](file:///e:/Projects/Android%20Studio%20Project/Cubu/app/src/main/java/com/techfox/cubu/ui/gallery/MagazinesListScreen.kt#L171): Added `contentType = { "magazine_item" }`.
    - [`ModelDetailScreen.kt:L218, L351`](file:///e:/Projects/Android%20Studio%20Project/Cubu/app/src/main/java/com/techfox/cubu/ui/gallery/ModelDetailScreen.kt#L218): Added `contentType = { "model_photo" }` and `contentType = { "model_video" }`.
    - [`ExploreHeader.kt:L195`](file:///e:/Projects/Android%20Studio%20Project/Cubu/app/src/main/java/com/techfox/cubu/ui/explore/components/ExploreHeader.kt#L195): Added `contentType = { "explore_tab" }`.
    - [`ShowSectionRow.kt:L93`](file:///e:/Projects/Android%20Studio%20Project/Cubu/app/src/main/java/com/techfox/cubu/ui/home/components/ShowSectionRow.kt#L93): Added `contentType = { "show_card" }`.
    - [`ExternalProvidersRow.kt:L63`](file:///e:/Projects/Android%20Studio%20Project/Cubu/app/src/main/java/com/techfox/cubu/ui/home/components/ExternalProvidersRow.kt#L63): Added `contentType = { "provider_card" }`.
  - **Status:** Completed. Ensures composition slot recycling and structure preservation across all lazy lists and grids during flings.

- [x] **3.2 Cache `chunked(2)` Collections Outside Lazy Layout Content**
  - **Files:**
    - [`SavedVideoListGrid.kt:L30`](file:///e:/Projects/Android%20Studio%20Project/Cubu/app/src/main/java/com/techfox/cubu/ui/profile/components/SavedVideoListGrid.kt#L30)
    - [`ShowListScreen.kt:L197`](file:///e:/Projects/Android%20Studio%20Project/Cubu/app/src/main/java/com/techfox/cubu/ui/home/ShowListScreen.kt#L197)
  - **Status:** Completed. Wrapped `items.chunked(2)` in `val chunked = remember(items) { items.chunked(2) }` hoisted outside the `LazyColumn` builder block, eliminating repeated allocations on every scroll/recomposition frame.

- [x] **3.3 Isolate Selection State in Lazy Items via Lambda Providers**
  - **Files:**
    - [`SavedVideoItems.kt:L52, L191`](file:///e:/Projects/Android%20Studio%20Project/Cubu/app/src/main/java/com/techfox/cubu/ui/profile/components/SavedVideoItems.kt#L52)
    - [`SavedVideoListGrid.kt:L47, L70`](file:///e:/Projects/Android%20Studio%20Project/Cubu/app/src/main/java/com/techfox/cubu/ui/profile/components/SavedVideoListGrid.kt#L47)
  - **Status:** Completed. Added `isSelectedProvider: (() -> Boolean)? = null` to `SavedVideoCard` and `SavedVideoRow` and passed `{ video.videoUrl in selectedUrls }` from `SavedVideoListGrid`. Selecting or deselecting an item no longer triggers recomposition of the outer lazy items block.

- [x] **3.4 Hoist `CompositionLocal` and Avoid Per-Item `ImageRequest` Construction**
  - **File:** [`FullscreenPlayerControls.kt:L1137`](file:///e:/Projects/Android%20Studio%20Project/Cubu/app/src/main/java/com/techfox/cubu/ui/main/FullscreenPlayerControls.kt#L1137)
  - **Status:** Completed. Hoisted `val context = LocalContext.current` once before `LazyRow`, reusing it across items instead of performing dynamic `CompositionLocal` map lookups inside item content.

- [x] **3.5 Replace `LazyRow` with Standard `Row` for Small Static Enums**
  - **File:** [`BriefCategoryTabsRow.kt:L33-L58`](file:///e:/Projects/Android%20Studio%20Project/Cubu/app/src/main/java/com/techfox/cubu/ui/brief/components/BriefCategoryTabsRow.kt#L33-L58)
  - **Status:** Completed. Replaced `LazyRow` with `Row` + `Modifier.horizontalScroll(rememberScrollState())`, eliminating lazy layout measurement, prefetching, and slot virtualization overhead for the 6-item static enum.

---

## 📐 Priority 4: Layouts & Coordinate Tracking
*Eliminates continuous layout listeners during scrolling and resolves phase backwards writes.*

- [x] **4.1 Remove Continuous `onGloballyPositioned` Listeners Inside Scroll Items**
  - **Files:**
    - [`MoviePosterCard.kt:L25, L50, L80`](file:///e:/Projects/Android%20Studio%20Project/Cubu/app/src/main/java/com/techfox/cubu/ui/home/components/MoviePosterCard.kt#L25)
    - [`DynamicPhotoGrid.kt:L40, L180, L193`](file:///e:/Projects/Android%20Studio%20Project/Cubu/app/src/main/java/com/techfox/cubu/ui/profiledetail/components/DynamicPhotoGrid.kt#L40)
    - [`DynamicVideoGrid.kt:L40, L100, L123`](file:///e:/Projects/Android%20Studio%20Project/Cubu/app/src/main/java/com/techfox/cubu/ui/profiledetail/components/DynamicVideoGrid.kt#L40)
    - [`PostCard.kt:L58, L275, L369`](file:///e:/Projects/Android%20Studio%20Project/Cubu/app/src/main/java/com/techfox/cubu/ui/profiledetail/components/PostCard.kt#L58)
    - [`GalleryBottomSheet.kt:L40, L135, L145`](file:///e:/Projects/Android%20Studio%20Project/Cubu/app/src/main/java/com/techfox/cubu/ui/main/GalleryBottomSheet.kt#L40)
    - [`ProviderHomeScreen.kt:L47, L287, L328, L420`](file:///e:/Projects/Android%20Studio%20Project/Cubu/app/src/main/java/com/techfox/cubu/ui/home/ProviderHomeScreen.kt#L47)
    - [`PhotoDetailScreen.kt:L55, L245`](file:///e:/Projects/Android%20Studio%20Project/Cubu/app/src/main/java/com/techfox/cubu/ui/gallery/PhotoDetailScreen.kt#L55)
  - **Status:** Completed. Replaced continuous `onGloballyPositioned` listeners and per-frame `MutableState` mutations with lightweight `Modifier.onPlaced { itemCoordinates = it }` (using raw local references without allocating Compose states). Coordinates and `Rect` instances are now resolved strictly on user tap (`onClick` / `clickable`) and registered with `MediaViewerRegistry` on demand.

- [x] **4.2 Eliminate Layout $\rightarrow$ Composition Phase Backwards Writes in Search Bars**
  - **Files:**
    - [`SearchScreen.kt:L188, L430`](file:///e:/Projects/Android%20Studio%20Project/Cubu/app/src/main/java/com/techfox/cubu/ui/search/SearchScreen.kt#L188)
    - [`SavedListSearchBar.kt:L45, L60`](file:///e:/Projects/Android%20Studio%20Project/Cubu/app/src/main/java/com/techfox/cubu/ui/profile/components/SavedListSearchBar.kt#L45)
    - [`SavedListActivity.kt:L265, L518`](file:///e:/Projects/Android%20Studio%20Project/Cubu/app/src/main/java/com/techfox/cubu/ui/profile/SavedListActivity.kt#L265)
  - **Status:** Completed. Removed `searchBarHeightPx` state variables and `onSizeChanged` callbacks that forced backward writes from layout to composition. Replaced with deterministic dimension tokens (`64.dp` for `SearchScreen` and `56.dp` for `SavedListActivity`), eliminating frame-2 visual jank and redundant recompositions on screen entry and IME animation.

---

## ⚡ Priority 5: Effects, Lifecycle & State Hygiene
*Prevents resource leaks, background CPU waste, and excessive coroutine dispatching.*

- [x] **5.1 Lifecycle-Aware Flow Collection (`collectAsStateWithLifecycle`) for Database Queries**
  - **Files:**
    - [`VideoPlayerOverlay.kt:L240-L243`](file:///e:/Projects/Android%20Studio%20Project/Cubu/app/src/main/java/com/techfox/cubu/ui/main/VideoPlayerOverlay.kt#L240-L243)
    - [`SavedListActivity.kt:L145-L148`](file:///e:/Projects/Android%20Studio%20Project/Cubu/app/src/main/java/com/techfox/cubu/ui/profile/SavedListActivity.kt#L145-L148)
    - [`WidgetConfigActivity.kt:L272, L650`](file:///e:/Projects/Android%20Studio%20Project/Cubu/app/src/main/java/com/techfox/cubu/WidgetConfigActivity.kt#L272)
  - **Status:** Completed. Added `androidx.lifecycle:lifecycle-runtime-compose` dependency and migrated database/DataStore flows to `collectAsStateWithLifecycle(initialValue = emptyList())`. Cold query subscriptions automatically cancel when the Activity / Composable enters background/stopped state, saving CPU and DB overhead.

- [x] **5.2 Eliminate Coroutine Churn on Drag Gestures**
  - **File:** [`VideoPlayerOverlay.kt:L675-L679`](file:///e:/Projects/Android%20Studio%20Project/Cubu/app/src/main/java/com/techfox/cubu/ui/main/VideoPlayerOverlay.kt#L675-L679)
  - **Status:** Completed. Replaced `LaunchedEffect(pipX, pipY)` with `SideEffect { GlobalPlayerManager.pipX = pipX; GlobalPlayerManager.pipY = pipY }`. Synchronizes global position synchronously at the end of each composition pass without launching, cancelling, or allocating coroutine Jobs on every pixel drag gesture.

- [x] **5.3 Combine Standalone `LaunchedEffect(Unit)` Blocks**
  - **File:** [`ProfileDetailScreen.kt:L158-L170`](file:///e:/Projects/Android%20Studio%20Project/Cubu/app/src/main/java/com/techfox/cubu/ui/profiledetail/ProfileDetailScreen.kt#L158-L170)
  - **Status:** Completed. Combined multiple standalone `LaunchedEffect(Unit)` blocks into a single lifecycle-scoped block launching child coroutines concurrently. Eliminates redundant slot table tracking and effect management overhead.

- [x] **5.4 Clean Up Dead `playerProgress` State Mutation in Player Overlay**
  - **Files:**
    - [`VideoPlayerOverlay.kt:L201, L1550, L1600`](file:///e:/Projects/Android%20Studio%20Project/Cubu/app/src/main/java/com/techfox/cubu/ui/main/VideoPlayerOverlay.kt#L201)
    - [`FullscreenPlayerControls.kt:L117, L1207`](file:///e:/Projects/Android%20Studio%20Project/Cubu/app/src/main/java/com/techfox/cubu/ui/main/FullscreenPlayerControls.kt#L117)
    - [`ExpandedPlayerControls.kt:L81, L633`](file:///e:/Projects/Android%20Studio%20Project/Cubu/app/src/main/java/com/techfox/cubu/ui/main/ExpandedPlayerControls.kt#L81)
  - **Status:** Completed. Removed dead `playerProgress` and `isPlayerControlsVisible` state variables in `VideoPlayerOverlay`, made `onProgressChange` nullable in `FullscreenPlayerControls` and `ExpandedPlayerControls`, and guarded the internal progress `SideEffect` so it only fires when a consumer is explicitly registered.

- [x] **5.5 Adopt `derivedStateOf` for Infinite Scrolling Pagination Checks**
  - **Files:**
    - [`ShowListScreen.kt:L80-L93`](file:///e:/Projects/Android%20Studio%20Project/Cubu/app/src/main/java/com/techfox/cubu/ui/home/ShowListScreen.kt#L80-L93)
    - [`PhotosListScreen.kt:L77-L91`](file:///e:/Projects/Android%20Studio%20Project/Cubu/app/src/main/java/com/techfox/cubu/ui/gallery/PhotosListScreen.kt#L77-L91)
    - [`ModelsListScreen.kt:L76-L90`](file:///e:/Projects/Android%20Studio%20Project/Cubu/app/src/main/java/com/techfox/cubu/ui/gallery/ModelsListScreen.kt#L76-L90)
    - [`MagazinesListScreen.kt:L76-L90`](file:///e:/Projects/Android%20Studio%20Project/Cubu/app/src/main/java/com/techfox/cubu/ui/gallery/MagazinesListScreen.kt#L76-L90)
    - [`ModelDetailScreen.kt:L170-L182, L304-L316`](file:///e:/Projects/Android%20Studio%20Project/Cubu/app/src/main/java/com/techfox/cubu/ui/gallery/ModelDetailScreen.kt#L170)
  - **Status:** Completed. Migrated pagination checks to idiomatic delegated `val shouldLoadMore by remember { derivedStateOf { ... } }` with `totalItemsCount > 0` guard to eliminate false-positive triggers on empty lists. Keyed `LaunchedEffect(shouldLoadMore)` directly on the boolean state so the effect only triggers when transitioning from `false` to `true`.

---

## 🚀 Release Optimizations (R8 & Baseline Profiles)

- [x] **D.1 Enable R8 Minification, Dead-Code Elimination & Resource Shrinking**
  - **Files:**
    - [`app/build.gradle.kts:L61, L66`](file:///e:/Projects/Android%20Studio%20Project/Cubu/app/build.gradle.kts#L61): Set `optimization { enable = true }` in `buildTypes.release` and configured `proguardFiles("proguard-rules.pro")`.
    - [`app/proguard-rules.pro`](file:///e:/Projects/Android%20Studio%20Project/Cubu/app/proguard-rules.pro): Added surgical rules to retain `@SerializedName` fields, `Signature` attributes for generic `TypeToken` reflection, Enum serialization, and line number tables.
    - Added `@SerializedName` annotations to all persistent data models:
      - [`SavedVideoManager.kt:L16-L37`](file:///e:/Projects/Android%20Studio%20Project/Cubu/app/src/main/java/com/techfox/cubu/utils/SavedVideoManager.kt#L16-L37): `Playlist`, `WatchedVideo`, `CummedVideo`.
      - [`CubuBackupManager.kt:L35-L42`](file:///e:/Projects/Android%20Studio%20Project/Cubu/app/src/main/java/com/techfox/cubu/utils/CubuBackupManager.kt#L35-L42): `ProfileInfoDto`.
      - [`UserSessionEntity.kt:L17-L32`](file:///e:/Projects/Android%20Studio%20Project/Cubu/app/src/main/java/com/techfox/cubu/data/local/tracker/UserSessionEntity.kt#L17-L32): `UserSessionEntity`.
      - [`ProfilePostEntity.kt:L9-L52`](file:///e:/Projects/Android%20Studio%20Project/Cubu/app/src/main/java/com/techfox/cubu/data/local/profile/ProfilePostEntity.kt#L9-L52): `PostMediaItem`, `ProfilePostEntity`.
      - [`CubuBriefModels.kt:L30-L35`](file:///e:/Projects/Android%20Studio%20Project/Cubu/app/src/main/java/com/techfox/cubu/data/brief/CubuBriefModels.kt#L30-L35): `BriefVideoItem`.
      - [`CubuNeuroModels.kt:L69, L101, L279`](file:///e:/Projects/Android%20Studio%20Project/Cubu/app/src/main/java/com/techfox/cubu/data/brain/CubuNeuroModels.kt#L69): `SessionVector`, `ContentVector`, `CubuBrain`.
      - [`OpenRouterRepository.kt:L25-L28`](file:///e:/Projects/Android%20Studio%20Project/Cubu/app/src/main/java/com/techfox/cubu/data/repository/OpenRouterRepository.kt#L25-L28): `CacheEntry`.
  - **Status:** Completed. Verified with `./gradlew assembleRelease` (R8 minification, dead code shrinking, and resource optimization executed cleanly).

- [x] **D.2 Baseline Profile Integration & On-Device Compilation**
  - **Files:**
    - [`gradle/libs.versions.toml:L44, L47`](file:///e:/Projects/Android%20Studio%20Project/Cubu/gradle/libs.versions.toml#L44): Added `androidx-profileinstaller = "1.4.1"`.
    - [`app/build.gradle.kts:L259`](file:///e:/Projects/Android%20Studio%20Project/Cubu/app/build.gradle.kts#L259): Added `implementation(libs.androidx.profileinstaller)`.
    - [`app/src/main/baselineProfiles/baseline-prof.txt`](file:///e:/Projects/Android%20Studio%20Project/Cubu/app/src/main/baselineProfiles/baseline-prof.txt): Defined curated ART AOT pre-compilation rules covering application entry, navigation, home feed layouts, ExoPlayer controls, and database repositories.
  - **Status:** Completed. Verified with `./gradlew assembleRelease` (tasks `compileReleaseArtProfile` and `expandReleaseArtProfileWildcards` bundled the profile into the release package).
