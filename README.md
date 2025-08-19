# Pokédex Android App

A modern Android application built with Jetpack Compose that displays Pokémon information using Clean Architecture principles and SOLID design patterns.

<img width="540" height="1200" alt="Screenshot_1755586540" src="https://github.com/user-attachments/assets/cdbd71b0-9405-483f-8fcc-56af9892ff30" />
<img width="540" height="1200" alt="Screenshot_1755586534" src="https://github.com/user-attachments/assets/67805a67-5a93-4e55-82c1-c63f72a52c53" />


## 🏗️ Architecture

This project follows **Clean Architecture** with clear separation of concerns across multiple layers:

### Architecture Layers

```
┌─────────────────────────────────────────────────────────────┐
│                    Presentation Layer                       │
│  ┌─────────────────┐  ┌─────────────────┐  ┌──────────────┐ │
│  │   UI (Compose)  │  │   ViewModels    │  │  Navigation  │ │
│  │  - HomeScreen   │  │ - DetailViewModel│  │    Root      │ │
│  │  - DetailScreen │  │ - HomeViewModel │  │              │ │
│  └─────────────────┘  └─────────────────┘  └──────────────┘ │
└─────────────────────────────────────────────────────────────┘
                              │
┌─────────────────────────────────────────────────────────────┐
│                     Domain Layer                            │
│  ┌─────────────────┐  ┌─────────────────┐  ┌──────────────┐ │
│  │   Use Cases     │  │    Entities     │  │ Repositories │ │
│  │                 │  │ - PokemonDetail │  │ (Interfaces) │ │
│  │                 │  │ - PokeItem      │  │              │ │
│  └─────────────────┘  └─────────────────┘  └──────────────┘ │
└─────────────────────────────────────────────────────────────┘
                              │
┌─────────────────────────────────────────────────────────────┐
│                      Data Layer                             │
│  ┌─────────────────┐  ┌─────────────────┐  ┌──────────────┐ │
│  │   Repository    │  │   Data Sources  │  │    Models    │ │
│  │ Implementation  │  │  - Remote (API) │  │   - DTOs     │ │
│  │                 │  │  - Local Cache  │  │              │ │
│  └─────────────────┘  └─────────────────┘  └──────────────┘ │
└─────────────────────────────────────────────────────────────┘
                              │
┌─────────────────────────────────────────────────────────────┐
│                   Infrastructure                            │
│  ┌─────────────────┐  ┌─────────────────┐  ┌──────────────┐ │
│  │   Network       │  │   Dependency    │  │ Local Storage│ │
│  │  - Retrofit     │  │   Injection     │  │              │ │
│  │  - OkHttp       │  │   - Koin        │  │              │ │
│  └─────────────────┘  └─────────────────┘  └──────────────┘ │
└─────────────────────────────────────────────────────────────┘
```

### Key Architecture Components

- **Presentation Layer**: Contains UI components built with Jetpack Compose and ViewModels that manage UI state
- **Domain Layer**: Contains business logic, entities, and repository interfaces (dependency inversion)
- **Data Layer**: Implements repositories and handles data sources (network and local storage)
- **Dependency Injection**: Uses Koin for clean dependency management across modules

### SOLID Principles Applied

- **Single Responsibility**: Each class has one reason to change
- **Open/Closed**: Components are open for extension, closed for modification
- **Liskov Substitution**: Implementations can be substituted without breaking functionality
- **Interface Segregation**: Focused interfaces for specific responsibilities
- **Dependency Inversion**: High-level modules don't depend on low-level modules

## 🚀 Build and Run Instructions

### Prerequisites

- Android Studio Hedgehog or later
- JDK 17 or higher
- Android SDK with minimum API level 24
- Gradle 8.12.0

### Setup Steps

1. **Clone the repository**
   ```bash
   git clone [repository-url]
   cd pokemon-app
   ```

2. **Open in Android Studio**
   - Launch Android Studio
   - Select "Open an Existing Project"
   - Navigate to the project directory and select it

3. **Sync Project**
   - Android Studio should automatically start syncing
   - If not, click "Sync Now" when prompted or go to File → Sync Project with Gradle Files

4. **Build the project**
   ```bash
   ./gradlew build
   ```

5. **Run the application**
   - Connect an Android device or start an emulator
   - Click the "Run" button in Android Studio or use:
   ```bash
   ./gradlew installDebug
   ```

### Build Variants

- **Debug**: Development build with debugging enabled
- **Release**: Production-ready optimized build

## 📚 Libraries and Dependencies

### Core Android Libraries
- **Jetpack Compose** (`composeBom: 2025.08.00`) - Modern declarative UI toolkit
- **Navigation Compose** (`navigationKtx: 2.9.3`) - Type-safe navigation
- **Navigation 3** (`nav3Core: 1.0.0-alpha01`) - Next-generation navigation
- **Lifecycle Components** (`lifecycleRuntimeKtx: 2.9.2`) - Lifecycle-aware components
- **Activity Compose** (`activityCompose: 1.10.1`) - Compose integration with activities

### Networking
- **Retrofit** (`retofit: 3.0.0`) - Type-safe HTTP client for API calls
- **OkHttp** (`okhttp: 5.1.0`) - HTTP client with interceptors and logging
- **Moshi** (`moshiKotlin: 1.15.2`) - JSON serialization/deserialization

### Dependency Injection
- **Koin** (`koin-boom: 4.1.0`) - Lightweight dependency injection framework
  - `koin-core` - Core DI functionality
  - `koin-android` - Android-specific extensions
  - `koin-compose-viewmodel` - Compose ViewModel integration
  - `koin-androidx-compose` - Compose integration

### Image Loading
- **Coil** (`coil: 3.3.0`) - Image loading library optimized for Compose
  - `coil-compose` - Compose integration
  - `coil-gif` - GIF support
  - `coil-network-okhttp` - OkHttp integration

### Serialization
- **Kotlinx Serialization** (`kotlinSerialization: 1.9.0`) - Kotlin-first serialization

### Development Tools
- **Kotlin KSP** (`kotlinKsp: 2.2.10-2.0.2`) - Kotlin Symbol Processing for code generation
- **Kotlin Compose Compiler** - Compose-specific Kotlin compiler

### Testing
- **JUnit** (`junit: 4.13.2`) - Unit testing framework
- **Android Test Extensions** (`junitVersion: 1.3.0`) - Android-specific testing utilities
- **Espresso** (`espressoCore: 3.7.0`) - UI testing framework

## 🎯 Features

- Browse Pokémon list with pagination
- View detailed Pokémon information
- Smooth navigation between screens
- Efficient image loading and caching
- Clean, modern Material Design 3 UI
- Type-safe navigation with arguments

## 🔧 Configuration

The app uses Gradle Version Catalogs (`libs.versions.toml`) for centralized dependency management, making it easy to maintain and update library versions across modules.

---

*Built with ❤️ using modern Android development practices*
