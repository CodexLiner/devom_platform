package com.devom.utils

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.ImageBitmap

data class Contact(val name: String, val phoneNumber: String)
expect fun getContacts(): List<Contact>
expect fun toClipBoard(text: String)
expect suspend fun String?.getThumbnail(): ImageBitmap?

@Composable
expect fun String?.StreamVideo()

fun String.maskPhoneNumber(): String {
    if (this.length < 6) return this // Not enough characters to mask
    val start = this.take(3)
    val end = this.takeLast(2)
    val masked = "*".repeat(this.length - 5)
    return "$start$masked$end"
}