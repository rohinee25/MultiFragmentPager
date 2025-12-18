package me.rohinee.multifragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.appcompat.widget.Toolbar
import androidx.fragment.app.Fragment
import me.rohinee.multifragment.model.DeviceInfoKotlin

class DetailFragmentKotlin : Fragment() {

    private var deviceInfo: DeviceInfoKotlin? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            deviceInfo = it.getParcelable(ARG_DEVICE_INFO)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_detail, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Set up toolbar
        view.findViewById<Toolbar>(R.id.toolbar)?.apply {
            setNavigationOnClickListener {
                parentFragmentManager.popBackStack()
            }
        }

        // Display device info
        deviceInfo?.let { info ->
            view.findViewById<TextView>(R.id.tv_detail_title)?.text = info.title
            view.findViewById<TextView>(R.id.tv_detail_value)?.text = info.value
            view.findViewById<TextView>(R.id.tv_detail_description)?.text = info.description
        }
    }

    companion object {
        private const val ARG_DEVICE_INFO = "device_info"

        fun newInstance(deviceInfo: DeviceInfoKotlin) = DetailFragmentKotlin().apply {
            arguments = Bundle().apply {
                putParcelable(ARG_DEVICE_INFO, deviceInfo)
            }
        }
    }
}
