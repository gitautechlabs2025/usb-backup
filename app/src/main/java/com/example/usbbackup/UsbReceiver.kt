package com.example.usbbackup

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log
import android.widget.Toast

class UsbReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val action = intent.action
        Log.d("USB_DEBUG", "Action received: $action")

        if (action == "android.hardware.usb.action.USB_DEVICE_ATTACHED" || 
            action == Intent.ACTION_MEDIA_MOUNTED) {
            
            Toast.makeText(context, "USB Drive Connected! Ready to backup.", Toast.LENGTH_LONG).show()
            
            // TODO: In the next step, we will start the background service here
        }
    }
}
