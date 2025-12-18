package me.rohinee.multifragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.appcompat.widget.Toolbar
import androidx.fragment.app.Fragment
import androidx.viewpager2.widget.ViewPager2
import me.rohinee.multifragment.adapter.DeviceCarouselAdapterKotlin
import me.rohinee.multifragment.model.DeviceInfoKotlin
import me.rohinee.multifragment.util.CarouselPageTransformerKotlin
import me.rohinee.multifragment.util.DeviceInfoManagerKotlin

class CarouselFragmentKotlin : Fragment() {

    private var viewPager: ViewPager2? = null
    private lateinit var adapter: DeviceCarouselAdapterKotlin
    private lateinit var deviceInfoList: List<DeviceInfoKotlin>

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_carousel, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Set up toolbar
        view.findViewById<Toolbar>(R.id.toolbar)?.apply {
            setNavigationOnClickListener {
                parentFragmentManager.popBackStack()
            }
        }

        // Get device information
        deviceInfoList = DeviceInfoManagerKotlin(requireContext()).getAllDeviceInfo()

        // Create adapter
        adapter = DeviceCarouselAdapterKotlin(deviceInfoList) { deviceInfo, position ->
            navigateToDetail(deviceInfo)
        }

        // Initialize ViewPager2
        viewPager = view.findViewById<ViewPager2>(R.id.view_pager)?.apply {
            // Set adapter
            this.adapter = this@CarouselFragmentKotlin.adapter

            // Apply 3D carousel effect
            setPageTransformer(CarouselPageTransformerKotlin())

            // Set offscreen page limit for smooth scrolling
            offscreenPageLimit = 3

            // Add page change callback
            registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
                override fun onPageSelected(position: Int) {
                    super.onPageSelected(position)
                    // You can add analytics or update UI based on current page
                }
            })
        }

        // Show list button
        view.findViewById<Button>(R.id.btn_show_list)?.setOnClickListener {
            navigateToListView()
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

    private fun navigateToListView() {
        val listFragment = DeviceListFragmentKotlin()
        
        parentFragmentManager.beginTransaction()
            .setCustomAnimations(
                android.R.anim.fade_in,
                android.R.anim.fade_out
            )
            .replace(R.id.fragment_container_kotlin, listFragment)
            .commit()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        viewPager?.adapter = null
        viewPager = null
    }
}
