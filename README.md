# 📷 QR Code Generator

An Android application that lets users generate QR codes quickly and easily, built with Kotlin and the Android SDK.

## 📱 About

**QR Code Generator** is a native Android app that converts text, URLs, and other data into scannable QR codes. The project is structured as a standard single-module Android application using Gradle with Kotlin DSL.

## ✨ Features

- Generate QR codes from user-provided text or URLs
- Clean and simple Android UI
- Fast, offline QR code generation

## 🛠️ Tech Stack

| Technology | Details |
|---|---|
| Language | Kotlin |
| Platform | Android |
| Build System | Gradle (Kotlin DSL) |
| Dependency Sources | Google Maven, Maven Central, JitPack |

## 📁 Project Structure

```
QrCodeGenerator/
├── app/                    # Main application module
│   └── src/
│       └── main/
├── gradle/                 # Gradle wrapper files
├── build.gradle.kts        # Top-level build configuration
├── settings.gradle.kts     # Project settings and module declarations
├── gradle.properties       # Gradle properties
├── gradlew                 # Unix Gradle wrapper script
└── gradlew.bat             # Windows Gradle wrapper script
```

## 🚀 Getting Started

### Prerequisites

- **Android Studio** (Arctic Fox or later recommended)
- **JDK 11** or higher
- **Android SDK** with a minimum API level compatible with the project

### Installation

1. **Clone the repository:**
   ```bash
   git clone https://github.com/Siddharth2765/QrCodeGenerator.git
   cd QrCodeGenerator
   ```

2. **Open in Android Studio:**
   - Launch Android Studio
   - Select **File → Open** and navigate to the cloned folder

3. **Sync Gradle:**
   - Android Studio will automatically prompt you to sync Gradle dependencies
   - Click **Sync Now** or go to **File → Sync Project with Gradle Files**

4. **Run the app:**
   - Connect an Android device or start an emulator
   - Click the **Run ▶** button or press `Shift + F10`

### Building via Command Line

```bash
# Debug build
./gradlew assembleDebug

# Release build
./gradlew assembleRelease
```

The generated APK will be located at `app/build/outputs/apk/`.

## 🔧 Configuration

Dependencies are resolved from the following repositories (configured in `settings.gradle.kts`):

- **Google Maven** — Android and AndroidX libraries
- **Maven Central** — General open-source libraries
- **JitPack** — GitHub-hosted libraries

## 🤝 Contributing

Contributions are welcome! To contribute:

1. Fork the repository
2. Create a new branch: `git checkout -b feature/your-feature-name`
3. Commit your changes: `git commit -m 'Add some feature'`
4. Push to the branch: `git push origin feature/your-feature-name`
5. Open a Pull Request

## 📄 License

This project is open source. Please check the repository for license details.

## 👤 Author

**Siddharth2765**  
GitHub: [@Siddharth2765](https://github.com/Siddharth2765)
