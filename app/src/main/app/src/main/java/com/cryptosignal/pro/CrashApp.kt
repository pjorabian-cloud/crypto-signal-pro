package com.cryptosignal.pro

import android.app.Application
import android.util.Log
import java.io.File

class CrashApp : Application() {

    override fun onCreate() {
        super.onCreate()

        val previousHandler = Thread.getDefaultUncaughtExceptionHandler()

        Thread.setDefaultUncaughtExceptionHandler { thread, error ->
            try {
                File(filesDir, "crash_log.txt").writeText(
                    "Thread: ${thread.name}\n\n" +
                    Log.getStackTraceString(error)
                )
            } catch (_: Exception) {
            }

            if (previousHandler != null) {
                previousHandler.uncaughtException(thread, error)
            } else {
                android.os.Process.killProcess(
                    android.os.Process.myPid()
                )
                kotlin.system.exitProcess(10)
            }
        }
    }
}
