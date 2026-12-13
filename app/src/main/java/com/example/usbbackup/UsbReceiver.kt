package com.example.usbbackup

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log

class UsbReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val action = intent.action
        Log.d("USB_DEBUG", "Receiver fired! Action: $action")

        // Detect if USB was plugged in or removed
        if (action == "android.hardware.usb.action.USB_DEVICE_ATTACHED" || 
            action == Intent.ACTION_MEDIA_MOUNTED) {
            
            UsbState.isUsbConnected.value = true
            UsbState.addLog("EVENT: USB Drive Detected!")
            UsbState.addLog("STATUS: Ready to backup.")
            
        } else if (action == Intent.ACTION_MEDIA_UNMOUNTED || 
                   action == "android.hardware.usb.action.USB_DEVICE_DETACHED") {
            
            UsbState.isUsbConnected.value = false
            UsbState.addLog("EVENT: USB Disconnected.")
            UsbState.addLog("STATUS: Idling...")
        }
    }
}