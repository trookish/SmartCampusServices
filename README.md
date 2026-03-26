# Smart Campus Services

A comprehensive Android application designed to provide campus services to students, including announcements, product browsing, shopping cart functionality, and contact features.

## Team Members

| Name | Role |
|------|------|
| Turki AlShaalan | Lead Developer |
| Fahad AlGhamdi | Backend & Database |
| Mushari Hussainan | UI/UX Designer |
| Mohammed AlGhweiri | Testing & QA |

## Project Overview

Smart Campus Services is an Android application that provides a centralized platform for campus-related services. The app allows students to stay updated with campus announcements, browse and purchase campus merchandise, and contact the administration.

## Features

- **Announcements**: Stay informed with the latest campus news and updates
- **Products**: Browse campus merchandise and products
- **Shopping Cart**: Add and manage selected products
- **Product Details**: View detailed information about each product
- **Contact**: Get in touch with campus administration

## Technology Stack

- **Language**: Java
- **Platform**: Android
- **Build System**: Gradle with Kotlin DSL
- **Min SDK**: 24 (Android 7.0)
- **Target SDK**: 34 (Android 14)

## Project Structure

```
SmartCampusServices/
├── app/
│   ├── src/main/
│   │   ├── java/com/smartcampus/services/
│   │   │   ├── AnnouncementAdapter.java      # RecyclerView adapter for announcements
│   │   │   ├── AnnouncementsActivity.java    # Displays campus announcements
│   │   │   ├── CartActivity.java             # Shopping cart functionality
│   │   │   ├── CartManager.java              # Manages cart state
│   │   │   ├── ContactActivity.java          # Contact form/info
│   │   │   ├── DatabaseHelper.java           # SQLite database operations
│   │   │   ├── MainActivity.java             # Main entry point
│   │   │   ├── ProductAdapter.java           # RecyclerView adapter for products
│   │   │   ├── ProductDetailActivity.java    # Product details view
│   │   │   └── ProductsActivity.java         # Product listing
│   │   ├── res/
│   │   │   ├── layout/                       # XML layouts for UI
│   │   │   ├── drawable/                     # Images and graphics
│   │   │   └── values/                       # Colors, strings, themes
│   │   └── AndroidManifest.xml
│   └── build.gradle.kts
├── build.gradle.kts
├── settings.gradle.kts
└── gradle/
```

## Architecture

The app follows the **MVC (Model-View-Controller)** pattern:

- **Model**: DatabaseHelper handles data persistence with SQLite
- **View**: XML layouts define the UI components
- **Controller**: Activity classes manage user interactions and business logic

## Database Schema

The application uses SQLite for local data storage. Key tables include:
- Products (id, name, description, price, image)
- Announcements (id, title, content, date)
- Cart Items (id, product_id, quantity)

## Installation

1. Clone the repository
2. Open the project in Android Studio
3. Build and run on an Android device or emulator

### Requirements

- Android Studio (Latest version recommended)
- JDK 17 or higher
- Android SDK 34

## Build Commands

```bash
# Build debug APK
./gradlew assembleDebug

# Build release APK
./gradlew assembleRelease

# Clean build
./gradlew clean
```

## Screenshots

The app includes the following main screens:
- Main Activity (Home/Dashboard)
- Announcements List
- Products Catalog
- Product Details
- Shopping Cart
- Contact Form

## Permissions

The app requires the following permissions:
- Internet access (for future network features)

## License

This project is developed for educational purposes as part of the Smart Campus initiative.

## Version

Current Version: 1.0.0

---

Built with ❤️ by the Smart Campus Services Team
