package com.example.depot.audit

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("shift-clock-ledger", "engine ready=$ok ($message)") }
    }
}
