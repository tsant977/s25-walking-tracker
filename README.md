# Walking Exercise Tracker for Samsung S25 Ultra

A simple yet powerful Android application for the Samsung Galaxy S25 Ultra that tracks walking exercises with real-time GPS integration and Samsung Health app synchronization.

## ✨ Features

- **START Button** - Enables GPS, starts real-time location tracking, and automatically opens Samsung Health app with walking exercise
- **STOP Button** - Stops all tracking and halts GPS updates
- **Real-time GPS Tracking** - Accurate location tracking with continuous updates
- **Samsung Health Integration** - Seamless integration to record walking exercises in Samsung Health
- **Distance Calculation** - Automatically calculates total distance traveled during the walk
- **Duration Tracking** - Tracks the duration of the walking exercise
- **Background Service** - Runs tracking in the background even when the app is minimized
- **Smart Permissions** - Runtime permission handling for all required permissions

## 📋 Requirements

- **Android Version**: 7.0 (API level 24) or higher
- **Device**: Samsung Galaxy S25 Ultra (or any modern Android device)
- **Additional Apps**: Samsung Health app installed on device
- **Settings**: Location services enabled on device

## 🔐 Required Permissions

The app requires the following permissions:

| Permission | Purpose |
|-----------|----------|
| `ACCESS_FINE_LOCATION` | Precise GPS location tracking |
| `ACCESS_COARSE_LOCATION` | Network-based location tracking as fallback |
| `ACCESS_BACKGROUND_LOCATION` | Background tracking (Android 10+) |
| `INTERNET` | Communication with Samsung Health |

## 🚀 Installation Guide

### Prerequisites
- Android Studio Arctic Fox or newer
- JDK 11 or higher
- Android SDK with API 34
- Git

### Step 1: Clone Repository
```bash
git clone https://github.com/tsant977/s25-walking-tracker.git
cd s25-walking-tracker
```

### Step 2: Open in Android Studio
1. Launch Android Studio
2. Click "Open an existing Android Studio project"
3. Select the cloned directory
4. Wait for Gradle sync to complete

### Step 3: Connect Device
1. Enable Developer Mode on your S25 Ultra (tap Build Number 7 times in About Phone)
2. Enable USB Debugging in Developer Options
3. Connect device via USB cable
4. Accept USB debugging prompt on device

### Step 4: Build and Deploy
```bash
# Option 1: Via Android Studio
- Click "Run" > "Run 'app'"
- Select your device from the dialog

# Option 2: Via Command Line
./gradlew installDebug
```

## 📱 Usage Guide

### Starting a Walking Exercise

1. **Launch the app** on your Samsung S25 Ultra
2. **Tap the START button** (green/teal button)
3. The app will automatically:
   - Enable GPS and start tracking
   - Open Samsung Health app
   - Request location permission if needed
4. **In Samsung Health**:
   - Select "Walking" exercise
   - Or tap "Start" to begin recording
   - The app will track your GPS coordinates in real-time
5. **Begin your walk** - The GPS tracker is now active

### Stopping a Walking Exercise

1. **Return to Walking Tracker app**
2. **Tap the STOP button** (red button)
3. The app will:
   - Stop GPS tracking
   - Stop collecting location data
   - Display completion message
4. **Your walking data** is saved in Samsung Health

### Viewing Your Data

- Open Samsung Health app
- Go to "My Fitness" or "Walking" section
- Your walk data with GPS route is saved with:
  - Distance traveled
  - Duration
  - Calories burned
  - Route map (if available)

## 📁 Project Structure

```
s25-walking-tracker/
├── app/
│   ├── src/
│   │   └── main/
│   │       ├── java/com/example/walkingtrackerapp/
│   │       │   ├── MainActivity.java              # Main UI activity
│   │       │   └── GPSTrackerService.java         # Background GPS service
│   │       ├── res/
│   │       │   ├── layout/
│   │       │   │   └── activity_main.xml          # UI layout
│   │       │   └── values/
│   │       │       ├── colors.xml                 # Color definitions
│   │       │       └── strings.xml                # String resources
│   │       └── AndroidManifest.xml                # App manifest & permissions
│   └── build.gradle                               # App-level build config
├── build.gradle                                    # Project-level build config
├── settings.gradle                                # Project structure
├── README.md                                       # This file
├── FEATURES.md                                     # Feature documentation
├── INSTALLATION.md                                 # Setup instructions
└── .gitignore                                     # Git ignore rules
```

## 🔧 Key Components

### MainActivity.java
- Handles the user interface with START/STOP buttons
- Manages runtime permissions
- Controls GPS tracking service
- Integrates with Samsung Health app
- Updates UI based on tracking state

### GPSTrackerService.java
- Runs as a background Android Service
- Receives real-time location updates from GPS provider
- Calculates distance traveled
- Tracks exercise duration
- Logs location data for debugging

### activity_main.xml
- Clean, intuitive user interface
- Two large buttons for easy interaction
- Status display text
- Optimized for S25 Ultra screen

## ⚙️ How It Works

### When START is Tapped
```
1. Check permissions granted ✓
2. Enable GPS provider ✓
3. Start GPSTrackerService in background ✓
4. Send GPS location requests ✓
5. Open Samsung Health intent ✓
6. User selects "Walking" exercise in Health ✓
7. Health app starts recording walk ✓
8. Both app and Health track GPS simultaneously ✓
```

### When STOP is Tapped
```
1. Unbind from GPSTrackerService ✓
2. Stop the background service ✓
3. Remove all location listeners ✓
4. Log final statistics ✓
5. Update UI to ready state ✓
6. Walking data saved in Samsung Health ✓
```

## 🛠️ Building Release APK

To create a release APK for distribution:

```bash
# Build release APK
./gradlew assembleRelease

# Sign the APK (requires keystore)
./gradlew assembleRelease -Pandroid.injected.signing.store.file=path/to/keystore.jks
```

Output location: `app/build/outputs/apk/release/app-release.apk`

## 📊 Permissions & Privacy

- **No data collection**: The app does not collect or send data anywhere
- **Local storage only**: GPS data is processed locally on your device
- **Samsung Health sync**: Data is only shared with Samsung Health when you use the integration
- **No ads or tracking**: Completely free and private

## ⚠️ Troubleshooting

### "Samsung Health app not found"
**Solution**: 
- Install Samsung Health from Galaxy Store or Google Play Store
- Restart the Walking Tracker app

### GPS not connecting / taking long time
**Solution**:
- Ensure Location Services are enabled in Settings
- Grant Fine Location permission to the app
- Move outdoors for better GPS signal
- Wait 30-60 seconds for GPS lock
- Restart the app

### Permission denied errors
**Solution**:
1. Go to Settings > Apps > Walking Tracker
2. Tap "Permissions"
3. Grant "Location" permission
4. Grant "Allow all the time" for background tracking
5. Restart the app

### Service crashes on start
**Solution**:
- Check that permissions are granted
- Update Android OS to latest version
- Clear app cache: Settings > Apps > Walking Tracker > Storage > Clear Cache
- Reinstall the app

### Samsung Health not opening
**Solution**:
- Ensure Samsung Health app is installed and updated
- Try manually opening Samsung Health first
- Restart your device
- Uninstall and reinstall Samsung Health

## 🌟 Future Enhancements

- [ ] Real-time distance and speed display on main screen
- [ ] Automatic data sync to Samsung Health
- [ ] Heart rate monitoring integration
- [ ] Calorie calculation based on speed and distance
- [ ] Map view showing route history
- [ ] Pedometer integration
- [ ] Voice notifications and updates
- [ ] Multiple language support
- [ ] Settings screen for customization
- [ ] Walk history and statistics

## 📝 Technical Details

### Minimum API Level
- API 24 (Android 7.0 - Nougat)

### Target API Level
- API 34 (Android 14)

### Location Update Frequency
- GPS: Every 1 second with 0m distance threshold
- Network: Every 1 second as fallback

### Distance Calculation
- Uses Android Location.distanceTo() method
- Filters anomalies (jumps > 100 meters)
- Accumulates valid distance readings

### Samsung Health Integration
- Uses explicit intents to Samsung Health package
- Sends exercise type as extra data
- Supports walking and other exercise types

## 📄 License

This project is provided as-is for personal use on Samsung Galaxy S25 Ultra.

## 🆘 Support & Issues

For issues or questions:

1. **Check Samsung Health is installed** and working
2. **Verify all permissions are granted** in app settings
3. **Ensure GPS is enabled** on your device
4. **Test location services** using Google Maps
5. **Try restarting** the app and device
6. **Check Android version** is API 24 or higher

### Getting Help
- Open an Issue on GitHub with:
  - Device model and Android version
  - Error message or screenshot
  - Steps to reproduce
  - What you expected vs what happened

---

**Status**: ✅ Ready for Production  
**Developed for**: Samsung Galaxy S25 Ultra  
**Last Updated**: 2024  
**Version**: 1.0

Enjoy tracking your walks! 🚶‍♂️📍