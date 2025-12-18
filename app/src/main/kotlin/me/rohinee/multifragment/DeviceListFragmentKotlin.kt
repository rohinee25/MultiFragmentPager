package me.rohinee.multifragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import me.rohinee.multifragment.adapter.DeviceInfoAdapterKotlin
import me.rohinee.multifragment.model.DeviceInfoKotlin
import me.rohinee.multifragment.util.DeviceInfoManagerKotlin

class DeviceListFragmentKotlin : Fragment() {

    private var recyclerView: RecyclerView? = null
    private lateinit var adapter: DeviceInfoAdapterKotlin
    private lateinit var deviceInfoList: List<DeviceInfoKotlin>

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_device_list, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Initialize RecyclerView
        recyclerView = view.findViewById<RecyclerView>(R.id.recycler_view)?.apply {
            layoutManager = LinearLayoutManager(context)
            setHasFixedSize(true)
        }

        // Get device information
        deviceInfoList = DeviceInfoManagerKotlin(requireContext()).getAllDeviceInfo()

        // Set up adapter
        adapter = DeviceInfoAdapterKotlin(deviceInfoList) { deviceInfo ->
            navigateToDetail(deviceInfo)
        }
        recyclerView?.adapter = adapter

        // Show carousel button
        view.findViewById<Button>(R.id.btn_show_carousel)?.setOnClickListener {
            navigateToCarousel()
        }
    }

    private fun navigateToDetail(deviceInfo: DeviceInfoKotlin) {
        val detailFragment = DetailFragmentKotlin.newInstance(deviceInfo)
        
        parentFragmentManager.beginTransaction()
            .setCustomAnimations(
                R.anim.slide_in_right,
                R.anim.slide_out_left,
                R.anim.slide_in_left,
                R.anim.slide_out_right
            )
            .replace(R.id.fragment_container_kotlin, detailFragment)
            .addToBackStack(null)
            .commit()
    }

    private fun navigateToCarousel() {
        val carouselFragment = CarouselFragmentKotlin()
        
        parentFragmentManager.beginTransaction()
            .setCustomAnimations(
                android.R.anim.fade_in,
                android.R.anim.fade_out
            )
            .replace(R.id.fragment_container_kotlin, carouselFragment)
            .commit()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        recyclerView = null
    }
}
