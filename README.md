# MultiFragment Android Application

A modern Android application demonstrating **multi-fragment architecture** with RecyclerView, data transfer between fragments, and device information retrieval, all implemented in **Java**.

## 📱 Features

### 1. **SplashFragment**
- Beautiful gradient background
- App branding with icon and title
- 3-second timer before navigating to main screen
- Smooth fade transition

### 2. **DeviceListFragment**
- **RecyclerView** displaying all device information
- Material Design cards with elevation
- Click on any item to view details
- Collects comprehensive device information including:
  - Device Model & Manufacturer
  - Android Version & SDK Level
  - Device ID
  - Screen dimensions and density
  - Hardware details
  - Build information

### 3. **DetailFragment**
- Displays detailed information about selected device property
- Beautiful card-based UI
- Back navigation support
- Receives data via **Bundle** (Parcelable)

## 🏗️ Architecture Components

### Model Layer
- **`DeviceInfo.java`**: Parcelable model class for device information
  - Implements `Parcelable` for efficient data transfer between fragments
  - Contains: title, value, and description

### Utility Layer
- **`DeviceInfoManager.java`**: Fetches device details using Android APIs
  - Retrieves system information via `Build` class
  - Gets display metrics via `WindowManager`
  - Accesses device ID via `Settings.Secure`

### View Layer
- **`MainActivity.java`**: Host activity with fragment container
- **`SplashFragment.java`**: Initial splash screen
- **`DeviceListFragment.java`**: List view with RecyclerView
- **`DetailFragment.java`**: Detail view for individual items

### Adapter
- **`DeviceInfoAdapter.java`**: RecyclerView adapter with ViewHolder pattern
  - Implements click listener interface
  - Binds device information to card views

## 🎨 UI Design

### Color Scheme
- **Primary**: Purple gradient (`#667eea`)
- **Accent**: Pink (`#f093fb`)
- **Background**: Light gray (`#F5F5F5`)
- Modern Material Design components

### Layouts
- `activity_main.xml`: Fragment container
- `fragment_splash.xml`: Splash screen with gradient
- `fragment_device_list.xml`: RecyclerView with toolbar
- `fragment_detail.xml`: Detail view with scrollable content
- `item_device_info.xml`: RecyclerView item card

### Animations
- Slide transitions between fragments
- Fade animations for smooth UX

## 🔄 Data Transfer Between Fragments

### Method 1: Using Bundle (Implemented)
```java
// Sending data from DeviceListFragment
Bundle args = new Bundle();
args.putParcelable(ARG_DEVICE_INFO, deviceInfo);
detailFragment.setArguments(args);

// Receiving data in DetailFragment
if (getArguments() != null) {
    deviceInfo = getArguments().getParcelable(ARG_DEVICE_INFO);
}
```

### Why Parcelable?
- **DeviceInfo** implements `Parcelable` interface
- Efficient serialization for Android
- Perfect for passing complex objects between fragments

### Alternative Methods (Not Implemented)
1. **Shared ViewModel**: For reactive data sharing
2. **Fragment Result API**: For request-response patterns
3. **Interface/Callback**: For direct communication

## 📦 Dependencies

```gradle
// Core Android
implementation 'androidx.appcompat:appcompat:1.6.1'
implementation 'com.google.android.material:material:1.11.0'
implementation 'androidx.constraintlayout:constraintlayout:2.1.4'

// Fragment & Navigation
implementation 'androidx.fragment:fragment:1.6.2'
implementation 'androidx.navigation:navigation-fragment:2.7.6'
implementation 'androidx.navigation:navigation-ui:2.7.6'

// RecyclerView
implementation 'androidx.recyclerview:recyclerview:1.3.2'
implementation 'androidx.cardview:cardview:1.0.0'

// Lifecycle
implementation 'androidx.lifecycle:lifecycle-viewmodel:2.7.0'
implementation 'androidx.lifecycle:lifecycle-livedata:2.7.0'
```

## 🚀 How to Run

1. **Clone/Open** the project in Android Studio
2. **Sync Gradle** dependencies
3. **Run** on emulator or physical device (API 24+)
4. App will start with **SplashFragment**
5. After 3 seconds, navigate to **DeviceListFragment**
6. **Tap** any item to view details in **DetailFragment**
7. Use **back button** to return to list

## 📱 Navigation Flow

```
MainActivity
    └─> SplashFragment (3 seconds)
            └─> DeviceListFragment (RecyclerView)
                    └─> DetailFragment (on item click)
                            └─> Back to DeviceListFragment
```

## 🎓 Key Learning Points

### 1. Fragment Management
- Creating and managing fragments
- Fragment transactions
- BackStack navigation

### 2. RecyclerView Pattern
- Adapter pattern
- ViewHolder pattern
- Click listeners

### 3. Data Transfer
- Parcelable implementation
- Bundle usage
- Fragment arguments

### 4. Device Information
- Android Build class
- Display metrics
- System settings

### 5. UI/UX
- Material Design
- Custom animations
- Responsive layouts

## 📝 Code Structure

```
app/src/main/java/me/rohinee/multifragment/
├── MainActivity.java                  # Host activity
├── SplashFragment.java               # Splash screen
├── DeviceListFragment.java           # List view
├── DetailFragment.java               # Detail view
├── adapter/
│   └── DeviceInfoAdapter.java        # RecyclerView adapter
├── model/
│   └── DeviceInfo.java              # Data model (Parcelable)
└── util/
    └── DeviceInfoManager.java        # Device info utility

app/src/main/res/
├── layout/
│   ├── activity_main.xml            # Fragment container
│   ├── fragment_splash.xml          # Splash UI
│   ├── fragment_device_list.xml     # List UI
│   ├── fragment_detail.xml          # Detail UI
│   └── item_device_info.xml         # RecyclerView item
├── anim/
│   ├── slide_in_right.xml
│   ├── slide_out_left.xml
│   ├── slide_in_left.xml
│   └── slide_out_right.xml
├── drawable/
│   ├── splash_gradient.xml
│   └── ic_device_info.xml
└── values/
    ├── colors.xml
    ├── strings.xml
    └── themes.xml
```

## 🛠️ Customization

### Add More Device Info
Edit `DeviceInfoManager.java` and add new `DeviceInfo` objects to the list:

```java
deviceInfoList.add(new DeviceInfo(
    "Property Name",
    "Property Value",
    "Description"
));
```

### Change Colors
Edit `res/values/colors.xml` to customize the color scheme.

### Modify Animations
Edit XML files in `res/anim/` to change transition effects.

## 📄 License

This project is created for educational purposes.

## 👨‍💻 Author

Rohinee Misal

---

**Built with ❤️ using Java and Material Design**
