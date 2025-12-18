package me.rohinee.multifragment.util;

import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.view.WindowManager;

import me.rohinee.multifragment.model.DeviceInfo;

import java.util.ArrayList;
import java.util.List;

public class DeviceInfoManager {

    private Context context;

    public DeviceInfoManager(Context context) {
        this.context = context;
    }

    public List<DeviceInfo> getAllDeviceInfo() {
        List<DeviceInfo> deviceInfoList = new ArrayList<>();

        // Device Model
        deviceInfoList.add(new DeviceInfo(
                "Device Model",
                Build.MODEL,
                "The model name of the device"
        ));

        // Manufacturer
        deviceInfoList.add(new DeviceInfo(
                "Manufacturer",
                Build.MANUFACTURER,
                "The manufacturer of the device"
        ));

        // Brand
        deviceInfoList.add(new DeviceInfo(
                "Brand",
                Build.BRAND,
                "The consumer-visible brand name"
        ));

        // Android Version
        deviceInfoList.add(new DeviceInfo(
                "Android Version",
                Build.VERSION.RELEASE,
                "The user-visible version string"
        ));

        // SDK Version
        deviceInfoList.add(new DeviceInfo(
                "SDK Version",
                String.valueOf(Build.VERSION.SDK_INT),
                "The SDK version of the software currently running"
        ));

        // Device ID
        String deviceId = Settings.Secure.getString(
                context.getContentResolver(),
                Settings.Secure.ANDROID_ID
        );
        deviceInfoList.add(new DeviceInfo(
                "Device ID",
                deviceId,
                "Unique device identifier"
        ));

        // Display Info
        WindowManager windowManager = (WindowManager) context.getSystemService(Context.WINDOW_SERVICE);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (windowManager != null) {
            windowManager.getDefaultDisplay().getMetrics(displayMetrics);
            
            deviceInfoList.add(new DeviceInfo(
                    "Screen Width",
                    displayMetrics.widthPixels + " px",
                    "Width of the display in pixels"
            ));

            deviceInfoList.add(new DeviceInfo(
                    "Screen Height",
                    displayMetrics.heightPixels + " px",
                    "Height of the display in pixels"
            ));

            deviceInfoList.add(new DeviceInfo(
                    "Screen Density",
                    displayMetrics.density + " (" + displayMetrics.densityDpi + " dpi)",
                    "Logical density of the display"
            ));
        }

        // Hardware
        deviceInfoList.add(new DeviceInfo(
                "Hardware",
                Build.HARDWARE,
                "The name of the hardware (from the kernel)"
        ));

        // Product
        deviceInfoList.add(new DeviceInfo(
                "Product",
                Build.PRODUCT,
                "The name of the overall product"
        ));

        // Board
        deviceInfoList.add(new DeviceInfo(
                "Board",
                Build.BOARD,
                "The name of the underlying board"
        ));

        // Bootloader
        deviceInfoList.add(new DeviceInfo(
                "Bootloader",
                Build.BOOTLOADER,
                "The system bootloader version"
        ));

        // Build ID
        deviceInfoList.add(new DeviceInfo(
                "Build ID",
                Build.ID,
                "A build ID string meant for displaying to the user"
        ));

        return deviceInfoList;
    }
}
