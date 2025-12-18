package me.rohinee.multifragment.model

import android.os.Parcel
import android.os.Parcelable

data class DeviceInfoKotlin(
    val title: String,
    val value: String,
    val description: String
) : Parcelable {
    
    constructor(parcel: Parcel) : this(
        parcel.readString() ?: "",
        parcel.readString() ?: "",
        parcel.readString() ?: ""
    )

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeString(title)
        parcel.writeString(value)
        parcel.writeString(description)
    }

    override fun describeContents(): Int = 0

    companion object CREATOR : Parcelable.Creator<DeviceInfoKotlin> {
        override fun createFromParcel(parcel: Parcel): DeviceInfoKotlin {
            return DeviceInfoKotlin(parcel)
        }

        override fun newArray(size: Int): Array<DeviceInfoKotlin?> {
            return arrayOfNulls(size)
        }
    }
}
