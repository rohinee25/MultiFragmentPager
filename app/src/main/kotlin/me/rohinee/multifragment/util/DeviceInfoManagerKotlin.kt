package me.rohinee.multifragment.util

import android.content.Context
import android.os.Build
import android.provider.Settings
import android.util.DisplayMetrics
import android.view.WindowManager
import me.rohinee.multifragment.model.DeviceInfoKotlin

class DeviceInfoManagerKotlin(private val context: Context) {

    fun getAllDeviceInfo(): List<DeviceInfoKotlin> {
        return listOf(
            // Device Model
            DeviceInfoKotlin(
                title = "Device Model",
                value = Build.MODEL,
                description = "The model name of the device"
            ),

            // Manufacturer
            DeviceInfoKotlin(
                title = "Manufacturer",
                value = Build.MANUFACTURER,
                description = "The manufacturer of the device"
            ),

            // Brand
            DeviceInfoKotlin(
                title = "Brand",
                value = Build.BRAND,
                description = "The consumer-visible brand name"
            ),

            // Android Version
            DeviceInfoKotlin(
                title = "Android Version",
                value = Build.VERSION.RELEASE,
                description = "The user-visible version string"
            ),

            // SDK Version
            DeviceInfoKotlin(
                title = "SDK Version",
                value = Build.VERSION.SDK_INT.toString(),
                description = "The SDK version of the software currently running"
            ),

            // Device ID
            DeviceInfoKotlin(
                title = "Device ID",
                value = Settings.Secure.getString(context.contentResolver, Settings.Secure.ANDROID_ID),
                description = "Unique device identifier"
            ),

            // Display Info
            *getDisplayInfo(),

            // Hardware
            DeviceInfoKotlin(
                title = "Hardware",
                value = Build.HARDWARE,
                description = "The name of the hardware (from the kernel)"
            ),

            // Product
            DeviceInfoKotlin(
                title = "Product",
                value = Build.PRODUCT,
                description = "The name of the overall product"
            ),

            // Board
            DeviceInfoKotlin(
                title = "Board",
                value = Build.BOARD,
                description = "The name of the underlying board"
            ),

            // Bootloader
            DeviceInfoKotlin(
                title = "Bootloader",
                value = Build.BOOTLOADER,
                description = "The system bootloader version"
            ),

            // Build ID
            DeviceInfoKotlin(
                title = "Build ID",
                value = Build.ID,
                description = "A build ID string meant for displaying to the user"
            )
        )
    }

    private fun getDisplayInfo(): Array<DeviceInfoKotlin> {
        val windowManager = context.getSystemService(Context.WINDOW_SERVICE) as? WindowManager
        val displayMetrics = DisplayMetrics()
        windowManager?.defaultDisplay?.getMetrics(displayMetrics)

        return arrayOf(
            DeviceInfoKotlin(
                title = "Screen Width",
                value = "${displayMetrics.widthPixels} px",
                description = "Width of the display in pixels"
            ),
            DeviceInfoKotlin(
                title = "Screen Height",
                value = "${displayMetrics.heightPixels} px",
                description = "Height of the display in pixels"
            ),
            DeviceInfoKotlin(
                title = "Screen Density",
                value = "${displayMetrics.density} (${displayMetrics.densityDpi} dpi)",
                description = "Logical density of the display"
            )
        )
    }
}
