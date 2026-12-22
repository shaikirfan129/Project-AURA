package com.aura.app.di

import org.junit.Assert.assertEquals
import org.junit.Test

class DefaultAppContainerTest {
    @Test
    fun exposesAURAApplicationName() {
        assertEquals("AURA", DefaultAppContainer().appName)
    }
}
