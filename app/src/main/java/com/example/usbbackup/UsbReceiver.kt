package com.example.usbbackup

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log

class UsbReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val action = intent.action
        Log.d("USB_DEBUG", "USB RECEIVER FIRED! Action: $action")
        
        // Log this to the simulator console
        UsbState.addLog("SYSTEM: Receiver fired! Action = $action")

        if (action == "android.hardware.usb.action.USB_DEVICE_ATTACHED") {
            UsbState.addLog("HARDWARE: USB Device physically attached.")
        } else if (action == Intent.ACTION_MEDIA_MOUNTED) {
            UsbState.addLog("STORAGE: USB Storage mounted.")
        } else if (action == Intent.ACTION_MEDIA_UNMOUNTED) {
            UsbState.addLog("STORAGE: USB Storage unmounted.")
        }
    }
}