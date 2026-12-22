package com.aura.app

import android.app.Application
import com.aura.app.di.AppContainer
import com.aura.app.di.DefaultAppContainer

class AuraApplication : Application() {
    val appContainer: AppContainer by lazy {
        DefaultAppContainer()
    }
}
