package com.aura.app.di

/**
 * App-level dependency boundary.
 *
 * Feature UI receives this contract rather than constructing concrete services.
 * Future modules can extend the composition root without coupling screens to
 * implementation packages.
 */
interface AppContainer {
    val appName: String
}
