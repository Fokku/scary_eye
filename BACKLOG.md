# Scary Eye - User Stories, Product Backlog & Architecture

> Comprehensive documentation of user requirements, feature prioritization, and system architecture

---

## Table of Contents

1. [User Personas](#user-personas)
2. [User Stories](#user-stories)
3. [Product Backlog](#product-backlog)
4. [Architecture Diagrams](#architecture-diagrams)

---

## User Personas

### Persona 1: Child User (Ages 6-12)

- **Name:** Alex
- **Goals:** Have fun, discover new things, play with interactive characters
- **Tech Comfort:** Basic smartphone usage, familiar with apps and games
- **Context:** Uses parent's phone or tablet, supervised usage

### Persona 2: Parent/Guardian

- **Name:** Sarah
- **Goals:** Provide safe, educational entertainment for children
- **Tech Comfort:** Moderate, manages app permissions and settings
- **Context:** Monitors child's usage, values screen time quality

### Persona 3: Educator/Teacher

- **Name:** Mr. Chen
- **Goals:** Engage students in learning, teach object recognition and creativity
- **Tech Comfort:** Comfortable with educational apps
- **Context:** Classroom setting, group activities

### Persona 4: General User (Entertainment)

- **Name:** Jamie
- **Goals:** Creative entertainment, social sharing, unique experiences
- **Tech Comfort:** High, early adopter of new technology
- **Context:** Personal use, content creation

---

## User Stories

### Epic 1: Object Detection & Eye Display

| ID     | User Story                                                                                                                                    | Priority    | Story Points |
| ------ | --------------------------------------------------------------------------------------------------------------------------------------------- | ----------- | ------------ |
| US-1.1 | As a **child user**, I want to point my camera at objects and see eyes appear on them, so that I can discover which objects can come to life. | Must Have   | 8            |
| US-1.2 | As a **general user**, I want the app to detect multiple objects simultaneously, so that I can see many eyes at once in a busy room.          | Should Have | 5            |
| US-1.3 | As a **parent**, I want the object detection to work without internet, so that my child can use it anywhere safely.                           | Must Have   | 5            |
| US-1.4 | As a **general user**, I want to adjust the detection sensitivity, so that I can control how many objects get detected.                       | Could Have  | 3            |
| US-1.5 | As a **child user**, I want the eyes to blink and look around, so that they feel alive and fun to watch.                                      | Should Have | 5            |

### Epic 2: Character Generation

| ID     | User Story                                                                                                                                     | Priority    | Story Points |
| ------ | ---------------------------------------------------------------------------------------------------------------------------------------------- | ----------- | ------------ |
| US-2.1 | As a **child user**, I want to tap on eyes to make a character appear, so that I can meet new friends from everyday objects.                   | Must Have   | 8            |
| US-2.2 | As a **general user**, I want each character to have a unique name and personality, so that every interaction feels special.                   | Must Have   | 5            |
| US-2.3 | As an **educator**, I want characters to introduce themselves and explain what object they are, so that children learn object names.           | Should Have | 3            |
| US-2.4 | As a **general user**, I want to tap anywhere on the screen to generate a character, even if no eyes are visible, so that I have more control. | Should Have | 5            |
| US-2.5 | As a **child user**, I want characters to have funny voices and expressions, so that they make me laugh.                                       | Should Have | 5            |

### Epic 3: Voice Interaction

| ID     | User Story                                                                                                         | Priority    | Story Points |
| ------ | ------------------------------------------------------------------------------------------------------------------ | ----------- | ------------ |
| US-3.1 | As a **child user**, I want to talk to characters using my voice, so that I can have real conversations with them. | Must Have   | 8            |
| US-3.2 | As a **general user**, I want characters to respond with voice, so that the interaction feels natural.             | Must Have   | 5            |
| US-3.3 | As a **parent**, I want to adjust the voice speed for my child, so that they can understand the characters better. | Could Have  | 2            |
| US-3.4 | As a **general user**, I want to mute character voices when needed, so that I can use the app quietly.             | Should Have | 2            |
| US-3.5 | As an **educator**, I want conversations to continue with context, so that students can have meaningful dialogues. | Should Have | 5            |

### Epic 4: Saving & Favorites

| ID     | User Story                                                                                                            | Priority    | Story Points |
| ------ | --------------------------------------------------------------------------------------------------------------------- | ----------- | ------------ |
| US-4.1 | As a **child user**, I want to save my favorite characters, so that I can talk to them again later.                   | Should Have | 5            |
| US-4.2 | As a **general user**, I want to take screenshots of characters, so that I can share them with friends.               | Should Have | 3            |
| US-4.3 | As a **general user**, I want to record videos of my interactions, so that I can capture funny moments.               | Could Have  | 5            |
| US-4.4 | As a **parent**, I want to see what characters my child has saved, so that I know what they've been interacting with. | Could Have  | 2            |
| US-4.5 | As a **general user**, I want to delete saved characters, so that I can manage my collection.                         | Should Have | 2            |

### Epic 5: Customization & Settings

| ID     | User Story                                                                                                                 | Priority    | Story Points |
| ------ | -------------------------------------------------------------------------------------------------------------------------- | ----------- | ------------ |
| US-5.1 | As a **child user**, I want to choose different eye styles (cute, scary, cartoon), so that I can pick the one I like best. | Could Have  | 3            |
| US-5.2 | As a **parent**, I want to control app settings, so that I can ensure a safe experience for my child.                      | Should Have | 3            |
| US-5.3 | As a **general user**, I want the app to remember my preferences, so that I don't have to set them every time.             | Should Have | 2            |
| US-5.4 | As an **educator**, I want to use the app in a classroom-friendly mode, so that it's appropriate for all students.         | Could Have  | 3            |

### Epic 6: Onboarding & Help

| ID     | User Story                                                                                                    | Priority    | Story Points |
| ------ | ------------------------------------------------------------------------------------------------------------- | ----------- | ------------ |
| US-6.1 | As a **new user**, I want a tutorial that shows me how to use the app, so that I can get started quickly.     | Must Have   | 3            |
| US-6.2 | As a **child user**, I want simple instructions with pictures, so that I can understand without reading much. | Should Have | 2            |
| US-6.3 | As a **parent**, I want to skip the tutorial if I already know how to use the app, so that I save time.       | Should Have | 1            |

### Epic 7: Rewards, Customization & Progression

| ID     | User Story                                                                                                             | Priority    | Story Points |
| ------ | ---------------------------------------------------------------------------------------------------------------------- | ----------- | ------------ |
| US-7.1 | As a **child user**, I want to earn a sticker after talking to an object, so that I feel rewarded for learning.        | Should Have | 5            |
| US-7.2 | As a **child user**, I want to view all my collected stickers, so that I can remember what I have learned.             | Should Have | 5            |
| US-7.3 | As a **child user**, I want to unlock different face styles for characters, so that I can make objects look different. | Could Have  | 5            |
| US-7.4 | As a **child user**, I want to choose which face style appears on an object, so that I can personalize my experience.  | Could Have  | 3            |

**Acceptance Criteria:**

**US-7.1 - Earn Sticker Reward (Learning Rewards)**

- The system must award a sticker after a completed interaction
- The sticker must visually represent the object interacted with
- A reward animation or sound must be played
- Stickers must be saved automatically

**US-7.2 - View Sticker Collection (Sticker Book)**

- Sticker collection must sync to the user's account when logged in
- The user must be able to access a sticker collection screen
- All earned stickers must be displayed clearly
- Stickers must persist even after the app is closed and reopened
- Selecting a sticker must replay the object's name pronunciation

**US-7.3 - Unlock Character Skin (Character Skin)**

- Basic face skins must be available from the start
- Additional skins unlock after completing quests or milestones
- User can preview locked skins with a "locked" indicator
- User can apply unlocked skins to newly generated characters

**US-7.4 - Apply Custom Skins (Custom Skin)**

- User can select from unlocked skins before generating a character
- Selected skin persists for the current session
- Skin selection is accessible from the camera screen
- Visual preview of selected skin is shown

### Epic 8: Quests & Goal-Driven Exploration

| ID     | User Story                                                                                                                       | Priority    | Story Points |
| ------ | -------------------------------------------------------------------------------------------------------------------------------- | ----------- | ------------ |
| US-8.1 | As a **child user**, I want a daily quest to find one object, so that I know what to look for and feel excited to play.          | Should Have | 5            |
| US-8.2 | As a **child user**, I want to see all my quests, so that I can choose what to do next.                                          | Should Have | 5            |
| US-8.3 | As a **child user**, I want a weekly quest that requires finding multiple objects, so that I have a bigger goal to work towards. | Could Have  | 8            |
| US-8.4 | As a **child user**, I want a streak that gives me rewards when I keep up my daily quest, so I feel motivated to return.         | Could Have  | 8            |

**Acceptance Criteria:**

**US-8.1 - Daily Quest (Find One Object)**

- The app must display one daily quest when the app is launched
- The daily quest must specify a single object to find
- The daily quest must reset once per day based on the device's local time
- A quest must be completable using object detection and tap interaction
- When the quest is completed, the app must display a reward screen
- Quest completion status must sync to the user's account

**US-8.2 - Quest Board (Quest Board)**

- The user must be able to open the Quest Board from the main user interface
- The Quest Board must display different quest sections (daily, weekly, room set)
- Each quest must display its progress (e.g., 2/5)
- Completed quests must display a "Claim Reward" option

**US-8.3 - Weekly Quest (Find Multiple Objects)**

- Weekly quest requires finding 5-7 specific objects
- Progress persists across multiple app sessions
- Weekly quest resets every 7 days
- Weekly quests must be completable using object detection and tap interaction
- Completing weekly quest awards special rewards (rare stickers/skins)
- Weekly quest completion status must sync to the user's account

**US-8.4 - Streak System (Streak Rewards)**

- Completing the daily quest increases the streak by +1 for that day
- The streak can only increase once per day
- When the app is opened, the user sees a streak status (current streak + next reward milestone)
- If a day is missed, the streak resets and the app shows a positive message
- Reaching streak milestones (e.g., 3, 7, 14 days) grants a reward (skin token or skin unlock)
- Rewards are granted exactly once per milestone (cannot be claimed twice)
- Streak count and claimed milestones persist after restart and sync to account when logged in

---

## Product Backlog

### Priority Legend

| Priority        | Description                        |
| --------------- | ---------------------------------- |
| **Must Have**   | Essential for MVP launch           |
| **Should Have** | Important but can be added in v1.1 |
| **Could Have**  | Nice to have, if time permits      |
| **Won't Have**  | Out of scope for initial release   |

### Story Points Scale

| Points | Effort                 |
| ------ | ---------------------- |
| 1      | Trivial (< 2 hours)    |
| 2      | Small (2-4 hours)      |
| 3      | Medium (1 day)         |
| 5      | Large (2-3 days)       |
| 8      | Very Large (1 week)    |
| 13     | Epic (needs breakdown) |

---

### Must Have (MVP) - Sprint 1-4

| ID    | Feature                           | Category  | Story Points | Sprint |
| ----- | --------------------------------- | --------- | ------------ | ------ |
| F-001 | Camera preview with CameraX       | Core      | 3            | 1      |
| F-002 | ARCore session initialization     | AR        | 5            | 1      |
| F-003 | TensorFlow Lite model integration | Detection | 5            | 2      |
| F-004 | Real-time object detection        | Detection | 8            | 2      |
| F-005 | Eye overlay on detected objects   | AR        | 8            | 3      |
| F-006 | AR anchor management              | AR        | 5            | 3      |
| F-007 | Tap detection on AR objects       | AR        | 3            | 3      |
| F-008 | Gemini API integration            | AI        | 5            | 4      |
| F-009 | Character generation from object  | AI        | 8            | 4      |
| F-010 | Character display overlay         | UI        | 5            | 4      |
| F-011 | Basic speech recognition          | Voice     | 5            | 5      |
| F-012 | Text-to-speech output             | Voice     | 3            | 5      |
| F-013 | Onboarding tutorial (3 pages)     | UI        | 3            | 5      |

**Total Must Have Points:** 66

---

### Should Have - Sprint 5-8

| ID    | Feature                           | Category  | Story Points | Sprint |
| ----- | --------------------------------- | --------- | ------------ | ------ |
| F-014 | Eye blink animation               | AR        | 3            | 5      |
| F-015 | Eye look-around animation         | AR        | 3            | 5      |
| F-016 | Multiple object detection         | Detection | 5            | 6      |
| F-017 | Conversation history              | AI        | 5            | 6      |
| F-018 | Save character to favorites       | Data      | 5            | 7      |
| F-019 | Favorites screen with grid        | UI        | 5            | 7      |
| F-020 | Character detail view             | UI        | 3            | 7      |
| F-021 | Screenshot capture                | Media     | 3            | 8      |
| F-022 | Voice mute toggle                 | Voice     | 2            | 8      |
| F-023 | Settings screen                   | UI        | 3            | 8      |
| F-024 | Navigation drawer                 | UI        | 3            | 8      |
| F-025 | Tap-anywhere character generation | AI        | 5            | 8      |
| F-026 | Sticker reward system             | Rewards   | 5            | 9      |
| F-027 | Sticker collection screen         | UI        | 5            | 9      |
| F-028 | Daily quest system                | Quests    | 5            | 9      |
| F-029 | Quest board UI                    | UI        | 5            | 9      |

**Total Should Have Points:** 65

---

### Could Have - Sprint 9-12

| ID    | Feature                      | Category  | Story Points | Sprint |
| ----- | ---------------------------- | --------- | ------------ | ------ |
| F-030 | Multiple eye styles          | AR        | 5            | 9      |
| F-031 | Voice speed adjustment       | Voice     | 2            | 9      |
| F-032 | Voice pitch adjustment       | Voice     | 2            | 9      |
| F-033 | Detection sensitivity slider | Detection | 3            | 9      |
| F-034 | Video recording              | Media     | 5            | 10     |
| F-035 | Gallery screen               | UI        | 5            | 10     |
| F-036 | Share functionality          | Media     | 3            | 10     |
| F-037 | Character delete             | Data      | 2            | 11     |
| F-038 | Media delete                 | Data      | 2            | 11     |
| F-039 | Search/filter favorites      | UI        | 3            | 11     |
| F-040 | Sort favorites               | UI        | 2            | 11     |
| F-041 | Dark/Light theme toggle      | UI        | 3            | 12     |
| F-042 | Character skin unlock system | Rewards   | 5            | 12     |
| F-043 | Custom skin application      | UI        | 3            | 12     |
| F-044 | Weekly quest system          | Quests    | 8            | 13     |
| F-045 | Streak tracking and rewards  | Quests    | 8            | 13     |

**Total Could Have Points:** 61

---

### Won't Have (v1.0)

| ID    | Feature                     | Reason                          |
| ----- | --------------------------- | ------------------------------- |
| F-W01 | Multi-language support      | Complexity, post-launch         |
| F-W02 | Cloud sync for favorites    | Requires backend infrastructure |
| F-W03 | Social sharing to platforms | Third-party API integration     |
| F-W04 | Character marketplace       | Requires server/monetization    |
| F-W05 | Multiplayer/shared AR       | Complex networking              |
| F-W06 | Custom character creation   | Out of scope                    |
| F-W07 | Offline AI generation       | Model size constraints          |

---

### Backlog Summary

| Priority    | Features | Story Points |
| ----------- | -------- | ------------ |
| Must Have   | 13       | 66           |
| Should Have | 16       | 65           |
| Could Have  | 16       | 61           |
| **Total**   | **45**   | **192**      |

**Estimated Velocity:** 12-15 points/sprint (2 weeks)
**Estimated MVP Completion:** Sprint 5 (10 weeks)
**Estimated Full v1.0:** Sprint 12 (24 weeks)

---

## Architecture Diagrams

### 1. High-Level System Architecture

```mermaid
flowchart TB
    subgraph presentation [Presentation Layer]
        UI[Jetpack Compose UI]
        Screens[Screens]
        Components[UI Components]
    end

    subgraph domain [Domain Layer]
        UseCases[Use Cases]
        Models[Domain Models]
    end

    subgraph data [Data Layer]
        Repos[Repositories]
        LocalDS[Local Data Source]
        RemoteDS[Remote Data Source]
    end

    subgraph ar_module [AR Module]
        ARSession[ARCore Session]
        Anchors[Anchor Manager]
        Renderer[Eye Renderer]
    end

    subgraph detection_module [Detection Module]
        TFLite[TensorFlow Lite]
        Detector[Object Detector]
        Processor[Frame Processor]
    end

    subgraph ai_module [AI Module]
        Gemini[Gemini Service]
        CharGen[Character Generator]
        Parser[JSON Parser]
    end

    subgraph voice_module [Voice Module]
        STT[Speech-to-Text]
        TTS[Text-to-Speech]
        VoiceHandler[Voice Handler]
    end

    subgraph storage [Storage]
        Room[(Room DB)]
        Files[(File Storage)]
        Prefs[(DataStore)]
    end

    UI --> UseCases
    UseCases --> Repos
    Repos --> LocalDS
    Repos --> RemoteDS

    LocalDS --> Room
    LocalDS --> Files
    LocalDS --> Prefs
    RemoteDS --> Gemini

    UI --> ARSession
    ARSession --> Anchors
    Anchors --> Renderer

    UI --> Detector
    Detector --> TFLite
    Detector --> Processor

    UseCases --> CharGen
    CharGen --> Gemini
    CharGen --> Parser

    UI --> VoiceHandler
    VoiceHandler --> STT
    VoiceHandler --> TTS
```

---

### 2. Data Flow Diagram

```mermaid
flowchart LR
    subgraph input [Input]
        Camera[Camera Feed]
        Mic[Microphone]
        Touch[Touch Input]
    end

    subgraph processing [Processing]
        FrameProc[Frame Processor]
        ObjDetect[Object Detection]
        HitTest[AR Hit Test]
        SpeechRec[Speech Recognition]
    end

    subgraph ai [AI Processing]
        Context[Context Builder]
        GeminiReq[Gemini Request]
        CharParse[Character Parser]
    end

    subgraph output [Output]
        ARRender[AR Rendering]
        CharDisplay[Character Display]
        Speaker[TTS Output]
        Storage[Save to DB]
    end

    Camera --> FrameProc
    FrameProc --> ObjDetect
    ObjDetect --> ARRender

    Touch --> HitTest
    HitTest --> Context
    ObjDetect --> Context

    Context --> GeminiReq
    GeminiReq --> CharParse
    CharParse --> CharDisplay
    CharParse --> Speaker

    Mic --> SpeechRec
    SpeechRec --> GeminiReq

    CharDisplay --> Storage
    ARRender --> Storage
```

---

### 3. Component Interaction Sequence

```mermaid
sequenceDiagram
    participant User
    participant UI as UI Layer
    participant AR as AR Module
    participant Det as Detection
    participant AI as Gemini API
    participant Voice as Voice Module
    participant DB as Database

    User->>UI: Opens Camera Screen
    UI->>AR: Initialize ARCore Session
    UI->>Det: Start Object Detection

    loop Every Frame
        Det->>Det: Process Camera Frame
        Det->>AR: Send Bounding Boxes
        AR->>UI: Render Eyes on Objects
    end

    User->>UI: Taps on Eye
    UI->>AR: Perform Hit Test
    AR->>UI: Return Object Info
    UI->>AI: Request Character Generation
    Note over AI: Process with Gemini
    AI->>UI: Return Character JSON
    UI->>UI: Display Character Dialog
    UI->>Voice: Speak Greeting
    Voice->>User: Audio Output

    User->>Voice: Speaks Message
    Voice->>UI: Transcribed Text
    UI->>AI: Send Chat Message
    AI->>UI: Return Response
    UI->>Voice: Speak Response

    User->>UI: Taps Save
    UI->>DB: Save Character
    DB->>UI: Confirm Saved
```

---

### 4. Module Dependencies

```mermaid
flowchart BT
    subgraph app [App Module]
        MainActivity
        ScaryEyeApp[Application]
    end

    subgraph feature [Feature Modules]
        Camera[Camera Feature]
        Favorites[Favorites Feature]
        Gallery[Gallery Feature]
        Settings[Settings Feature]
    end

    subgraph core [Core Modules]
        CoreUI[Core UI]
        CoreData[Core Data]
        CoreDomain[Core Domain]
    end

    subgraph libs [Library Modules]
        ARLib[AR Library]
        DetectionLib[Detection Library]
        AILib[AI Library]
        VoiceLib[Voice Library]
    end

    app --> Camera
    app --> Favorites
    app --> Gallery
    app --> Settings

    Camera --> CoreUI
    Camera --> CoreDomain
    Camera --> ARLib
    Camera --> DetectionLib
    Camera --> AILib
    Camera --> VoiceLib

    Favorites --> CoreUI
    Favorites --> CoreData
    Favorites --> CoreDomain

    Gallery --> CoreUI
    Gallery --> CoreData

    Settings --> CoreUI
    Settings --> CoreData

    ARLib --> CoreDomain
    DetectionLib --> CoreDomain
    AILib --> CoreDomain
    VoiceLib --> CoreDomain

    CoreData --> CoreDomain
```

---

### 5. Database Schema

```mermaid
erDiagram
    CHARACTER {
        string id PK
        string name
        string personality
        string appearance_json
        string voice_profile_json
        string object_label
        string thumbnail_path
        long created_at
        boolean is_favorite
    }

    CONVERSATION {
        string id PK
        string character_id FK
        string messages_json
        long last_updated
    }

    SCENE {
        string id PK
        string file_path
        string media_type
        string character_ids
        long captured_at
        string thumbnail_path
    }

    SETTINGS {
        string key PK
        string value
    }

    CHARACTER ||--o{ CONVERSATION : has
    CHARACTER }o--o{ SCENE : appears_in
```

---

## Sprint Planning Overview

```mermaid
gantt
    title Scary Eye Development Timeline
    dateFormat  YYYY-MM-DD
    section MVP
    Project Setup           :2026-01-20, 1w
    Camera & AR Setup       :2026-01-27, 2w
    Object Detection        :2026-02-10, 2w
    Eye Rendering           :2026-02-24, 2w
    Gemini Integration      :2026-03-10, 2w
    Voice Features          :2026-03-24, 2w

    section Enhancement
    Animations & Polish     :2026-04-07, 2w
    Favorites & Storage     :2026-04-21, 2w
    Gallery & Media         :2026-05-05, 2w

    section Finalization
    Settings & Customization:2026-05-19, 2w
    Testing & Bug Fixes     :2026-06-02, 2w
    Documentation           :2026-06-16, 1w
```

---

## Acceptance Criteria Template

For each user story, define acceptance criteria:

**Example for US-1.1 (Eye Detection):**

```
GIVEN I am on the camera screen
WHEN I point the camera at a recognizable object
THEN eyes should appear on the object within 500ms
AND the eyes should track the object as I move the camera
AND I should see a maximum of 5 objects detected at once
```

**Example for US-2.1 (Character Generation):**

```
GIVEN eyes are displayed on an object
WHEN I tap on the eyes
THEN a loading indicator should appear
AND a character should be generated within 3 seconds
AND the character should have a name related to the object
AND the character should greet me with a unique message
```
