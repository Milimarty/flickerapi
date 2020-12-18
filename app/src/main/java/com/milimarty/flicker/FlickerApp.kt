package com.milimarty.flicker

import android.app.Application
import com.milimarty.flicker.utils.Constants
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class FlickerApp: Application() {
    override fun onCreate() {
        super.onCreate()
        /**
         * init GLOBAL CONTEXT
         */
        Constants._contextG = applicationContext

    }
}