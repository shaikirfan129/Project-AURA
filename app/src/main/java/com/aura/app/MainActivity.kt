package com.aura.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.aura.app.navigation.AuraNavHost
import com.aura.app.ui.theme.AuraTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val appContainer = (application as AuraApplication).appContainer

        setContent {
            AuraTheme {
                AuraNavHost(appContainer = appContainer)
            }
        }
    }
}
