package com.example.bluelinkchat.domain.chat
typealias BluetoothDeviceDomain = BluetoothDevice
typealias BluetoothMessageDomain = BluetoothMessage

data class BluetoothDevice(
    val name: String?,
    val address: String
)

data class BluetoothMessage(
    val message: String,
    val senderName: String,
    val isFromLocalUser: Boolean
)
