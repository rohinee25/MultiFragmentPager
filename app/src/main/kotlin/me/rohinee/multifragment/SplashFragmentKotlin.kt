package me.rohinee.multifragment

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment

class SplashFragmentKotlin : Fragment() {

    private val splashDuration = 3000L // 3 seconds

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_splash, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Navigate to CarouselFragment after splash duration
        Handler(Looper.getMainLooper()).postDelayed({
            navigateToCarousel()
        }, splashDuration)
    }

    private fun navigateToCarousel() {
        parentFragmentManager.beginTransaction()
            .setCustomAnimations(
                android.R.anim.fade_in,
                android.R.anim.fade_out
            )
            .replace(R.id.fragment_container_kotlin, CarouselFragmentKotlin())
            .commit()
    }
}
