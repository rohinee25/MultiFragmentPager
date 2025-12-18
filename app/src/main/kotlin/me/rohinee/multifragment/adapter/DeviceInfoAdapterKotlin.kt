package me.rohinee.multifragment.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import me.rohinee.multifragment.R
import me.rohinee.multifragment.model.DeviceInfoKotlin

class DeviceInfoAdapterKotlin(
    private val deviceInfoList: List<DeviceInfoKotlin>,
    private val onItemClick: (DeviceInfoKotlin) -> Unit
) : RecyclerView.Adapter<DeviceInfoAdapterKotlin.DeviceInfoViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DeviceInfoViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_device_info, parent, false)
        return DeviceInfoViewHolder(view)
    }

    override fun onBindViewHolder(holder: DeviceInfoViewHolder, position: Int) {
        holder.bind(deviceInfoList[position], onItemClick)
    }

    override fun getItemCount() = deviceInfoList.size

    class DeviceInfoViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tvTitle: TextView = itemView.findViewById(R.id.tv_title)
        private val tvValue: TextView = itemView.findViewById(R.id.tv_value)
        private val tvDescription: TextView = itemView.findViewById(R.id.tv_description)

        fun bind(deviceInfo: DeviceInfoKotlin, onItemClick: (DeviceInfoKotlin) -> Unit) {
            tvTitle.text = deviceInfo.title
            tvValue.text = deviceInfo.value
            tvDescription.text = deviceInfo.description

            itemView.setOnClickListener {
                onItemClick(deviceInfo)
            }
        }
    }
}
