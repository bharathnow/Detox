<div align="center">

# 🌿 Detox — Smart Screen Time & Digital Wellbeing

**A modern, lightweight Android productivity application engineered to curb digital distractions, track real-time screen habits, and enforce disciplined focus routines.**

[![Android](https://img.shields.io/badge/Platform-Android-3DDC84?style=flat&logo=android&logoColor=white)](https://www.android.com/)
[![Kotlin](https://img.shields.io/badge/Language-Kotlin-7F52FF?style=flat&logo=kotlin&logoColor=white)](https://kotlinlang.org/)
[![Jetpack](https://img.shields.io/badge/Android%20Jetpack-Components-4285F4?style=flat&logo=google&logoColor=white)](https://developer.android.com/jetpack)
[![License: GPL v3](https://img.shields.io/badge/License-GPLv3-blue.svg)](https://www.gnu.org/licenses/gpl-3.0)
[![PRs Welcome](https://img.shields.io/badge/PRs-welcome-brightgreen.svg)](http://makeapullrequest.com)

[Overview](#-overview) • [Key Features](#-key-features) • [Architecture](#-architecture) • [Tech Stack](#-tech-stack) • [Installation](#-installation) • [Contributing](#-contributing)

</div>

---

## 📌 Overview

**Detox** is an independently developed Android productivity solution designed to tackle smartphone addiction. By combining low-overhead background usage monitoring with intelligent focus locks and customizable app quotas, Detox transforms raw usage telemetry into actionable, habit-forming insights.

Whether you're preparing for high-stakes exams, deep work sprints, or simply seeking mindful digital balance, Detox empowers you to take full control of your device interactions.

---

## ✨ Key Features

- ⏱️ **Real-Time Screen-Time Tracking**: Accurately aggregates foreground device metrics, launch frequencies, and notification patterns.
- 🚫 **Intelligent App Blocker**: Set daily usage allowances per app or category; automatically blocks distracting applications once thresholds are breached.
- 🎯 **Deep Focus Mode**: Locks designated apps during study or work sessions with persistent notifications and strict unlock challenges.
- 📊 **Visual Usage Analytics**: Clean, interactive dashboards visualizing hourly breakdowns, weekly trendlines, and habit progress.
- 🧩 **Home Screen Widgets**: Glanceable at-a-glance widgets tracking remaining daily screen quotas directly from the launcher.
- 🔒 **Privacy-First Design**: Zero cloud telemetry — all usage logs and habit metrics remain strictly on-device in local storage.

---

## 🏛️ Architecture & Core Components

```
Detox/
├── app/
│   ├── src/main/java/com/detox/
│   │   ├── data/             # Local database (Room/SQLite), repository layers
│   │   ├── services/         # Foreground monitoring & Accessibility services
│   │   ├── ui/               # Jetpack UI views, fragments, and adapters
│   │   ├── receivers/        # Boot & system broadcast receivers
│   │   └── utils/            # Time calculations, notification helpers, permissions
│   └── src/main/res/         # Material 3 themes, layouts, vectors, drawables
├── dashboard/                # Analytics visualization assets
└── docs/                     # End-to-end test reports & verification plans
```

### Core Android Subsystems Utilized
1. **UsageStatsManager & AppOps**: Accurately queries foreground application sessions while maintaining optimal battery performance.
2. **Foreground Service & WorkManager**: Ensures reliable tracking and quota enforcement even across device restarts without aggressive battery drain.
3. **AccessibilityService / Overlay APIs**: Renders minimal, friction-inducing blocker screens when restricted apps are launched during active focus windows.

---

## 🛠️ Tech Stack & Tools

- **Language**: Kotlin 1.9+
- **Framework**: Android SDK (API 26+)
- **Architecture**: MVVM (Model-View-ViewModel) + Clean Architecture
- **UI & Design**: Material Design 3, XML Layouts & Jetpack ViewBinding
- **Concurrency**: Kotlin Coroutines & Flow
- **Persistence**: SQLite / Room Database
- **Build System**: Gradle (Kotlin DSL)

---

## 🚀 Getting Started

### Prerequisites
- Android Studio Hedgehog | 2023.1.1 or newer
- JDK 17
- Android Device or Emulator running Android 8.0 (API level 26) or higher

### Building from Source

```bash
# Clone the repository
git clone https://github.com/bharathnow/Detox.git
cd Detox/detox

# Build the debug APK
./gradlew assembleDebug
```

The compiled APK will be generated at:
`detox/app/build/outputs/apk/debug/app-debug.apk`

### Permissions Required
Detox requires two essential system permissions to function:
1. **Usage Access**: Needed to read foreground app duration.
2. **Display over other apps**: Needed to present the focus block overlay when time expires.

---

## 🧪 Testing & Quality Assurance
Detox includes verified end-to-end test matrices covering:
- Background tracking persistence across reboots.
- Strict quota enforcement across split-screen and multi-window scenarios.
- Battery consumption validation under continuous 24h testing.

---

## 🤝 Contributing

Contributions, issues, and feature requests are warmly welcomed!
1. Fork the Project
2. Create your Feature Branch (`git checkout -b feature/AmazingFeature`)
3. Commit your Changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the Branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

---

## 📜 License

Distributed under the **GPL-3.0 License**. See `LICENSE` for more information.

---

<div align="center">
  <sub>Developed with ❤️ by <a href="https://github.com/bharathnow">Mothukuri Bharath</a></sub>
</div>