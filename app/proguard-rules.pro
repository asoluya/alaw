-keepattributes Signature,InnerClasses,EnclosingMethod
-keep class org.jaudiotagger.** { *; }
-keep class ai.onnxruntime.** { *; }
-keep class com.sonara.app.rear.RearScreenShellService { *; }
-keep class com.sonara.app.audio.usb.UsbAudioStream { *; }

# Desktop AWT/ImageIO/Swing references inside jaudiotagger unused on Android
-dontwarn java.awt.Graphics2D
-dontwarn java.awt.Image
-dontwarn java.awt.geom.AffineTransform
-dontwarn java.awt.image.BufferedImage
-dontwarn java.awt.image.ImageObserver
-dontwarn java.awt.image.RenderedImage
-dontwarn javax.imageio.ImageIO
-dontwarn javax.imageio.ImageWriter
-dontwarn javax.imageio.stream.ImageInputStream
-dontwarn javax.imageio.stream.ImageOutputStream
-dontwarn javax.swing.filechooser.FileFilter
-dontwarn sun.security.action.GetPropertyAction

# =====================================================================
# r53 瘦身轮（release + R8）新增规则。盘点依据见 R53SLIM.md：
# 全树 grep Class.forName / getDeclared* / @Keep / Gson / Moshi / Room /
# @Serializable / Parcelable / Serializable / JavascriptInterface。
# app 自身反射面极小：org.json 是直调、kotlinx.serialization 零使用、
# 无 Gson/Moshi/Room、无 Parcelable/Serializable、无 WebView JS 接口。
# 真正的雷区只有「按名字绑定的 JNI」与「按类名反射实例化」两处，如下。
# =====================================================================

# --- JNI 安全网（与默认 proguard-android-optimize.txt 同款，显式重述防默认文件变更）---
# 任何带 native 方法的类，其方法名不得混淆；类名本身由下面两条点名规则锁死。
-keepclasseswithmembernames class * {
    native <methods>;
}

# --- 酷狗 Rust 服务 JNI 桥（本轮最关键，原规则缺失）---
# 出处：app/src/main/java/com/sonara/app/data/KugouServer.kt 的
# internal object KugouServerBridge（external fun nativeStart/nativeStop/
# nativeIsRunning/nativePort），由 app/src/main/cpp/kugou-bridge.cpp 以
# 符号名 Java_com_sonara_app_data_KugouServerBridge_native* 按名绑定，
# 无 RegisterNatives。类名或方法名被混淆/裁剪后 native 调用直接
# UnsatisfiedLinkError，且 KugouServer 的 runCatching 会把它吞成
# 「酷狗源不可用」静默失效——不会崩、只会没源，必须整类全保。
# 桥的另一侧（libkugou_server.so）走 dlsym 的 C ABI
# （start_server/stop_server/is_server_running/get_server_port），
# 不回调 Java，无额外规则需求；.so 内部的 md3 JNI 导出符号与本 app 无关。
-keep class com.sonara.app.data.KugouServerBridge { *; }

# --- USB 音频 JNI（上方旧规则保留，本条为出处说明）---
# com.sonara.app.audio.usb.UsbAudioStream 的整类 keep 已在文件上方存在：
# usb-audio-output.cpp 同样以 Java_com_sonara_app_audio_usb_UsbAudioStream_*
# 按名绑定 11 个 native 方法。注：当前源码树里已无该 Kotlin 类
# （C++ 符号处于已导出但无 Kotlin 调用方状态），规则保留作防御，零成本。

# --- WorkManager Worker 按类名反射实例化 ---
# 出处：com.sonara.app.download.MusicDownloadWorker : CoroutineWorker
# （download/MusicDownloads.kt:109）。WorkManager 把 worker 的类名写进
# 自身数据库并在执行时按名反射构造；类名被混淆后，debug 版已入队/已落库
# 的下载任务在升级到 release 版后会按旧名找不到类而失败。androidx.work 的
# consumer rules 只保构造签名、不保类名，故在此点名全保类名。
-keep class com.sonara.app.download.MusicDownloadWorker { *; }

# --- Media3 的 FFmpeg 扩展解码器（反射加载 + 自带 JNI）---
# 出处：playback/PlaybackService.kt 的 DefaultRenderersFactory 设置了
# EXTENSION_RENDERER_MODE_PREFER，Media3 按类名字符串反射加载 jellyfin 的
# FFmpeg 音频渲染器/解码器；该库的解码器类又以按名 JNI 绑定
# libffmpegJNI.so（APK 内 1.39 MB）。类名混淆会让 FFmpeg-first 静默退回
# 内置解码（部分格式直接播不了），整包点名全保。
# Media3 本体（exoplayer/session）与 Miuix/Compose/Coil/WorkManager 等库
# 的内部反射面由各自 AAR 的 consumer rules 负责，app 层不重复加规则；
# 清单里声明的组件（AlawApplication / MainActivity / PlaybackService /
# DownloadCompletedReceiver）由 aapt 生成规则保名，无需手写。
-keep class org.jellyfin.media3.ffmpeg.decoder.** { *; }
