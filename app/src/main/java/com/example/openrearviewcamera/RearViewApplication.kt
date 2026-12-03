package com.example.openrearviewcamera

import android.app.Application
import androidx.camera.camera2.Camera2Config
import androidx.camera.core.CameraSelector
import androidx.camera.core.CameraXConfig
import androidx.camera.core.ExperimentalLensFacing
import androidx.camera.lifecycle.ProcessCameraProvider

class RearViewApplication : Application(), CameraXConfig.Provider {

    override fun onCreate() {
        super.onCreate()
        // Warm up CameraX as soon as the process starts (BOOT_COMPLETED -> GearDetectionService),
        // so the provider is ready by the time RearViewActivity needs it.
        ProcessCameraProvider.getInstance(this)
    }

    /**
     * Restrict CameraX to the external USB camera.
     *
     * Without the limiter, CameraX's CameraValidator expects a front camera (the device declares
     * android.hardware.camera.front) and retries its initialization for ~6 s before giving up,
     * which delays the first preview frame. With an EXTERNAL lens-facing limiter the validator
     * skips the front/back check, and the CSI camera reserved for the Hailo pipeline is never
     * enumerated or touched by this app.
     */
    @OptIn(ExperimentalLensFacing::class)
    override fun getCameraXConfig(): CameraXConfig =
        CameraXConfig.Builder.fromConfig(Camera2Config.defaultConfig())
            .setAvailableCamerasLimiter(
                CameraSelector.Builder()
                    .requireLensFacing(CameraSelector.LENS_FACING_EXTERNAL)
                    .build()
            )
            .build()
}
