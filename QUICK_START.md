# Quick Start Guide - URL CRUD App

## For Samsung Phone Installation (Fastest Method)

### Option 1: Direct APK Install (No Computer Needed After Build)

1. **Build the APK on your computer:**
   - Open Android Studio
   - Open this project folder
   - Go to **Build > Build Bundle(s) / APK(s) > Build APK(s)**
   - Wait for build to complete
   - Find APK at: `app\build\outputs\apk\debug\app-debug.apk`

2. **Transfer APK to your Samsung phone:**
   - Connect phone via USB and copy the APK file
   - OR upload to Google Drive and download on phone
   - OR email it to yourself

3. **Install on Samsung phone:**
   - On phone, go to **Settings > Biometrics and security > Install unknown apps**
   - Select your file manager app and allow installations
   - Open file manager, find the APK
   - Tap it and tap **Install**
   - Tap **Open** to launch!

### Option 2: Install via USB with ADB (Technical Users)

1. **Enable Developer Mode on Samsung:**
   - Settings > About phone > Software information
   - Tap "Build number" 7 times

2. **Enable USB Debugging:**
   - Settings > Developer options > USB debugging (ON)

3. **Connect and Install:**
   ```bash
   cd C:\Users\Alfredo\AppData\Local\Android\Sdk\platform-tools
   adb devices
   adb install "C:\Users\Alfredo\Desktop\_desktop\_it_training\_projects\_android_URL_CRUD_app\app\build\outputs\apk\debug\app-debug.apk"
   ```

## How to Use the App

### Add Your First URL
1. Tap the blue **+** button (bottom-right)
2. Type or paste a URL
3. (Optional) Tap "Select Image" to add a screenshot or icon
4. Tap "Save URL"

### Edit a URL
1. Find the URL in your list
2. Tap the **pencil icon**
3. Make your changes
4. Tap "Update URL"

### Delete a URL
1. Find the URL in your list
2. Tap the **trash icon**
3. Confirm deletion

### Paste from Clipboard
1. Copy a URL from anywhere (browser, notes, etc.)
2. Open the app and tap **+**
3. Tap "Paste from Clipboard"
4. URL is automatically filled in!

## Troubleshooting

**Can't install APK?**
- Make sure "Install unknown apps" is enabled for your file manager
- Check you have enough storage space

**Can't select images?**
- The app will ask for permission when you first try
- If denied, go to Settings > Apps > URL CRUD App > Permissions

**App crashes?**
- Make sure your Android version is 8.0 (Oreo) or higher

## Tips

- URLs are numbered automatically - you can see your total count at the top
- Images are automatically resized to save space
- All data is stored locally on your device (secure and private)
- Long-press a URL to quickly share it (coming in future version!)

---

**Need more help?** Check the full README.md file for detailed instructions.
