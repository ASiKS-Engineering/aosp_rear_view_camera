package com.example.openrearviewcamera

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log

class BootReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == Intent.ACTION_BOOT_COMPLETED) {
            val serviceIntent = Intent(context, GearDetectionService::class.java)
            try {
                context.startForegroundService(serviceIntent)
            } catch (e: IllegalStateException) {
                // ForegroundServiceStartNotAllowedException (a subclass) is thrown when the system
                // denies a background FGS start, e.g. after a force-stop. Don't crash the process,
                // which would also take down a RearViewActivity starting at the same time.
                Log.e(TAG, "Could not start GearDetectionService", e)
            }
        }
    }

    private companion object {
        const val TAG = "RearViewBoot"
    }
}
