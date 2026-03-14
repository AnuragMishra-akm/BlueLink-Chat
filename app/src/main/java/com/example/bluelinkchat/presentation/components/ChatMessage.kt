package com.example.bluelinkchat.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.bluelinkchat.domain.chat.BluetoothMessage
import com.example.bluelinkchat.ui.theme.Neeli
import com.example.bluelinkchat.ui.theme.Pinky

@Composable
fun ChatMessage(
    message: BluetoothMessage,
    modifier: Modifier = Modifier
){
    Column(
        modifier = modifier
            .clip(
                RoundedCornerShape(
                    topStart = if (message.isFromLocalUser) 15.dp else 0.dp,
                    topEnd = 15.dp,
                    bottomStart = 15.dp,
                    bottomEnd = if (message.isFromLocalUser) 0.dp else 15.dp
                )
            )
            .background(
                if (message.isFromLocalUser) Neeli else Pinky
            )
            .padding(16.dp)
    ) {
        Text(
            text = message.senderName,
            fontSize = 12.sp,
            color = Color.White
        )
        Text(
            text = message.message,
            color = Color.White,
            modifier = Modifier.widthIn(max= 450.dp).padding(top = 8.dp)
        )
    }
}

// adding preview
@Preview
@Composable
fun ChatMessagePreview(){
    ChatMessage(
        message = BluetoothMessage(
            message = "Hello World!",
            senderName = "Pixel 6, " + System.currentTimeMillis(),
            isFromLocalUser = false
        ),
        modifier = Modifier
    )
}