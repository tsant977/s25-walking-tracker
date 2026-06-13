# Installation Guide - Walking Tracker for Samsung S25 Ultra

Complete step-by-step guide to get the Walking Tracker app up and running on your Samsung S25 Ultra.

## 📋 Prerequisites

Before you begin, ensure you have:

1. **Android Studio** (latest version)
   - Download from: https://developer.android.com/studio
   
2. **JDK 11 or Higher**
   - Usually bundled with Android Studio
   - Or download from: https://www.oracle.com/java/technologies/downloads/
   
3. **Android SDK (API 34)**
   - Install via Android Studio SDK Manager
   
4. **Samsung Galaxy S25 Ultra**
   - Running Android 7.0 (API 24) or higher
   - USB cable for connection
   
5. **Samsung Health App**
   - Install from Galaxy Store or Google Play Store
   - Latest version recommended

6. **USB Drivers**
   - Usually installed automatically on Windows
   - Mac and Linux may need Samsung drivers

## 🛠️ Step-by-Step Installation

### Step 1: Prepare Your Computer

#### On Windows:
1. Download Android Studio from https://developer.android.com/studio
2. Run the installer and follow on-screen instructions
3. During installation, select "Android SDK" and "Android Virtual Device"
4. Complete the setup

#### On Mac:
1. Download Android Studio DMG
2. Drag Android Studio to Applications folder
3. Open Android Studio for the first time (may take a few minutes)

#### On Linux:
1. Download Android Studio Linux package
2. Extract to a directory
3. Navigate to bin folder and run `./studio.sh`

### Step 2: Prepare Your Samsung S25 Ultra

1. **Enable Developer Mode**:
   - Go to Settings > About phone
   - Find "Build Number"
   - Tap Build Number 7 times rapidly
   - You should see "You are now a developer!"

2. **Enable USB Debugging**:
   - Go to Settings > Developer Options (now visible)
   - Enable "USB Debugging"
   - Enable "USB Debugging (Security settings)"
   - Optional: Enable "Always allow from this computer"

3. **Connect via USB**:
   - Connect S25 Ultra to computer via USB cable
   - Select "File Transfer" mode on the phone
   - A prompt will appear asking to allow debugging - tap "Allow"

### Step 3: Clone the Repository

Open Terminal/Command Prompt and run:

```bash
# Navigate to where you want the project
cd Desktop

# Clone the repository
git clone https://github.com/tsant977/s25-walking-tracker.git

# Navigate into the project
cd s25-walking-tracker
```

### Step 4: Open in Android Studio

1. Launch Android Studio
2. Click "Open an existing Android Studio project"
3. Navigate to and select the `s25-walking-tracker` folder
4. Click "Open"
5. Wait for Gradle sync to complete (may take 3-5 minutes on first run)

### Step 5: Install Dependencies

Android Studio will automatically download dependencies. If not:

1. Go to File > Settings (Windows/Linux) or Android Studio > Preferences (Mac)
2. Navigate to Appearance & Behavior > System Settings > Android SDK
3. Ensure SDK Platform for API 34 is installed
4. Click "Apply" and let it download

### Step 6: Configure Build (if needed)

1. Open `app/build.gradle`
2. Verify these settings:
   - `compileSdk 34`
   - `targetSdk 34`
   - `minSdk 24`

### Step 7: Build the Project

1. In Android Studio, go to Build > Clean Project
2. Then go to Build > Build APK(s)
3. Wait for build to complete

### Step 8: Run on Device

1. Ensure your S25 Ultra is connected and visible in Android Studio
2. Go to Run > Run 'app'
3. Select your S25 Ultra from the device list
4. Click "OK"
5. The app will install and launch automatically

Alternatively, use terminal:
```bash
./gradlew installDebug
```

### Step 9: Grant Permissions

When the app launches for the first time:
1. Tap "Allow" when prompted for Location permissions
2. Select "Allow all the time" for background location access
3. The app is now ready to use

## ✅ Verify Installation

To confirm successful installation:

1. **App Appears on Home Screen**: Look for "Walking Tracker" icon
2. **App Launches**: Tap the icon - main screen with START/STOP buttons appears
3. **Permissions Dialog**: Should see permission request
4. **Samsung Health**: Connected and able to open from the app

## 🔧 Troubleshooting Installation

### Issue: "Device not recognized"

**Solution**:
1. Disconnect and reconnect USB cable
2. Try different USB port
3. Download Samsung USB drivers from: https://developer.samsung.com/android/usb-driver
4. Restart Android Studio and your device

### Issue: "Gradle sync failed"

**Solution**:
1. Go to File > Sync Project with Gradle Files
2. If still fails, go to File > Invalidate Caches / Restart
3. Close and reopen Android Studio
4. Try Sync again

### Issue: "Build fails with API 34 error"

**Solution**:
1. Open Android Studio > Settings > Android SDK
2. Click on "SDK Platforms" tab
3. Check the box for "API 34"
4. Click "Apply" and wait for download
5. Try building again

### Issue: "adb not found in PATH"

**Solution**:
1. Find Android SDK location
2. Navigate to `platform-tools` folder
3. On Windows: Add to PATH in Environment Variables
4. On Mac/Linux: Add to ~/.bashrc or ~/.zshrc:
   ```bash
   export PATH="$PATH:$HOME/Library/Android/sdk/platform-tools"
   ```

### Issue: "App crashes on launch"

**Solution**:
1. Check permissions in phone Settings > Apps > Walking Tracker
2. Grant Location permissions
3. Clear app cache: Settings > Apps > Walking Tracker > Storage > Clear Cache
4. Reinstall the app

### Issue: "Cannot connect to Samsung Health"

**Solution**:
1. Install Samsung Health from Galaxy Store
2. Open Samsung Health and set it up
3. Grant necessary permissions to Samsung Health
4. Restart Walking Tracker app

## 📱 First Run

1. **Launch the app** on your S25 Ultra
2. **Accept permission requests**:
   - Location (Fine)
   - Location (Coarse)
   - Allow all the time (for background tracking)
3. **Tap START button**
4. **Samsung Health should open**
5. **Select Walking exercise** and begin walking
6. **Tap STOP** when done walking

## 📊 Verification Checklist

- [ ] Android Studio installed and working
- [ ] S25 Ultra connected via USB
- [ ] Developer mode enabled on S25 Ultra
- [ ] USB Debugging enabled on S25 Ultra
- [ ] App successfully installed on device
- [ ] Permissions granted to app
- [ ] Samsung Health app installed
- [ ] START/STOP buttons visible in app
- [ ] App can open Samsung Health
- [ ] GPS tracking functional

## 🆘 Still Having Issues?

1. **Check the README.md** for additional help
2. **Visit Android Developer Docs**: https://developer.android.com/docs
3. **Check Samsung Developer Site**: https://developer.samsung.com
4. **Create an issue** on GitHub with:
   - Device model and Android version
   - Error message (if any)
   - Steps you followed
   - Screenshot if applicable

## 🎉 Success!

Once everything is working:
- You should see the Walking Tracker app on your S25 Ultra
- Tapping START should enable GPS and open Samsung Health
- Your walks will be tracked with GPS coordinates
- Data is saved in Samsung Health app

Happy walking! 🚶‍♂️📍