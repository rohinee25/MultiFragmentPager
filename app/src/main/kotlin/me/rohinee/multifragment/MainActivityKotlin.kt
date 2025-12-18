package me.rohinee.multifragment

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class MainActivityKotlin : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main_kotlin)

        // Load SplashFragment on app start
        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_container_kotlin, SplashFragmentKotlin())
                .commit()
        }
    }
}
