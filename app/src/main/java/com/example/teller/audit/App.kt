package com.example.teller.audit

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("teller-audit-trail", "engine ready=$ok ($message)") }
    }
}
