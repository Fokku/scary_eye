# Scary Eye - UI Design Document

> User Interface specifications and screen designs for the Scary Eye AR application

---

## Table of Contents

1. [Design Philosophy](#design-philosophy)
2. [Color Palette](#color-palette)
3. [Typography](#typography)
4. [Screen Overview](#screen-overview)
5. [Screen Specifications](#screen-specifications)
6. [Navigation Flow](#navigation-flow)
7. [Components](#components)
8. [Animations](#animations)
9. [Accessibility](#accessibility)

---

## Design Philosophy

Scary Eye follows a **dark-themed, immersive design** that complements the AR camera experience. The UI is minimal and unobtrusive during AR interactions, with controls appearing contextually. Key principles:

- **Camera-first**: UI elements don't obstruct the camera view
- **Playful but intuitive**: Friendly animations without sacrificing usability
- **Contextual controls**: Show controls only when needed
- **High contrast**: Ensure visibility over varied camera backgrounds

---

## Color Palette

| Name | Hex | Usage |
|------|-----|-------|
| **Primary** | `#6C63FF` | Buttons, accents, interactive elements |
| **Secondary** | `#FF6584` | Highlights, notifications, character accents |
| **Background** | `#121212` | Main background, overlays |
| **Surface** | `#1E1E1E` | Cards, dialogs, bottom sheets |
| **On Surface** | `#FFFFFF` | Primary text |
| **On Surface Variant** | `#B0B0B0` | Secondary text |
| **Success** | `#4CAF50` | Confirmations, saves |
| **Error** | `#F44336` | Errors, warnings |

---

## Typography

| Style | Font | Size | Weight | Usage |
|-------|------|------|--------|-------|
| **H1** | Poppins | 32sp | Bold | Screen titles |
| **H2** | Poppins | 24sp | SemiBold | Section headers |
| **H3** | Poppins | 20sp | Medium | Card titles |
| **Body1** | Inter | 16sp | Regular | Primary content |
| **Body2** | Inter | 14sp | Regular | Secondary content |
| **Caption** | Inter | 12sp | Regular | Labels, hints |
| **Button** | Poppins | 14sp | SemiBold | Button text |

---

## Screen Overview

```
┌─────────────────────────────────────────────────────────────────┐
│                        APP SCREENS                               │
├─────────────────────────────────────────────────────────────────┤
│                                                                  │
│  ┌──────────┐    ┌──────────┐    ┌──────────┐    ┌──────────┐  │
│  │  Splash  │───▶│  Onboard │───▶│   Main   │───▶│ Character│  │
│  │  Screen  │    │  Screen  │    │  Camera  │    │  Dialog  │  │
│  └──────────┘    └──────────┘    └──────────┘    └──────────┘  │
│                                        │                         │
│                                        ▼                         │
│                       ┌──────────┬──────────┬──────────┐        │
│                       │Favorites │ Gallery  │ Settings │        │
│                       │  Screen  │  Screen  │  Screen  │        │
│                       └──────────┴──────────┴──────────┘        │
│                                                                  │
└─────────────────────────────────────────────────────────────────┘
```

### Screen List

1. **Splash Screen** - App launch with logo animation
2. **Onboarding Screen** - First-time user tutorial (3 pages)
3. **Main Camera Screen** - AR camera with object detection
4. **Character Dialog Screen** - Character interaction overlay
5. **Favorites Screen** - Saved characters collection
6. **Gallery Screen** - Captured scenes and screenshots
7. **Settings Screen** - App configuration

---

## Screen Specifications

### 1. Splash Screen

```
┌─────────────────────────────────┐
│                                 │
│                                 │
│                                 │
│         ┌───────────┐           │
│         │    👁️     │           │
│         │  SCARY    │           │
│         │   EYE     │           │
│         └───────────┘           │
│                                 │
│         ● ○ ○ loading           │
│                                 │
│                                 │
└─────────────────────────────────┘
```

**Specifications:**
- Duration: 2-3 seconds
- Logo animation: Eyes blink effect
- Background: Gradient from `#121212` to `#1E1E1E`
- Transitions to Onboarding (first launch) or Main Camera

---

### 2. Onboarding Screen

```
┌─────────────────────────────────┐
│                          [Skip] │
│                                 │
│     ┌─────────────────────┐     │
│     │                     │     │
│     │   [Illustration]    │     │
│     │                     │     │
│     └─────────────────────┘     │
│                                 │
│      "Point your camera at      │
│       any object to begin"      │
│                                 │
│           ○ ● ○                 │
│                                 │
│     ┌─────────────────────┐     │
│     │       Next          │     │
│     └─────────────────────┘     │
└─────────────────────────────────┘
```

**Pages:**
1. **Scan Objects** - "Point your camera at any object to discover characters"
2. **Tap to Interact** - "Tap on the eyes to bring characters to life"
3. **Voice Chat** - "Talk to your characters using your voice"

**Specifications:**
- Swipeable page indicator
- Skip button (top-right)
- Primary button advances pages
- Final page: "Get Started" button

---

### 3. Main Camera Screen

```
┌─────────────────────────────────┐
│ [☰]                       [⚙️] │
│                                 │
│                                 │
│     ┌─────┐                     │
│     │ 👁️👁️│  ← Detected object  │
│     └─────┘    with eyes        │
│                                 │
│            ┌─────┐              │
│            │ 👁️👁️│              │
│            └─────┘              │
│                                 │
│                                 │
│                                 │
│  [🎤]              [📷] [❤️]   │
└─────────────────────────────────┘
```

**Elements:**
| Element | Position | Function |
|---------|----------|----------|
| Menu Button | Top-left | Opens navigation drawer |
| Settings | Top-right | Quick settings access |
| AR View | Center | Camera feed with eye overlays |
| Voice Button | Bottom-left | Hold to speak |
| Capture Button | Bottom-center | Screenshot/record |
| Favorites Button | Bottom-right | Quick save character |

**Interactions:**
- Tap on eyes → Opens Character Dialog
- Tap anywhere → Generate character at location
- Long press voice button → Voice input mode
- Pinch → Zoom camera

---

### 4. Character Dialog Screen

```
┌─────────────────────────────────┐
│                           [✕]  │
│                                 │
│         ┌─────────────┐         │
│         │             │         │
│         │  Character  │         │
│         │    Face     │         │
│         │             │         │
│         └─────────────┘         │
│                                 │
│          "Cuppa Joe"            │
│     ─────────────────────       │
│  ┌─────────────────────────┐    │
│  │ "Rise and shine! Ready  │    │
│  │  to start the day?"     │    │
│  └─────────────────────────┘    │
│                                 │
│  [🎤 Hold to speak...]          │
│                                 │
│  [❤️ Save]      [🔊 Voice]      │
└─────────────────────────────────┘
```

**Specifications:**
- Semi-transparent overlay (80% opacity)
- Character face rendered in AR or as 2D
- Character name with personality badge
- Speech bubble for dialogue
- Scrollable conversation history
- Voice input button (hold-to-talk)
- Save to favorites button
- Voice toggle (mute/unmute TTS)

**Character Info Panel (expandable):**
```
┌─────────────────────────────────┐
│  Cuppa Joe                  [▲] │
├─────────────────────────────────┤
│  Personality: Energetic, warm   │
│  Object: Coffee Mug             │
│  Mood: Excited                  │
│  Created: Just now              │
└─────────────────────────────────┘
```

---

### 5. Favorites Screen

```
┌─────────────────────────────────┐
│ [←]     Favorites         [🔍] │
├─────────────────────────────────┤
│                                 │
│  ┌─────────┐  ┌─────────┐      │
│  │  👁️👁️   │  │  👁️👁️   │      │
│  │ Cuppa   │  │ Lampy   │      │
│  │  Joe    │  │         │      │
│  │ ☕ Mug  │  │ 💡 Lamp │      │
│  └─────────┘  └─────────┘      │
│                                 │
│  ┌─────────┐  ┌─────────┐      │
│  │  👁️👁️   │  │  👁️👁️   │      │
│  │ Planty  │  │ Sir     │      │
│  │         │  │ Clicks  │      │
│  │ 🌱 Plant│  │ 🖱️ Mouse│      │
│  └─────────┘  └─────────┘      │
│                                 │
│  ──────────────────────────     │
│  4 characters saved             │
└─────────────────────────────────┘
```

**Specifications:**
- Grid layout (2 columns)
- Character card shows: avatar, name, object type
- Tap card → View character details
- Long press → Delete option
- Search/filter by object type
- Sort by: Recent, Name, Object Type

**Character Detail View:**
```
┌─────────────────────────────────┐
│ [←]      Cuppa Joe        [⋮]  │
├─────────────────────────────────┤
│                                 │
│         ┌───────────┐           │
│         │           │           │
│         │  Avatar   │           │
│         │           │           │
│         └───────────┘           │
│                                 │
│  Name: Cuppa Joe                │
│  Object: Coffee Mug             │
│  Created: Jan 15, 2026          │
│                                 │
│  Personality:                   │
│  "Warm and energetic, loves     │
│   morning conversations..."     │
│                                 │
│  ┌─────────────────────────┐    │
│  │     Chat Again          │    │
│  └─────────────────────────┘    │
│                                 │
│  [Share]           [Delete]     │
└─────────────────────────────────┘
```

---

### 6. Gallery Screen

```
┌─────────────────────────────────┐
│ [←]       Gallery         [🔍] │
├─────────────────────────────────┤
│  [Photos]  [Videos]             │
├─────────────────────────────────┤
│                                 │
│  ┌───────┐ ┌───────┐ ┌───────┐ │
│  │ 📸    │ │ 📸    │ │ 📸    │ │
│  │       │ │       │ │       │ │
│  │ 01/15 │ │ 01/14 │ │ 01/14 │ │
│  └───────┘ └───────┘ └───────┘ │
│                                 │
│  ┌───────┐ ┌───────┐ ┌───────┐ │
│  │ 🎬    │ │ 📸    │ │ 📸    │ │
│  │       │ │       │ │       │ │
│  │ 01/13 │ │ 01/12 │ │ 01/12 │ │
│  └───────┘ └───────┘ └───────┘ │
│                                 │
└─────────────────────────────────┘
```

**Specifications:**
- Tab bar: Photos / Videos
- Grid layout (3 columns)
- Thumbnail with date label
- Video indicator overlay
- Tap → Full-screen preview
- Multi-select mode for batch actions
- Share/Delete options

---

### 7. Settings Screen

```
┌─────────────────────────────────┐
│ [←]       Settings              │
├─────────────────────────────────┤
│                                 │
│  GENERAL                        │
│  ┌─────────────────────────┐    │
│  │ Language          [EN ▼]│    │
│  ├─────────────────────────┤    │
│  │ Dark Mode         [🔘]  │    │
│  ├─────────────────────────┤    │
│  │ Notifications     [🔘]  │    │
│  └─────────────────────────┘    │
│                                 │
│  VOICE                          │
│  ┌─────────────────────────┐    │
│  │ Voice Output      [🔘]  │    │
│  ├─────────────────────────┤    │
│  │ Speech Speed    [━━●━━] │    │
│  ├─────────────────────────┤    │
│  │ Voice Pitch     [━●━━━] │    │
│  └─────────────────────────┘    │
│                                 │
│  AR SETTINGS                    │
│  ┌─────────────────────────┐    │
│  │ Auto-detect Eyes  [🔘]  │    │
│  ├─────────────────────────┤    │
│  │ Detection Sens. [━━━●━] │    │
│  ├─────────────────────────┤    │
│  │ Eye Style       [Cute▼] │    │
│  └─────────────────────────┘    │
│                                 │
│  ABOUT                          │
│  ┌─────────────────────────┐    │
│  │ Version              1.0│    │
│  ├─────────────────────────┤    │
│  │ Privacy Policy       [→]│    │
│  ├─────────────────────────┤    │
│  │ Terms of Service     [→]│    │
│  └─────────────────────────┘    │
│                                 │
└─────────────────────────────────┘
```

**Settings Categories:**

1. **General**
   - Language selection
   - Dark/Light mode toggle
   - Notification preferences

2. **Voice**
   - TTS on/off
   - Speech speed slider
   - Voice pitch slider

3. **AR Settings**
   - Auto-detect eyes toggle
   - Detection sensitivity
   - Eye style selection (Cute, Scary, Cartoon, Realistic)

4. **About**
   - App version
   - Privacy policy
   - Terms of service
   - Licenses

---

## Navigation Flow

```mermaid
flowchart TD
    Splash[Splash Screen] --> CheckFirst{First Launch?}
    CheckFirst -->|Yes| Onboard[Onboarding]
    CheckFirst -->|No| Main[Main Camera]
    Onboard --> Main
    
    Main --> CharDialog[Character Dialog]
    CharDialog --> Main
    CharDialog --> SaveFav[Save to Favorites]
    
    Main --> NavDrawer[Navigation Drawer]
    NavDrawer --> Favorites[Favorites Screen]
    NavDrawer --> Gallery[Gallery Screen]
    NavDrawer --> Settings[Settings Screen]
    
    Favorites --> CharDetail[Character Detail]
    CharDetail --> CharDialog
    
    Gallery --> MediaView[Media Viewer]
    
    Settings --> Main
    Favorites --> Main
    Gallery --> Main
```

### Navigation Drawer

```
┌─────────────────────────────────┐
│  ┌──────────┐                   │
│  │  👁️ 👁️   │  Scary Eye       │
│  └──────────┘  v1.0.0           │
├─────────────────────────────────┤
│                                 │
│  📷  Camera                     │
│  ❤️  Favorites                  │
│  🖼️  Gallery                    │
│  ⚙️  Settings                   │
│                                 │
├─────────────────────────────────┤
│  📤  Share App                  │
│  ⭐  Rate Us                    │
└─────────────────────────────────┘
```

---

## Components

### 1. Eye Overlay Component

```
┌───────────────────┐
│    👁️       👁️    │  ← Animated blinking
│                   │
│   [Object Name]   │  ← Label (optional)
└───────────────────┘
```

**Properties:**
- `eyeStyle`: Enum (Cute, Scary, Cartoon, Realistic)
- `blinkRate`: Float (seconds between blinks)
- `trackingEnabled`: Boolean
- `showLabel`: Boolean

### 2. Voice Input Button

```
       ┌─────┐
       │ 🎤  │  ← Default state
       └─────┘

       ┌─────┐
       │ 🔴  │  ← Recording state (pulsing)
       └─────┘
       
   "Listening..."
```

**States:**
- Default: Microphone icon
- Pressed: Red recording indicator with pulse animation
- Processing: Loading spinner
- Error: Shake animation with error message

### 3. Character Card

```
┌─────────────────┐
│    ┌─────┐      │
│    │👁️ 👁️│      │
│    └─────┘      │
│                 │
│   Cuppa Joe     │
│   ☕ Coffee Mug │
│                 │
│  [💬]    [❤️]   │
└─────────────────┘
```

**Properties:**
- `characterName`: String
- `objectType`: String
- `avatar`: Drawable
- `isFavorite`: Boolean

### 4. Speech Bubble

```
┌─────────────────────────┐
│ "Hello! I'm Cuppa Joe,  │
│  your friendly coffee   │
│  companion!"            │
└──────────┬──────────────┘
           ▼
```

**Properties:**
- `text`: String
- `isUserMessage`: Boolean (affects alignment)
- `timestamp`: DateTime
- `showTypingIndicator`: Boolean

### 5. Bottom Action Bar

```
┌─────────────────────────────────┐
│  [🎤]        [📷]        [❤️]  │
│  Voice      Capture      Save   │
└─────────────────────────────────┘
```

---

## Animations

### Eye Animations

| Animation | Trigger | Duration |
|-----------|---------|----------|
| Blink | Periodic (3-5s) | 150ms |
| Look Around | Idle | 500ms |
| Widen (Surprise) | Character appears | 200ms |
| Squint | Processing | 300ms |

### Screen Transitions

| Transition | Animation |
|------------|-----------|
| Splash → Main | Fade out with scale |
| Main → Character Dialog | Slide up from bottom |
| Character Dialog → Main | Slide down |
| Navigation | Shared element transition |

### Micro-interactions

- **Button press**: Scale down 95% → release scale 100%
- **Save to favorites**: Heart fills with bounce effect
- **Voice recording**: Pulse ring animation
- **Loading**: Three dots bounce animation
- **Error**: Horizontal shake (3 oscillations)

---

## Accessibility

### Requirements

- Minimum touch target: 48dp x 48dp
- Color contrast ratio: 4.5:1 minimum
- Screen reader support for all interactive elements
- Voice control compatibility

### Content Descriptions

```kotlin
// Example content descriptions
eyeOverlay.contentDescription = "Detected object: Coffee mug. Tap to interact"
voiceButton.contentDescription = "Hold to speak to character"
captureButton.contentDescription = "Take screenshot"
```

### Font Scaling

- Support up to 200% font scaling
- Layouts adapt to larger text sizes
- Critical UI elements remain visible

---

## Responsive Design

### Phone (Portrait)

- Single column layouts
- Bottom navigation/actions
- Full-screen camera view

### Phone (Landscape)

- Camera view with side panel for controls
- Character dialog in split view

### Tablet

- Two-pane layout for Favorites/Gallery
- Larger character cards
- Side navigation rail instead of drawer

---

## Asset Requirements

### Icons (Material Design)

- Navigation icons: 24dp
- Action icons: 24dp
- Tab icons: 24dp

### Eye Assets

| Style | Files Required |
|-------|----------------|
| Cute | eye_cute_open.png, eye_cute_closed.png |
| Scary | eye_scary_open.png, eye_scary_closed.png |
| Cartoon | eye_cartoon_open.png, eye_cartoon_closed.png |
| Realistic | eye_realistic_open.png, eye_realistic_closed.png |

### App Icon

- Foreground: Eye logo
- Background: Gradient (#6C63FF → #FF6584)
- Adaptive icon support

---

## Implementation Notes

### Jetpack Compose Structure

```kotlin
// Main navigation graph
@Composable
fun ScaryEyeNavGraph(navController: NavHostController) {
    NavHost(navController, startDestination = "splash") {
        composable("splash") { SplashScreen(navController) }
        composable("onboarding") { OnboardingScreen(navController) }
        composable("camera") { MainCameraScreen(navController) }
        composable("favorites") { FavoritesScreen(navController) }
        composable("gallery") { GalleryScreen(navController) }
        composable("settings") { SettingsScreen(navController) }
        composable("character/{id}") { CharacterDetailScreen(navController) }
    }
}
```

### State Management

```kotlin
// UI State for Main Camera Screen
data class CameraUiState(
    val isDetecting: Boolean = true,
    val detectedObjects: List<DetectedObject> = emptyList(),
    val activeCharacter: Character? = null,
    val isRecording: Boolean = false,
    val error: String? = null
)
```
