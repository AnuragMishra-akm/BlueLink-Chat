package com.example.bluelinkchat.data.chat

import com.example.bluelinkchat.domain.chat.BluetoothMessage

// 1. two fun
// 1. take BluetoothMessage Object and convert it to byte array
//2. take string from byte array and convert it back to bluetooth message object

fun String.toBluetoothMessage(isFromLocalUser: Boolean): BluetoothMessage {
    val name = substringBeforeLast("#")
    val message = substringAfter("#")
    return BluetoothMessage(
        message = message,
        senderName = name,
        isFromLocalUser = isFromLocalUser
    )
}

fun BluetoothMessage.toByteArray(): ByteArray {
    return "$senderName#$message".encodeToByteArray()
}