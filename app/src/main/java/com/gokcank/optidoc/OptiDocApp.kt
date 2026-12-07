package com.gokcank.optidoc

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

/**
 * Uygulamanın giriş noktası.
 * @HiltAndroidApp, Hilt'in bağımlılık enjeksiyon grafiğini başlatır.
 */
@HiltAndroidApp
class OptiDocApp : Application()
