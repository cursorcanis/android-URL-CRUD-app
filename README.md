# URL CRUD Android App

A modern Android application for managing URLs with associated images. Built with Jetpack Compose, Room Database, and Clean Architecture.

## Features

- **Create**: Add new URLs with optional visual references (images)
- **Read**: View all stored URLs in an organized list with enumeration
- **Update**: Edit existing URLs and their associated images
- **Delete**: Remove URLs with confirmation dialog
- **Paste Support**: Quickly paste URLs from clipboard
- **Image Management**: Attach screenshots or icons to URLs for visual identification
- **Auto-scaling**: Images are automatically resized for optimal storage and display

## Tech Stack

### Architecture & Patterns
- **MVVM (Model-View-ViewModel)** with Clean Architecture
- **Unidirectional Data Flow** with StateFlow
- **Repository Pattern** for data abstraction
- **Dependency Injection** with Hilt

### Core Technologies
- **Kotlin** - Modern Android programming language
- **Jetpack Compose** - Declarative UI framework
- **Material Design 3** - Modern UI components and theming
- **Kotlin Coroutines & Flow** - Asynchronous programming

### Data & Storage
- **Room Database** - Local SQLite database with compile-time verification
- **Internal Storage** - Secure image storage in app's private directory

### Navigation & Image Loading
- **Navigation Compose** - Type-safe navigation
- **Coil** - Efficient image loading and caching

## Project Structure

```
app/src/main/java/com/urlcrud/app/
├── data/
│   ├── local/
│   │   ├── dao/           # Data Access Objects
│   │   ├── database/      # Room Database
│   │   └── entity/        # Database entities
│   └── repository/        # Repository implementations
├── di/                    # Dependency Injection modules
├── domain/
│   ├── model/            # Domain models
│   └── repository/       # Repository interfaces
├── presentation/
│   ├── add_edit_url/     # Add/Edit screen & ViewModel
│   └── url_list/         # List screen & ViewModel
├── navigation/           # Navigation graph
├── ui/theme/            # Theme, colors, typography
├── util/                # Utility classes (ImageHelper)
├── MainActivity.kt
└── UrlCrudApplication.kt
```

## Prerequisites

- **Android Studio** Hedgehog (2023.1.1) or later
- **JDK 17** or later
- **Android SDK** with minimum API 26 (Android 8.0)
- **Samsung Android smartphone** (or any Android device with API 26+)

## Building the Project

### Step 1: Clone/Open the Project

1. Open Android Studio
2. Select **File > Open**
3. Navigate to `C:\Users\Alfredo\Desktop\_desktop\_it_training\_projects\_android_URL_CRUD_app`
4. Click **OK**

### Step 2: Sync Gradle

1. Android Studio should automatically start syncing Gradle files
2. If not, click **File > Sync Project with Gradle Files**
3. Wait for the sync to complete (first time may take several minutes)

### Step 3: Build the APK

#### Option A: Build Debug APK (Recommended for Testing)

1. In Android Studio, go to **Build > Build Bundle(s) / APK(s) > Build APK(s)**
2. Wait for the build to complete
3. Click **locate** in the notification that appears (or find it at `app/build/outputs/apk/debug/app-debug.apk`)

#### Option B: Build Release APK (For Production)

1. Go to **Build > Generate Signed Bundle / APK**
2. Select **APK** and click **Next**
3. Create a new keystore or use an existing one:
   - **Key store path**: Choose a location for your keystore file
   - **Password**: Create a strong password
   - **Alias**: Enter an alias name (e.g., "url_crud_key")
   - **Key password**: Create a key password
   - **Validity**: 25 years (or as needed)
   - **Certificate info**: Fill in your information
4. Click **Next**
5. Select **release** build variant
6. Check **V2 (Full APK Signature)**
7. Click **Finish**
8. Find the APK at `app/release/app-release.apk`

## Installing on Samsung Phone

### Method 1: Install via USB Cable

#### Step 1: Enable Developer Mode on Samsung Phone

1. Open **Settings** on your Samsung phone
2. Scroll down to **About phone**
3. Tap **Software information**
4. Tap **Build number** 7 times (you'll see a message saying "Developer mode has been enabled")

#### Step 2: Enable USB Debugging

1. Go back to **Settings**
2. Scroll down to **Developer options**
3. Toggle **Developer options** ON
4. Enable **USB debugging**
5. Accept the prompt that appears

#### Step 3: Install the APK via ADB

1. Connect your Samsung phone to your computer via USB cable
2. On your phone, allow USB debugging when prompted
3. Open a command prompt/terminal on your computer
4. Navigate to your Android SDK platform-tools directory:
   ```
   cd C:\Users\Alfredo\AppData\Local\Android\Sdk\platform-tools
   ```
5. Verify device is connected:
   ```
   adb devices
   ```
6. Install the APK:
   ```
   adb install "C:\Users\Alfredo\Desktop\_desktop\_it_training\_projects\_android_URL_CRUD_app\app\build\outputs\apk\debug\app-debug.apk"
   ```

### Method 2: Install Directly on Phone (No Computer Required)

#### Step 1: Transfer APK to Phone

1. Copy the APK file (`app-debug.apk` or `app-release.apk`) to your Samsung phone
   - Via USB cable (file transfer mode)
   - Via cloud storage (Google Drive, Dropbox, etc.)
   - Via email attachment
   - Via Bluetooth

#### Step 2: Enable Installation from Unknown Sources

**For Android 8.0+ (Oreo and later):**
1. Open **Settings**
2. Go to **Biometrics and security** (or **Security**)
3. Tap **Install unknown apps**
4. Select the file manager you'll use (e.g., **My Files**, **Google Files**)
5. Toggle **Allow from this source** ON

**For Android 7 and earlier:**
1. Open **Settings**
2. Go to **Security**
3. Enable **Unknown sources**

#### Step 3: Install the APK

1. Open your file manager (e.g., **My Files**)
2. Navigate to where you copied the APK
3. Tap on the APK file
4. Tap **Install**
5. Wait for installation to complete
6. Tap **Open** to launch the app

### Method 3: Install via Android Studio (Live Testing)

1. Connect your Samsung phone via USB
2. Enable USB debugging (see Method 1, Steps 1-2)
3. In Android Studio, select your device from the device dropdown
4. Click the **Run** button (green play icon) or press **Shift + F10**
5. The app will be built and installed automatically

## Using the App

### Adding a URL

1. Tap the **+ (Floating Action Button)** on the main screen
2. Enter or paste your URL
3. (Optional) Tap **Select Image** to attach a visual reference
4. Tap **Save URL**

### Editing a URL

1. Find the URL in the list
2. Tap the **Edit icon** (pencil)
3. Modify the URL or change the image
4. Tap **Update URL**

### Deleting a URL

1. Find the URL in the list
2. Tap the **Delete icon** (trash can)
3. Confirm deletion in the dialog

### Viewing URLs

- All URLs are displayed in a scrollable list
- Each entry shows:
  - **Index number** (enumeration)
  - **Image thumbnail** (or link icon if no image)
  - **URL text**
  - **Edit and Delete buttons**
- Total count is shown in the top bar

## Permissions

The app requests the following permissions:

- **INTERNET** - For potential future features (not currently used)
- **READ_EXTERNAL_STORAGE** (Android 12 and below) - To select images from gallery
- **READ_MEDIA_IMAGES** (Android 13+) - To select images from gallery

**Note**: The `GetContent` contract used for image selection doesn't require permissions on Android 13+.

## Database Schema

### urls Table

| Column      | Type    | Description                          |
|-------------|---------|--------------------------------------|
| id          | Long    | Primary key (auto-generated)         |
| url         | String  | The URL string                       |
| imagePath   | String? | Path to associated image (nullable)  |
| createdAt   | Long    | Creation timestamp (milliseconds)    |
| updatedAt   | Long    | Last update timestamp (milliseconds) |

## Troubleshooting

### Build Issues

**Problem**: Gradle sync fails
- **Solution**: Ensure you have JDK 17 installed and configured in Android Studio
- Check **File > Project Structure > SDK Location** and verify JDK path

**Problem**: Missing SDK or build tools
- **Solution**: Open SDK Manager (**Tools > SDK Manager**) and install:
  - Android SDK Platform 34
  - Android SDK Build-Tools 34.0.0
  - Android SDK Platform-Tools

### Installation Issues

**Problem**: "App not installed" error
- **Solution**:
  - Uninstall any previous version of the app
  - Ensure you have enough storage space
  - Try reinstalling

**Problem**: USB debugging not working
- **Solution**:
  - Revoke USB debugging authorizations in Developer Options and try again
  - Try a different USB cable or USB port
  - Install Samsung USB drivers on your computer

**Problem**: ADB not recognized
- **Solution**: Add Android SDK platform-tools to your system PATH:
  - Windows: `C:\Users\Alfredo\AppData\Local\Android\Sdk\platform-tools`

## Future Enhancements

Potential features for future versions:

- Open URLs in browser directly from the app
- Share URLs with other apps
- Categories/tags for URL organization
- Search and filter functionality
- URL validation and metadata fetching
- Export/import URL database
- Cloud sync
- Dark theme toggle

## License

This project is created for personal use.

## Support

For issues or questions, please check:
- The troubleshooting section above
- Android Studio's Build Output for specific error messages
- Logcat for runtime errors

---

**Built with ❤️ using Kotlin and Jetpack Compose**
