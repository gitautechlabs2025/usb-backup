package com.example.usbbackup

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log
import android.widget.Toast

class UsbReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val action = intent.action
        Log.d("USB_DEBUG", "Receiver fired! Action: $action")

        // Android 14+ sometimes uses this specific action for USB storage
        if (action == "android.hardware.usb.action.USB_DEVICE_ATTACHED" || 
            action == Intent.ACTION_MEDIA_MOUNTED) {
            
            Log.d("USB_DEBUG", "USB Drive Detected successfully!")
            Toast.makeText(context, "USB Drive Connected!", Toast.LENGTH_LONG).show()
        }
    }
}
