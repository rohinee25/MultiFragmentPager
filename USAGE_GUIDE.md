# MultiFragment Usage Guide

## 🎯 Understanding Data Transfer Between Fragments

This guide explains in detail how data is transferred between fragments in this application.

## 📊 Data Flow Diagram

```
┌─────────────────────────────────────────────────────────────┐
│                     MainActivity.java                        │
│  ┌───────────────────────────────────────────────────────┐  │
│  │           Fragment Container (R.id.fragment_container)│  │
│  └───────────────────────────────────────────────────────┘  │
└─────────────────────────────────────────────────────────────┘
                           │
                           ▼
        ┌──────────────────────────────────────┐
        │      SplashFragment.java              │
        │  • Shows splash screen (3 seconds)    │
        │  • Uses Handler.postDelayed()         │
        └──────────────────────────────────────┘
                           │
                    (Fragment Transaction)
                           ▼
        ┌──────────────────────────────────────┐
        │    DeviceListFragment.java            │
        │  • Gets device info from Manager      │
        │  • Displays in RecyclerView           │
        │  • Implements OnItemClickListener     │
        └──────────────────────────────────────┘
                           │
                    (Item Click Event)
                           │
                ┌──────────▼────────────┐
                │  DeviceInfo Object    │
                │  (Parcelable)         │
                └──────────┬────────────┘
                           │
                    (Bundle Transfer)
                           ▼
        ┌──────────────────────────────────────┐
        │      DetailFragment.java              │
        │  • Receives Bundle with DeviceInfo    │
        │  • Extracts Parcelable object         │
        │  • Displays detailed information      │
        └──────────────────────────────────────┘
```

## 🔄 Step-by-Step: How Data Transfer Works

### Step 1: User Clicks Item in RecyclerView

**File: `DeviceListFragment.java`**

```java
@Override
public void onItemClick(DeviceInfo deviceInfo) {
    // This method is called when user taps a RecyclerView item
    navigateToDetail(deviceInfo);
}
```

### Step 2: Prepare Data for Transfer

**File: `DeviceListFragment.java`**

```java
private void navigateToDetail(DeviceInfo deviceInfo) {
    // Create DetailFragment instance with data
    DetailFragment detailFragment = DetailFragment.newInstance(deviceInfo);
    
    // Perform fragment transaction
    FragmentTransaction transaction = getActivity()
        .getSupportFragmentManager()
        .beginTransaction();
    
    // Add custom animations
    transaction.setCustomAnimations(
        R.anim.slide_in_right,
        R.anim.slide_out_left,
        R.anim.slide_in_left,
        R.anim.slide_out_right
    );
    
    // Replace current fragment
    transaction.replace(R.id.fragment_container, detailFragment);
    
    // Add to back stack (enables back navigation)
    transaction.addToBackStack(null);
    
    // Execute transaction
    transaction.commit();
}
```

### Step 3: Create Fragment with Arguments

**File: `DetailFragment.java`**

```java
public static DetailFragment newInstance(DeviceInfo deviceInfo) {
    DetailFragment fragment = new DetailFragment();
    
    // Create Bundle to hold data
    Bundle args = new Bundle();
    
    // Put Parcelable object in Bundle
    args.putParcelable(ARG_DEVICE_INFO, deviceInfo);
    
    // Attach arguments to fragment
    fragment.setArguments(args);
    
    return fragment;
}
```

### Step 4: Retrieve Data in DetailFragment

**File: `DetailFragment.java`**

```java
@Override
public void onCreate(@Nullable Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    
    // Check if arguments exist
    if (getArguments() != null) {
        // Extract Parcelable object from Bundle
        deviceInfo = getArguments().getParcelable(ARG_DEVICE_INFO);
    }
}

@Override
public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
    super.onViewCreated(view, savedInstanceState);
    
    // Use the received data
    if (deviceInfo != null) {
        TextView tvTitle = view.findViewById(R.id.tv_detail_title);
        TextView tvValue = view.findViewById(R.id.tv_detail_value);
        TextView tvDescription = view.findViewById(R.id.tv_detail_description);
        
        // Display the data
        tvTitle.setText(deviceInfo.getTitle());
        tvValue.setText(deviceInfo.getValue());
        tvDescription.setText(deviceInfo.getDescription());
    }
}
```

## 🎁 Understanding Parcelable

### Why Parcelable?

**File: `DeviceInfo.java`**

The `DeviceInfo` class implements `Parcelable` interface, which allows it to be:
1. **Efficiently serialized** for inter-component communication
2. **Passed through Bundles** between fragments
3. **Faster than Serializable** (Android-optimized)

### Parcelable Implementation

```java
public class DeviceInfo implements Parcelable {
    private String title;
    private String value;
    private String description;
    
    // Constructor
    public DeviceInfo(String title, String value, String description) {
        this.title = title;
        this.value = value;
        this.description = description;
    }
    
    // Parcelable constructor - reads from Parcel
    protected DeviceInfo(Parcel in) {
        title = in.readString();
        value = in.readString();
        description = in.readString();
    }
    
    // Creator - required for Parcelable
    public static final Creator<DeviceInfo> CREATOR = new Creator<DeviceInfo>() {
        @Override
        public DeviceInfo createFromParcel(Parcel in) {
            return new DeviceInfo(in);
        }
        
        @Override
        public DeviceInfo[] newArray(int size) {
            return new DeviceInfo[size];
        }
    };
    
    // Write object to Parcel
    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(title);
        dest.writeString(value);
        dest.writeString(description);
    }
    
    @Override
    public int describeContents() {
        return 0;
    }
}
```

### Key Points:
1. **writeToParcel()**: Writes object data to Parcel (serialization)
2. **Constructor(Parcel in)**: Reads data from Parcel (deserialization)
3. **CREATOR**: Required static field for creating instances
4. **Order matters**: Write and read order must be identical

## 📱 Device Information Collection

### How DeviceInfoManager Works

**File: `DeviceInfoManager.java`**

```java
public class DeviceInfoManager {
    private Context context;
    
    public DeviceInfoManager(Context context) {
        this.context = context;
    }
    
    public List<DeviceInfo> getAllDeviceInfo() {
        List<DeviceInfo> deviceInfoList = new ArrayList<>();
        
        // Example: Get device model
        deviceInfoList.add(new DeviceInfo(
            "Device Model",           // Title
            Build.MODEL,              // Value from Android Build class
            "The model name of the device"  // Description
        ));
        
        // Example: Get screen width
        WindowManager wm = (WindowManager) context.getSystemService(Context.WINDOW_SERVICE);
        DisplayMetrics dm = new DisplayMetrics();
        wm.getDefaultDisplay().getMetrics(dm);
        
        deviceInfoList.add(new DeviceInfo(
            "Screen Width",
            dm.widthPixels + " px",
            "Width of the display in pixels"
        ));
        
        // ... more device information
        
        return deviceInfoList;
    }
}
```

### Android Classes Used:

1. **Build**: System information
   - `Build.MODEL`: Device model
   - `Build.MANUFACTURER`: Manufacturer name
   - `Build.VERSION.RELEASE`: Android version
   - `Build.VERSION.SDK_INT`: SDK level

2. **DisplayMetrics**: Screen information
   - `widthPixels`: Screen width
   - `heightPixels`: Screen height
   - `density`: Screen density
   - `densityDpi`: DPI value

3. **Settings.Secure**: Device identifiers
   - `ANDROID_ID`: Unique device ID

## 🎨 RecyclerView Implementation

### Adapter Pattern

**File: `DeviceInfoAdapter.java`**

```java
public class DeviceInfoAdapter extends RecyclerView.Adapter<DeviceInfoViewHolder> {
    
    private List<DeviceInfo> deviceInfoList;
    private OnItemClickListener listener;
    
    // Interface for click events
    public interface OnItemClickListener {
        void onItemClick(DeviceInfo deviceInfo);
    }
    
    // Constructor
    public DeviceInfoAdapter(List<DeviceInfo> deviceInfoList, OnItemClickListener listener) {
        this.deviceInfoList = deviceInfoList;
        this.listener = listener;
    }
    
    // Create ViewHolder
    @Override
    public DeviceInfoViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_device_info, parent, false);
        return new DeviceInfoViewHolder(view);
    }
    
    // Bind data to ViewHolder
    @Override
    public void onBindViewHolder(DeviceInfoViewHolder holder, int position) {
        DeviceInfo deviceInfo = deviceInfoList.get(position);
        holder.bind(deviceInfo, listener);
    }
    
    // Return item count
    @Override
    public int getItemCount() {
        return deviceInfoList != null ? deviceInfoList.size() : 0;
    }
}
```

### ViewHolder Pattern

```java
public static class DeviceInfoViewHolder extends RecyclerView.ViewHolder {
    private TextView tvTitle;
    private TextView tvValue;
    private TextView tvDescription;
    
    public DeviceInfoViewHolder(View itemView) {
        super(itemView);
        tvTitle = itemView.findViewById(R.id.tv_title);
        tvValue = itemView.findViewById(R.id.tv_value);
        tvDescription = itemView.findViewById(R.id.tv_description);
    }
    
    public void bind(final DeviceInfo deviceInfo, final OnItemClickListener listener) {
        // Set text values
        tvTitle.setText(deviceInfo.getTitle());
        tvValue.setText(deviceInfo.getValue());
        tvDescription.setText(deviceInfo.getDescription());
        
        // Set click listener
        itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (listener != null) {
                    listener.onItemClick(deviceInfo);
                }
            }
        });
    }
}
```

## 🔧 Common Modifications

### 1. Add New Device Information

Edit `DeviceInfoManager.java`:

```java
// Add to getAllDeviceInfo() method
deviceInfoList.add(new DeviceInfo(
    "Battery Level",
    getBatteryLevel() + "%",
    "Current battery percentage"
));

private int getBatteryLevel() {
    // Implement battery level retrieval
    // You'll need to register a BroadcastReceiver for battery status
}
```

### 2. Pass Multiple Objects

Modify `DetailFragment.newInstance()`:

```java
public static DetailFragment newInstance(DeviceInfo deviceInfo, String extraData) {
    DetailFragment fragment = new DetailFragment();
    Bundle args = new Bundle();
    args.putParcelable(ARG_DEVICE_INFO, deviceInfo);
    args.putString(ARG_EXTRA_DATA, extraData);
    fragment.setArguments(args);
    return fragment;
}
```

### 3. Share Data with ViewModel (Alternative Method)

Create a SharedViewModel:

```java
public class SharedViewModel extends ViewModel {
    private MutableLiveData<DeviceInfo> selectedItem = new MutableLiveData<>();
    
    public void selectItem(DeviceInfo item) {
        selectedItem.setValue(item);
    }
    
    public LiveData<DeviceInfo> getSelectedItem() {
        return selectedItem;
    }
}
```

In both fragments:

```java
// Get shared ViewModel
SharedViewModel viewModel = new ViewModelProvider(requireActivity())
    .get(SharedViewModel.class);

// In DeviceListFragment
viewModel.selectItem(deviceInfo);

// In DetailFragment
viewModel.getSelectedItem().observe(getViewLifecycleOwner(), deviceInfo -> {
    // Update UI
});
```

## 📚 Additional Resources

### Fragment Transactions
- Always check if activity is not null before transactions
- Use `addToBackStack()` for back navigation
- `commitAllowingStateLoss()` if state loss is acceptable

### Memory Considerations
- Avoid passing large objects via Bundle
- Consider using ViewModel for larger datasets
- Use Parcelable over Serializable for better performance

### Best Practices
1. **Check null**: Always check if arguments/context are not null
2. **Lifecycle aware**: Use lifecycle-aware components
3. **Avoid static context**: Don't store context in static variables
4. **Fragment communication**: Use interfaces or ViewModels

## 🎓 Quiz Yourself

1. What interface must a class implement to be passed via Bundle?
2. What's the difference between `replace()` and `add()` in FragmentTransaction?
3. Why do we need `addToBackStack()`?
4. What happens if you don't implement CREATOR in Parcelable?
5. How does RecyclerView improve performance over ListView?

### Answers:
1. Parcelable (or Serializable, but Parcelable is preferred)
2. replace() removes existing fragment, add() keeps it in memory
3. Enables back button navigation to previous fragment
4. Android can't create instances from Parcel, causing crash
5. ViewHolder pattern reduces findViewById() calls, improving scroll performance

---

**Happy Coding! 🚀**
