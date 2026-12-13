package com.example.usbbackup

import kotlinx.coroutines.flow.MutableStateFlow

// This object holds the app's data and lets the UI listen to changes
object UsbState {
    // Is a USB currently plugged in?
    val isUsbConnected = MutableStateFlow(false)
    
    // Storage details (Mock data for now)
    val internalStorage = "64 GB"
    val usbStorage = "128 GB"
    
    // A list of messages for our simulator console
    val consoleLogs = MutableStateFlow<List<String>>(listOf("System Booted.", "Waiting for USB..."))
    
    fun addLog(message: String) {
        val currentLogs = consoleLogs.value.toMutableList()
        currentLogs.add(message)
        consoleLogs.value = currentLogs
    }
}