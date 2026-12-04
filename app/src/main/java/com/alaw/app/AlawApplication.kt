package com.alaw.app

import android.app.Application
import android.content.Context
import com.alaw.app.data.*
import coil3.ImageLoader
import coil3.SingletonImageLoader
import coil3.disk.DiskCache
import coil3.memory.MemoryCache
import coil3.network.okhttp.OkHttpNetworkFetcherFactory
import okio.Path.Companion.toOkioPath

class AlawApplication : Application(), SingletonImageLoader.Factory {
    lateinit var nowPlaying: com.alaw.app.playback.NowPlayingSettings; private set
    lateinit var alawMix: com.alaw.app.alawmix.AlawMixSettings; private set
    lateinit var settings: AlawSettings; private set
    internal lateinit var navigationMaterial: com.alaw.app.ui.navigation.NavigationMaterialStore; private set
    lateinit var history: LibraryHistory; private set
    lateinit var kugou: KugouApi; private set
    override fun onCreate() {
        super.onCreate()
        com.alaw.app.data.NavLog.attach(this)
        settings = AlawSettings(this)
        navigationMaterial = com.alaw.app.ui.navigation.NavigationMaterialStore(this)
        nowPlaying = com.alaw.app.playback.NowPlayingSettings(this)
        alawMix = com.alaw.app.alawmix.AlawMixSettings(this)
        history = LibraryHistory(this)
        kugou = KugouApi(this)
        com.alaw.app.download.MusicDownloads.resume(this)
    }
    override fun newImageLoader(context: Context): ImageLoader = ImageLoader.Builder(context)
        .components {
            add(CloudImageResizeInterceptor())
            add(OkHttpNetworkFetcherFactory(callFactory = { CloudHttpClient.media }))
            add(LocalAudioArtworkFetcher.Factory(context))
        }
        .memoryCache { MemoryCache.Builder().maxSizePercent(context, .15).build() }
        .diskCache { DiskCache.Builder().directory(cacheDir.resolve("artwork").toOkioPath()).maxSizeBytes(256L * 1024 * 1024).build() }
        .build()
    fun kugouAudioCacheScope(): String {
        val id = kugou.userId().trim()
        return if (id.isNotEmpty() && id != "0") "k$id" else "guest"
    }
}
