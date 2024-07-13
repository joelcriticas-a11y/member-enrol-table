package com.example.agm.enrol

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("member-enrol-table", "engine ready=$ok ($message)") }
    }
}
