package com.example.carehome.tuner

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("carehome-match-notes", "engine ready=$ok ($message)") }
    }
}
