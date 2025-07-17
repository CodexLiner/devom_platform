package com.devom.utils

import android.content.Context
import android.net.Uri
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.PlayerView
import androidx.core.net.toUri

class AndroidVideoPlayer(private val context: Context) : Player {
    private val exoPlayer = ExoPlayer.Builder(context).build()

    fun attachToPlayerView(playerView: PlayerView) {
        playerView.player = exoPlayer
    }


    override fun play(url: String) {
        val mediaItem = MediaItem.fromUri(url.toUri())
        exoPlayer.setMediaItem(mediaItem)
        exoPlayer.prepare()
        exoPlayer.play()
    }

    override fun stop() {
        exoPlayer.stop()
    }
}
