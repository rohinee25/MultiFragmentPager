# MultiFragment Project Structure

## 📁 Complete File Tree

```
MultiFragment/
│
├── app/
│   ├── build.gradle.kts                    # Build configuration with dependencies
│   └── src/
│       └── main/
│           ├── AndroidManifest.xml         # App manifest
│           │
│           ├── java/me/rohinee/multifragment/
│           │   ├── MainActivity.java       # ✨ Main activity (Fragment container)
│           │   ├── SplashFragment.java     # ✨ Splash screen fragment
│           │   ├── DeviceListFragment.java # ✨ List fragment with RecyclerView
│           │   ├── DetailFragment.java     # ✨ Detail view fragment
│           │   │
│           │   ├── adapter/
│           │   │   └── DeviceInfoAdapter.java  # ✨ RecyclerView adapter
│           │   │
│           │   ├── model/
│           │   │   └── DeviceInfo.java     # ✨ Data model (Parcelable)
│           │   │
│           │   └── util/
│           │       └── DeviceInfoManager.java  # ✨ Device info utility
│           │
│           └── res/
│               ├── layout/
│               │   ├── activity_main.xml           # Main activity layout
│               │   ├── fragment_splash.xml         # Splash fragment UI
│               │   ├── fragment_device_list.xml    # List fragment UI
│               │   ├── fragment_detail.xml         # Detail fragment UI
│               │   └── item_device_info.xml        # RecyclerView item layout
│               │
│               ├── anim/
│               │   ├── slide_in_right.xml          # Enter from right animation
│               │   ├── slide_out_left.xml          # Exit to left animation
│               │   ├── slide_in_left.xml           # Enter from left animation
│               │   └── slide_out_right.xml         # Exit to right animation
│               │
│               ├── drawable/
│               │   ├── splash_gradient.xml         # Gradient background
│               │   └── ic_device_info.xml          # Device info icon
│               │
│               ├── values/
│               │   ├── colors.xml                  # Color definitions
│               │   ├── strings.xml                 # String resources
│               │   └── themes.xml                  # App theme
│               │
│               ├── mipmap-*/                       # App icons (various densities)
│               └── xml/
│                   ├── backup_rules.xml
│                   └── data_extraction_rules.xml
│
├── README.md                               # 📖 Main documentation
├── USAGE_GUIDE.md                          # 📖 Detailed usage guide
└── PROJECT_STRUCTURE.md                    # 📖 This file
```

## 📦 File Descriptions

### Java Files (Core Logic)

#### 1. **MainActivity.java**
- **Purpose**: Host activity for all fragments
- **Key Features**:
  - Fragment container setup
  - Loads SplashFragment initially
- **Lines of Code**: ~25

#### 2. **SplashFragment.java**
- **Purpose**: Initial splash screen
- **Key Features**:
  - 3-second timer
  - Auto-navigation to DeviceListFragment
  - Gradient background UI
- **Lines of Code**: ~40

#### 3. **DeviceListFragment.java**
- **Purpose**: Display device info in RecyclerView
- **Key Features**:
  - RecyclerView setup
  - Click listener implementation
  - Navigation to DetailFragment with data
- **Lines of Code**: ~60

#### 4. **DetailFragment.java**
- **Purpose**: Show detailed device information
- **Key Features**:
  - Receives Parcelable data via Bundle
  - Back navigation support
  - Beautiful card-based UI
- **Lines of Code**: ~70

#### 5. **DeviceInfoAdapter.java** (adapter/)
- **Purpose**: RecyclerView adapter
- **Key Features**:
  - ViewHolder pattern
  - OnItemClickListener interface
  - Data binding
- **Lines of Code**: ~75

#### 6. **DeviceInfo.java** (model/)
- **Purpose**: Data model class
- **Key Features**:
  - Parcelable implementation
  - Holds title, value, description
  - Efficient data transfer
- **Lines of Code**: ~70

#### 7. **DeviceInfoManager.java** (util/)
- **Purpose**: Device information utility
- **Key Features**:
  - Fetches device details
  - Uses Build, DisplayMetrics, Settings classes
  - Returns List<DeviceInfo>
- **Lines of Code**: ~120

### XML Layout Files

#### 1. **activity_main.xml**
- **Purpose**: Main activity container
- **Components**: FrameLayout for fragment hosting

#### 2. **fragment_splash.xml**
- **Purpose**: Splash screen UI
- **Components**:
  - Gradient background
  - App icon ImageView
  - Title and subtitle TextViews
  - ProgressBar

#### 3. **fragment_device_list.xml**
- **Purpose**: List fragment UI
- **Components**:
  - MaterialToolbar
  - RecyclerView

#### 4. **fragment_detail.xml**
- **Purpose**: Detail view UI
- **Components**:
  - MaterialToolbar with back button
  - ScrollView with MaterialCardViews
  - Icon, title, value, description TextViews

#### 5. **item_device_info.xml**
- **Purpose**: RecyclerView item
- **Components**:
  - MaterialCardView
  - Title, value, description TextViews

### Resource Files

#### Animation Files (anim/)
- **slide_in_right.xml**: Fragment enters from right
- **slide_out_left.xml**: Fragment exits to left
- **slide_in_left.xml**: Fragment enters from left (back)
- **slide_out_right.xml**: Fragment exits to right (back)

#### Drawable Files
- **splash_gradient.xml**: Purple-pink gradient
- **ic_device_info.xml**: Device icon vector

#### Values Files
- **colors.xml**: App color palette
- **strings.xml**: All string resources
- **themes.xml**: Material theme configuration

## 🔄 Data Flow

```
User Action Flow:
─────────────────
1. App Launch
   └─> MainActivity creates
       └─> SplashFragment shown
           └─> 3-second delay
               └─> Navigate to DeviceListFragment

2. DeviceListFragment loads
   └─> DeviceInfoManager.getAllDeviceInfo()
       └─> Returns List<DeviceInfo>
           └─> DeviceInfoAdapter displays in RecyclerView

3. User clicks item
   └─> OnItemClickListener.onItemClick(deviceInfo)
       └─> navigateToDetail(deviceInfo)
           └─> DetailFragment.newInstance(deviceInfo)
               └─> Bundle with Parcelable
                   └─> DetailFragment receives and displays data

4. User presses back
   └─> FragmentManager.popBackStack()
       └─> Returns to DeviceListFragment
```

## 📊 Component Interactions

```
┌─────────────────────────────────��───────────────────────┐
│                     MainActivity                         │
│  • Hosts Fragment Container                             │
│  • Manages Fragment Transactions                        │
└────────────────────┬────────────────────────────────────┘
                     │
        ┌────────────┼────────────┐
        │            │            │
        ▼            ▼            ▼
┌──────────────┬──────────────┬──────────────┐
│SplashFragment│DeviceList    │DetailFragment│
│              │Fragment      │              │
└──────────────┴──────┬───────┴──────────────┘
                      │
                      │ uses
                      ▼
              ┌──────────────┐
              │DeviceInfo    │
              │Adapter       │
              └──────┬───────┘
                     │
                     │ binds
                     ▼
              ┌──────────────┐        ┌──────────────┐
              │DeviceInfo    │───────>│DeviceInfo    │
              │ViewHolder    │  uses  │Model         │
              └──────────────┘        └──────┬───────┘
                                             │
                                             │ created by
                                             ▼
                                      ┌──────────────┐
                                      │DeviceInfo    │
                                      │Manager       │
                                      └──────────────┘
```

## 🎯 Key Design Patterns

### 1. **Fragment Architecture**
- Single Activity, Multiple Fragments
- Fragment Transaction for navigation
- BackStack management

### 2. **Adapter Pattern** (RecyclerView)
- DeviceInfoAdapter
- ViewHolder pattern for efficiency

### 3. **Parcelable Pattern**
- Efficient data serialization
- Bundle-based data transfer

### 4. **Builder Pattern** (Fragment creation)
- `newInstance()` factory method
- Arguments via Bundle

### 5. **Observer Pattern** (Click Listeners)
- OnItemClickListener interface
- Callback-based communication

## 📝 Code Statistics

| Component | Files | Approx. Lines |
|-----------|-------|---------------|
| Java Classes | 7 | ~460 |
| XML Layouts | 5 | ~300 |
| Animations | 4 | ~40 |
| Resources | 3 | ~50 |
| **Total** | **19** | **~850** |

## 🚀 Build Configuration

### Dependencies in `build.gradle.kts`

```kotlin
// Core
- androidx.appcompat:appcompat:1.6.1
- com.google.android.material:material:1.11.0
- androidx.constraintlayout:constraintlayout:2.1.4

// Fragment & Navigation
- androidx.fragment:fragment:1.6.2
- androidx.navigation:navigation-fragment:2.7.6
- androidx.navigation:navigation-ui:2.7.6

// RecyclerView
- androidx.recyclerview:recyclerview:1.3.2
- androidx.cardview:cardview:1.0.0

// Lifecycle
- androidx.lifecycle:lifecycle-viewmodel:2.7.0
- androidx.lifecycle:lifecycle-livedata:2.7.0
```

### Build Features
- **ViewBinding**: Enabled
- **minSdk**: 24
- **targetSdk**: 36
- **compileSdk**: 36

## 🎨 UI Components Used

### Material Design Components
- MaterialCardView
- MaterialToolbar
- ConstraintLayout
- RecyclerView
- ProgressBar

### Custom UI Elements
- Gradient backgrounds
- Vector icons
- Custom animations
- Themed colors

## 📚 Learning Resources

Each file in this project demonstrates:

1. **MainActivity.java**: Fragment management
2. **Fragment classes**: Fragment lifecycle
3. **DeviceInfo.java**: Parcelable implementation
4. **DeviceInfoAdapter.java**: RecyclerView patterns
5. **DeviceInfoManager.java**: Android system APIs
6. **XML layouts**: Material Design principles
7. **Animations**: Fragment transitions

## 🔍 Quick Reference

### Find Components by Feature

**Fragment Navigation:**
- MainActivity.java
- SplashFragment.java (lines 28-38)
- DeviceListFragment.java (lines 47-63)

**Data Transfer:**
- DeviceInfo.java (entire file)
- DetailFragment.java (lines 13-30)
- DeviceListFragment.java (line 47-63)

**RecyclerView:**
- DeviceInfoAdapter.java (entire file)
- DeviceListFragment.java (lines 28-38)
- item_device_info.xml

**Device Information:**
- DeviceInfoManager.java (entire file)

**UI Design:**
- All XML files in res/layout/
- colors.xml
- themes.xml

---

**This structure follows Android best practices and is ready for production! 🎉**
