# Scary Eye

> Transform everyday objects into interactive AR characters to promote active learning

![Android](https://img.shields.io/badge/Platform-Android-green?logo=android)
![Kotlin](https://img.shields.io/badge/Language-Kotlin-purple?logo=kotlin)
![ARCore](https://img.shields.io/badge/AR-ARCore-blue?logo=google)
![TensorFlow Lite](https://img.shields.io/badge/ML-TensorFlow%20Lite-orange?logo=tensorflow)
![Gemini](https://img.shields.io/badge/AI-Gemini-blue?logo=google)
![Firebase](https://img.shields.io/badge/Backend-Firebase-yellow?logo=firebase)

---

## Overview

Scary Eye is an Android augmented reality (AR) application that transforms everyday objects into interactive characters to promote active learning. Motivated by concerns over young children's passive screen consumption, the app leverages real-world object interaction to reframe mobile device usage as an exploratory and learning-oriented experience.

Using the device camera, the application detects surrounding objects and overlays animated visual elements onto them. User interaction triggers AI-generated characters with distinct dialogue, encouraging curiosity-driven exploration of the physical environment.

**Target Users:** Children (ages 6+), families, educators, and creative professionals. The app serves as both an entertainment platform and an educational tool for teaching object recognition and creative storytelling.

### User Experience Flow

1. **Onboard** - First-time users see an introduction to core features
2. **Scan** - Point your camera at surrounding objects
3. **Discover** - Watch as animated eyes appear on detected objects
4. **Interact** - Tap on objects to generate unique AI characters with dialogue options
5. **Converse** - Engage with characters through pre-generated, age-appropriate dialogue
6. **Collect** - Earn sticker rewards and complete daily/weekly quests

---

## Features

- **Real-time Object Detection** - On-device detection using TensorFlow Lite (EfficientDet) at high frame rates
- **AR Eye Overlays** - Animated eyes anchored to detected objects via ARCore, tracking camera movement
- **AI-Generated Characters** - Each character has a unique name, personality, appearance, and dialogue via Gemini API
- **Dialogue Options** - Tap-based, pre-generated dialogue options (no voice input required)
- **Text-to-Speech Voice Output** - Characters speak responses aloud with configurable pitch and speed
- **Age-Appropriate Content** - Child-friendly language and short, readable dialogue
- **Sticker Collection** - Earn sticker rewards after interactions; view collection progress
- **Daily & Weekly Quests** - Gamified quest system with streak tracking and rewards
- **Firebase Cloud Sync** - User progress (stickers, quests, streaks) synced across devices after login
- **Offline Support** - Previously synced data viewable offline; pending updates sync when connectivity returns

---

## Technology Stack

| Component            | Technology                          |
| -------------------- | ----------------------------------- |
| **Platform**         | Android                             |
| **Language**         | Kotlin                              |
| **AR Framework**     | ARCore                              |
| **Object Detection** | TensorFlow Lite (EfficientDet-Lite) |
| **AI/LLM**           | Gemini API (Multimodal)             |
| **Voice Output**     | Android Text-to-Speech              |
| **Authentication**   | Firebase Authentication             |
| **Cloud Storage**    | Firebase Firestore                  |
| **Local Cache**      | On-device caching for offline use   |
| **UI Framework**     | Jetpack Compose                     |

---

## Architecture Overview

The system adopts a **three-layer architecture** to enforce separation of concerns:

- **Presentation Layer** - UI screens (splash, onboarding, camera, character dialogue, quests, stickers, settings) that capture user input without containing business logic
- **Application Layer** - Controllers and managers for navigation, permissions, scanning/detection, AR session handling, character generation, conversation management, quest/streak tracking, sticker management, settings, and user profiles
- **Data Access Layer** - Firebase services (auth & persistence), Gemini API, and on-device services (camera, TensorFlow Lite, ARCore, TTS engine)

Dependencies flow unidirectionally: Presentation -> Application -> Data Access.

### Data Flow

1. **Camera Input** - Frames processed by frame processor, then passed to object detection
2. **Object Detection** - EfficientDet identifies objects and bounding boxes on-device
3. **AR Positioning** - ARCore anchors animated eyes to detected object positions
4. **User Interaction** - Tap events combined with context, sent to Gemini API
5. **Character Generation** - Gemini returns character attributes and dialogue content
6. **Output** - AR overlays and character display rendered; dialogue spoken via TTS
7. **Persistence** - Interaction outcomes (characters, quest progress, rewards) saved via data access layer

---

## User Stories

| ID   | Title                          | Description                                                                 |
| ---- | ------------------------------ | --------------------------------------------------------------------------- |
| US1  | App Onboarding & Entry         | Splash screen on launch; onboarding flow for first-time users               |
| US2  | Scan Environment               | Camera view with continuous real-time object detection                       |
| US3  | Display AR Eyes on Objects     | Animated AR eye overlays anchored to detected objects                       |
| US4  | Select Object for Interaction  | Tap on object with eyes to trigger interaction; single selection at a time   |
| US5  | Generate Object Character      | Selected object generates a character with name and personality              |
| US6  | Interact Using Dialogue Options| Multiple tappable dialogue options for conversation                          |
| US7  | Character Voice Output         | TTS voice output for character responses; auto-playback                     |
| US8  | Age-Appropriate Dialogue       | Child-friendly, short, readable language                                    |
| US9  | Earn Rewards After Interaction | Sticker reward after completing an interaction (once per interaction)        |
| US10 | View Collected Rewards         | Collection screen displaying all earned stickers; persists across restarts  |
| US11 | Daily Quest                    | One daily quest that resets per day; optional and skippable                  |
| US12 | Stable Navigation & Feedback   | No crashes, clear navigation, loading states, user-friendly error messages  |

---

## Implementation Plan

Development follows an **Agile** approach with three sprints, tracked via GitHub Issues and GitHub Projects.

### Sprint 1: Core Application Foundation
- Splash screen, onboarding flow, sign-up/login, session persistence, logout
- Camera permission handling, camera setup, object detection, AR overlays, touch-based object selection
- Basic navigation, loading indicators, error feedback, touch-friendly UI

### Sprint 2: Core Gameplay and Gamification
- Character awakening flow, age-appropriate AI responses, pre-generated dialogue options
- Network handling for AI responses, character personality logic, TTS voice output
- Sticker collection UI, sticker reward system, quest board, daily quest system, cloud data sync

### Sprint 3: Enhancements and System Refinement
- Voice toggle settings, unlock character skins, weekly quest functionality
- Streak-based rewards, password recovery
- Application stability and performance improvements

---

## Team

| Name                           | Student ID |
| ------------------------------ | ---------- |
| Yeo Kai Yuan                   | 2403201    |
| Loh Wen Xuan                   | 2401561    |
| Muhammad Ridwan Putra Jasni    | 2401684    |
| Kannan s/o Rajamohan           | 2401517    |
| Chng Zong Han                  | 2401892    |

**Course:** INF2007 - Mobile Application Development
**Institution:** Singapore Institute of Technology, Infocomm Technology

---

## License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

---

- Object detection powered by [TensorFlow Lite](https://www.tensorflow.org/lite)
- AR capabilities by [ARCore](https://developers.google.com/ar)
- AI character generation by [Google Gemini](https://deepmind.google/technologies/gemini/)
- Backend services by [Firebase](https://firebase.google.com/)
