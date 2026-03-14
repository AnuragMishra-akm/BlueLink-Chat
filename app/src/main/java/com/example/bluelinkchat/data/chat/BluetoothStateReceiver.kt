package com.example.bluelinkchat.data.chat

import android.bluetooth.BluetoothDevice
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.Build

class BluetoothStateReceiver(
    private val onStateChanged: (isConnected : Boolean, BluetoothDevice) -> Unit
): BroadcastReceiver() {
    override fun onReceive(p0: Context?, p1: Intent?) {
        val device = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            p1?.getParcelableExtra(
                BluetoothDevice.EXTRA_DEVICE,
                BluetoothDevice::class.java
            )
        } else {
            p1?.getParcelableExtra(BluetoothDevice.EXTRA_NAME)
        }
        when(p1?.action){
            BluetoothDevice.ACTION_ACL_CONNECTED -> {
                onStateChanged(true, device?: return)
            }

            BluetoothDevice.ACTION_ACL_DISCONNECTED->{
                onStateChanged(false, device?: return)
            }
        }
    }
}