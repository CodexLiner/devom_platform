package com.devom.utils

import android.Manifest
import android.annotation.SuppressLint
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.pm.PackageManager
import android.media.MediaMetadataRetriever
import android.os.Build
import android.provider.ContactsContract
import androidx.annotation.RequiresApi
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.core.content.ContextCompat
import com.devom.utils.share.UtilsApp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import wseemann.media.FFmpegMediaMetadataRetriever
import android.net.Uri
import androidx.compose.runtime.*
import androidx.compose.ui.viewinterop.AndroidView
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.PlayerView
import androidx.compose.runtime.DisposableEffect
import androidx.compose.ui.platform.LocalContext
import androidx.core.net.toUri

actual fun getContacts(): List<Contact> {
    return UtilsApp.applicationContext.getContactList()
}


@SuppressLint("Recycle", "Range")
private fun Context.getContactList(): List<Contact> {
    val contacts = mutableListOf<Contact>()

    if (ContextCompat.checkSelfPermission(
            this, Manifest.permission.READ_CONTACTS
        ) == PackageManager.PERMISSION_GRANTED
    ) {

        val contentResolver = contentResolver

        val projection = arrayOf(
            ContactsContract.CommonDataKinds.Phone.CONTACT_ID,
            ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME,
            ContactsContract.CommonDataKinds.Phone.NUMBER
        )

        val cursor = contentResolver.query(
            ContactsContract.CommonDataKinds.Phone.CONTENT_URI,
            projection,
            null,
            null,
            "${ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME} ASC"
        )

        val contactMap = mutableMapOf<Long, Contact>()

        cursor?.use {
            while (it.moveToNext()) {
                val id = it.getLong(it.getColumnIndex(ContactsContract.CommonDataKinds.Phone.CONTACT_ID))
                val name = it.getString(it.getColumnIndex(ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME))
                var phone = it.getString(it.getColumnIndex(ContactsContract.CommonDataKinds.Phone.NUMBER)) ?: ""

                phone = phone.trim().replace("\\s+".toRegex(), "")
                if (phone.startsWith("+") && phone.length > 10) {
                    phone = phone.substring(phone.length - 10)
                }

                if (contactMap[id] == null) {
                    contactMap[id] = Contact(name, phone)
                }
            }
        }

        contacts.addAll(contactMap.values)
    } else Application.showToast("Please Allow Contact Permission")

    return contacts
}

@RequiresApi(Build.VERSION_CODES.M)
actual fun toClipBoard(text: String) {
    val clipboard = UtilsApp.applicationContext.getSystemService(ClipboardManager::class.java)
    val cl = ClipData.newPlainText(text , text)
    clipboard.setPrimaryClip(cl)
}


suspend actual fun String?.getThumbnail(): ImageBitmap? = withContext(Dispatchers.IO) {
    try {
        val retriever = FFmpegMediaMetadataRetriever()
        retriever.setDataSource(this@getThumbnail)
        val bitmap = retriever.getFrameAtTime(800_000)
        retriever.release()
        bitmap?.asImageBitmap()
    } catch (e: Exception) {
        e.printStackTrace()
        null
    }
}


@Composable
actual fun String?.StreamVideo() {
    val context = LocalContext.current

    if (this.isNullOrBlank()) return

    val videoUrl = this

    val exoPlayer = remember {
        ExoPlayer.Builder(context).build().apply {
            val mediaItem = MediaItem.fromUri(videoUrl.toUri())
            setMediaItem(mediaItem)
            prepare()
            playWhenReady = true
        }
    }

    DisposableEffect(Unit) {
        onDispose {
            exoPlayer.release()
        }
    }

    AndroidView(
        factory = {
            PlayerView(it).apply {
                player = exoPlayer
                useController = true
            }
        },
        update = {
            it.player = exoPlayer
        }
    )
}