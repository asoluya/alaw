package com.sonara.app.data

import android.content.Context
import android.util.Log
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * r54 probe: decision log for the player artist-tap navigation issue.
 * Mirrors every line to logcat (tag AlawNav) and appends it to
 * alaw-nav.log in the app's external files dir, so the file can be
 * sent straight from a file manager. Remove once the fix is verified.
 */
object NavLog {
    @Volatile
    private var file: File? = null
    private val fmt = SimpleDateFormat("HH:mm:ss.SSS", Locale.US)

    fun attach(context: Context) {
        runCatching {
            val dir = context.getExternalFilesDir(null) ?: context.filesDir
            file = File(dir, "alaw-nav.log")
        }
    }

    fun log(where: String, message: String) {
        val line = "${fmt.format(Date())} [$where] $message"
        Log.d("AlawNav", line)
        runCatching { file?.appendText(line + "\n") }
    }
}
