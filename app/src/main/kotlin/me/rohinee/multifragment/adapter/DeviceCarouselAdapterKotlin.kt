package me.rohinee.multifragment.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import me.rohinee.multifragment.R
import me.rohinee.multifragment.model.DeviceInfoKotlin

class DeviceCarouselAdapterKotlin(
    private val deviceInfoList: List<DeviceInfoKotlin>,
    private val onItemClick: (DeviceInfoKotlin, Int) -> Unit
) : RecyclerView.Adapter<DeviceCarouselAdapterKotlin.CarouselViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CarouselViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_carousel_card, parent, false)
        return CarouselViewHolder(view)
    }

    override fun onBindViewHolder(holder: CarouselViewHolder, position: Int) {
        holder.bind(deviceInfoList[position], position, deviceInfoList.size, onItemClick)
    }

    override fun getItemCount() = deviceInfoList.size

    class CarouselViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tvTitle: TextView = itemView.findViewById(R.id.tv_carousel_title)
        private val tvValue: TextView = itemView.findViewById(R.id.tv_carousel_value)
        private val tvDescription: TextView = itemView.findViewById(R.id.tv_carousel_description)
        private val tvPositionIndicator: TextView = itemView.findViewById(R.id.tv_position_indicator)

        fun bind(
            deviceInfo: DeviceInfoKotlin,
            position: Int,
            totalItems: Int,
            onItemClick: (DeviceInfoKotlin, Int) -> Unit
        ) {
            tvTitle.text = deviceInfo.title
            tvValue.text = deviceInfo.value
            tvDescription.text = deviceInfo.description
            tvPositionIndicator.text = "${position + 1} / $totalItems"

            itemView.setOnClickListener {
                onItemClick(deviceInfo, position)
            }
        }
    }
}
