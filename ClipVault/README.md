<div align="center">

# 🎬 ClipVault

### Video Capture & Gallery App

**A Kotlin Multiplatform Mobile (KMP) application for recording, storing, and playing short video clips**

[![Kotlin](https://img.shields.io/badge/Kotlin-1.9.22-7F52FF?logo=kotlin&logoColor=white)](https://kotlinlang.org)
[![Android](https://img.shields.io/badge/Android-API%2024+-3DDC84?logo=android&logoColor=white)](https://developer.android.com)
[![iOS](https://img.shields.io/badge/iOS-16+-000000?logo=apple&logoColor=white)](https://developer.apple.com)
[![License](https://img.shields.io/badge/License-MIT-blue.svg)](LICENSE)

---

*Built as a KMP Internship Assignment*

</div>

---

## 📋 Table of Contents

- [Features](#-features)
- [Screenshots](#-screenshots)
- [Architecture](#-architecture)
- [Tech Stack](#-tech-stack)
- [Prerequisites](#-prerequisites)
- [Installation](#-installation)
  - [Windows](#windows)
  - [macOS](#macos)
  - [Ubuntu / Linux](#ubuntu--linux)
- [Building & Running](#-building--running)
- [Project Structure](#-project-structure)
- [Background Handling](#-background-handling)
- [Contributing](#-contributing)
- [Author](#-author)
- [License](#-license)

---

## ✨ Features

| Feature | Description |
|---------|-------------|
| 🎥 **Video Capture** | Record short video clips (max 20 seconds) with camera & microphone |
| ⏱️ **Auto-Stop Timer** | Visual timer that counts from 0:00 to 0:20, auto-stops at limit |
| 📁 **Gallery View** | Scrollable list of all recorded videos with date, time & duration |
| ▶️ **Video Player** | Full-featured player with play, pause, mute & unmute controls |
| 🔄 **Background Handling** | Safe recording stop & playback pause when app goes to background |
| 💾 **Local Storage** | Videos stored on device, metadata persisted in SQLDelight database |
| 🎨 **Dark Theme** | Beautiful dark UI matching modern design guidelines |

---

## 📸 Screenshots

> **Note:** Add your screenshots here after building and running the app.

| Capture Screen | Gallery Screen | Video Player |
|:-:|:-:|:-:|
| ![Capture Screen](screenshots/capture_screen.png) | ![Gallery Screen](screenshots/gallery_screen.png) | ![Video Player](screenshots/player_screen.png) |

| Permission Request | Empty Gallery | Recording State |
|:-:|:-:|:-:|
| ![Permissions](screenshots/permissions.png) | ![Empty Gallery](screenshots/empty_gallery.png) | ![Recording](screenshots/recording.png) |

> 📝 **To add screenshots:**
> 1. Create a `screenshots/` folder in the project root
> 2. Take screenshots from the app on your device/emulator
> 3. Save them with the corresponding filenames listed above
> 4. They will automatically appear in this README

---

## 🏗️ Architecture

```
┌─────────────────────────────────────────────────┐
│                    App Layer                     │
│  ┌──────────────────┐  ┌──────────────────────┐ │
│  │   Android App    │  │      iOS App         │ │
│  │  (Jetpack        │  │   (SwiftUI -         │ │
│  │   Compose)       │  │    skeleton)         │ │
│  └────────┬─────────┘  └──────────┬───────────┘ │
│           │                       │              │
│  ┌────────┴───────────────────────┴───────────┐ │
│  │            Shared KMP Module               │ │
│  │  ┌─────────────┐  ┌────────────────────┐   │ │
│  │  │  Repository  │  │   SQLDelight DB    │   │ │
│  │  │  (Interface  │  │  (video_records    │   │ │
│  │  │   + Impl)    │  │   table)           │   │ │
│  │  └─────────────┘  └────────────────────┘   │ │
│  │  ┌─────────────┐  ┌────────────────────┐   │ │
│  │  │  Data Model  │  │    Koin DI         │   │ │
│  │  │  (VideoRecord)│  │  (Shared Module)   │   │ │
│  │  └─────────────┘  └────────────────────┘   │ │
│  └────────────────────────────────────────────┘ │
└─────────────────────────────────────────────────┘
```

---

## 🛠️ Tech Stack

| Technology | Purpose |
|-----------|---------|
| **Kotlin Multiplatform** | Shared business logic across Android & iOS |
| **Jetpack Compose** | Android UI framework |
| **CameraX** | Camera preview & video recording |
| **Media3 / ExoPlayer** | Video playback |
| **SQLDelight** | Multiplatform local database |
| **Koin** | Dependency injection |
| **Navigation Compose** | Tab & screen navigation |
| **Accompanist** | Runtime permissions handling |

---

## 📦 Prerequisites

Before you begin, ensure you have the following installed:

| Tool | Version | Required For |
|------|---------|-------------|
| **JDK** | 17+ | Kotlin/Gradle compilation |
| **Android Studio** | Hedgehog (2023.1.1)+ | Android development & emulator |
| **Android SDK** | API 34 (compile), API 24+ (min) | Android target |
| **Git** | Latest | Version control |
| **Xcode** | 15+ *(macOS only)* | iOS development |

---

## 🚀 Installation

### Windows

1. **Install JDK 17+**
   ```powershell
   # Using winget
   winget install Oracle.JDK.17

   # Or download from: https://adoptium.net/
   ```

2. **Install Android Studio**
   - Download from [developer.android.com/studio](https://developer.android.com/studio)
   - During setup, install:
     - Android SDK (API 34)
     - Android Emulator
     - Android SDK Build-Tools

3. **Set Environment Variables**
   ```powershell
   # Add to System Environment Variables
   JAVA_HOME = C:\Program Files\Java\jdk-17
   ANDROID_HOME = C:\Users\<username>\AppData\Local\Android\Sdk

   # Add to PATH
   %JAVA_HOME%\bin
   %ANDROID_HOME%\platform-tools
   ```

4. **Clone & Build**
   ```powershell
   git clone https://github.com/vedantkadam/ClipVault.git
   cd ClipVault
   .\gradlew.bat :androidApp:assembleDebug
   ```

---

### macOS

1. **Install JDK 17+**
   ```bash
   # Using Homebrew
   brew install openjdk@17

   # Add to shell profile
   export JAVA_HOME=$(/usr/libexec/java_home -v 17)
   ```

2. **Install Android Studio**
   ```bash
   brew install --cask android-studio
   ```
   - Open Android Studio → SDK Manager → Install API 34

3. **Install Xcode** *(Optional, for iOS)*
   ```bash
   xcode-select --install
   # Or install from Mac App Store
   ```

4. **Clone & Build**
   ```bash
   git clone https://github.com/vedantkadam/ClipVault.git
   cd ClipVault
   ./gradlew :androidApp:assembleDebug
   ```

---

### Ubuntu / Linux

1. **Install JDK 17+**
   ```bash
   sudo apt update
   sudo apt install openjdk-17-jdk

   # Verify
   java -version

   # Set JAVA_HOME
   export JAVA_HOME=/usr/lib/jvm/java-17-openjdk-amd64
   echo 'export JAVA_HOME=/usr/lib/jvm/java-17-openjdk-amd64' >> ~/.bashrc
   ```

2. **Install Android Studio**
   ```bash
   # Using snap
   sudo snap install android-studio --classic

   # Or download tar.gz from https://developer.android.com/studio
   # Extract and run: ./android-studio/bin/studio.sh
   ```

3. **Install Android SDK**
   - Open Android Studio → SDK Manager
   - Install Android SDK API 34
   - Install Android Emulator & Build Tools

4. **Set Environment Variables**
   ```bash
   echo 'export ANDROID_HOME=$HOME/Android/Sdk' >> ~/.bashrc
   echo 'export PATH=$PATH:$ANDROID_HOME/platform-tools' >> ~/.bashrc
   source ~/.bashrc
   ```

5. **Install KVM for Emulator** *(recommended)*
   ```bash
   sudo apt install qemu-kvm libvirt-daemon-system
   sudo adduser $USER kvm
   ```

6. **Clone & Build**
   ```bash
   git clone https://github.com/vedantkadam/ClipVault.git
   cd ClipVault
   ./gradlew :androidApp:assembleDebug
   ```

---

## 🔨 Building & Running

### Android

```bash
# Debug build
./gradlew :androidApp:assembleDebug

# Install on connected device/emulator
./gradlew :androidApp:installDebug

# Run unit tests
./gradlew :shared:test
```

### iOS *(macOS only)*

```bash
# Open in Xcode
open iosApp/iosApp.xcodeproj

# Build shared framework
./gradlew :shared:linkDebugFrameworkIosSimulatorArm64
```

---

## 📂 Project Structure

```
ClipVault/
├── shared/                              # KMP Shared Module
│   └── src/
│       ├── commonMain/
│       │   ├── kotlin/com/clipvault/
│       │   │   ├── model/               # VideoRecord data class
│       │   │   ├── repository/          # VideoRepository interface + impl
│       │   │   ├── db/                  # DatabaseDriverFactory (expect)
│       │   │   └── di/                  # Koin shared DI module
│       │   └── sqldelight/              # SQLDelight .sq schema files
│       ├── androidMain/                 # Android SqlDriver
│       └── iosMain/                     # iOS NativeSqlDriver
│
├── androidApp/                          # Android Application
│   └── src/main/
│       ├── java/com/clipvault/android/
│       │   ├── MainActivity.kt          # Single Activity entry point
│       │   ├── ClipVaultApp.kt          # Application + Koin init
│       │   ├── di/                      # Android Koin module
│       │   └── ui/
│       │       ├── theme/               # Material 3 dark theme
│       │       ├── navigation/          # Bottom nav + routes
│       │       ├── capture/             # Camera + recording UI
│       │       ├── gallery/             # Video list UI
│       │       └── player/              # ExoPlayer video playback
│       ├── res/                         # Android resources
│       └── AndroidManifest.xml
│
├── iosApp/                              # iOS Application (skeleton)
├── build.gradle.kts                     # Root build configuration
├── settings.gradle.kts                  # Module includes
└── README.md                            # This file
```

---

## 🔄 Background Handling

> ⚠️ **This section is strictly evaluated in the assessment.**

### During Recording (App → Background)
| Behavior | Status |
|----------|--------|
| Recording stops safely | ✅ |
| No app crash | ✅ |
| No corrupted video file | ✅ |
| Video saved properly | ✅ |

**Implementation:** `LifecycleEventObserver` watches for `ON_STOP` event in `CaptureScreen` and calls `viewModel.stopRecording()` which safely invokes CameraX's `Recording.stop()`.

### During Playback (App → Background)
| Behavior | Status |
|----------|--------|
| Video auto-pauses immediately | ✅ |
| Resume manually when returning | ✅ |
| Must NOT auto-resume | ✅ |

**Implementation:** `LifecycleEventObserver` watches for `ON_PAUSE` event in `VideoPlayerScreen` and calls `exoPlayer.pause()`. There is intentionally **no** `ON_RESUME` handler—the user must tap play to resume.

---

## 🤝 Contributing

Contributions are welcome! Here's how you can help:

1. **Fork** the repository
2. **Create** your feature branch
   ```bash
   git checkout -b feature/amazing-feature
   ```
3. **Commit** your changes
   ```bash
   git commit -m "Add: amazing feature description"
   ```
4. **Push** to the branch
   ```bash
   git push origin feature/amazing-feature
   ```
5. **Open** a Pull Request

### Contribution Guidelines

- Follow [Kotlin coding conventions](https://kotlinlang.org/docs/coding-conventions.html)
- Write meaningful commit messages
- Add comments for complex logic
- Test your changes on both Android device/emulator
- Update the README if adding new features

### Reporting Issues

If you find a bug or have a feature request:
1. Check if the issue already exists
2. Create a new issue with a clear title and description
3. Include steps to reproduce (for bugs)
4. Add screenshots if applicable

---

## 👤 Author

<div align="center">

**Vedant Kadam**

[![GitHub](https://img.shields.io/badge/GitHub-vedantkadam-181717?logo=github)](https://github.com/vedantkadam)

*Built with ❤️ using Kotlin Multiplatform*

</div>

---

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

```
MIT License

Copyright (c) 2026 Vedant Kadam

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all
copies or substantial portions of the Software.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
SOFTWARE.
```

---

<div align="center">

**⭐ Star this repo if you found it useful!**

</div>
