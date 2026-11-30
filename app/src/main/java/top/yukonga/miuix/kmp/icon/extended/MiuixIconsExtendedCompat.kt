// Miuix 0.9.5-rc03 起旧 `miuix-icons` 模块被移除，图标改由 `miuix-icons-symbol` 的
// 可变符号图标（MiuixIcons.Symbol.*，类型 VariableSymbol）提供。rc02 时代本应用按
// `MiuixIcons.Regular.<名>` 引用图标、从 icon.extended 包导入同名扩展属性；rc03 的
// MiuixIcons 已无 Regular 子对象，这里在原包名下补一层同名扩展属性（接收者改为
// MiuixIcons 本体），把符号图标按默认字重转成 ImageVector 并缓存，使既有导入零改动，
// 调用点仅去掉 `.Regular` 一段。个别旧名在符号库里改了名，按库内自身用法/1 号字形对齐：
// Close -> Close1（库内 Snackbar/搜索浮层等关闭按钮均用 Close1）、Sort -> Sort1
// （库文档示例的排序菜单用 Sort1）、Album -> Album1、Music -> Music1、Remove -> Remove1。
package top.yukonga.miuix.kmp.icon.extended

import androidx.compose.ui.graphics.vector.ImageVector
import top.yukonga.miuix.kmp.icon.MiuixIcons
import top.yukonga.miuix.kmp.icon.symbol.Add
import top.yukonga.miuix.kmp.icon.symbol.AddCircle
import top.yukonga.miuix.kmp.icon.symbol.AddFolder
import top.yukonga.miuix.kmp.icon.symbol.Album1
import top.yukonga.miuix.kmp.icon.symbol.AppRecording
import top.yukonga.miuix.kmp.icon.symbol.ChevronBackward
import top.yukonga.miuix.kmp.icon.symbol.ChevronForward
import top.yukonga.miuix.kmp.icon.symbol.Close1
import top.yukonga.miuix.kmp.icon.symbol.CloudFill
import top.yukonga.miuix.kmp.icon.symbol.ContactsCircle
import top.yukonga.miuix.kmp.icon.symbol.ConvertFile
import top.yukonga.miuix.kmp.icon.symbol.Copy
import top.yukonga.miuix.kmp.icon.symbol.Delete
import top.yukonga.miuix.kmp.icon.symbol.Download
import top.yukonga.miuix.kmp.icon.symbol.Favorites
import top.yukonga.miuix.kmp.icon.symbol.FavoritesFill
import top.yukonga.miuix.kmp.icon.symbol.File
import top.yukonga.miuix.kmp.icon.symbol.Folder
import top.yukonga.miuix.kmp.icon.symbol.Hide
import top.yukonga.miuix.kmp.icon.symbol.Info
import top.yukonga.miuix.kmp.icon.symbol.Layers
import top.yukonga.miuix.kmp.icon.symbol.More
import top.yukonga.miuix.kmp.icon.symbol.Music1
import top.yukonga.miuix.kmp.icon.symbol.Playlist
import top.yukonga.miuix.kmp.icon.symbol.Recent
import top.yukonga.miuix.kmp.icon.symbol.Refresh
import top.yukonga.miuix.kmp.icon.symbol.Remove1
import top.yukonga.miuix.kmp.icon.symbol.Search
import top.yukonga.miuix.kmp.icon.symbol.SearchDevice
import top.yukonga.miuix.kmp.icon.symbol.SelectAll
import top.yukonga.miuix.kmp.icon.symbol.Settings
import top.yukonga.miuix.kmp.icon.symbol.Sort1
import top.yukonga.miuix.kmp.icon.symbol.Timer
import top.yukonga.miuix.kmp.icon.symbol.UploadCloud
import top.yukonga.miuix.kmp.symbol.VariableSymbol
import top.yukonga.miuix.kmp.symbol.toImageVector

private val symbolVectorCache = HashMap<String, ImageVector>()

private fun symbolVector(symbol: VariableSymbol): ImageVector =
    synchronized(symbolVectorCache) {
        symbolVectorCache.getOrPut(symbol.name) { symbol.toImageVector() }
    }

val MiuixIcons.Add: ImageVector get() = symbolVector(MiuixIcons.Symbol.Add)

val MiuixIcons.AddCircle: ImageVector get() = symbolVector(MiuixIcons.Symbol.AddCircle)

val MiuixIcons.AddFolder: ImageVector get() = symbolVector(MiuixIcons.Symbol.AddFolder)

val MiuixIcons.Album: ImageVector get() = symbolVector(MiuixIcons.Symbol.Album1)

val MiuixIcons.AppRecording: ImageVector get() = symbolVector(MiuixIcons.Symbol.AppRecording)

val MiuixIcons.ChevronBackward: ImageVector get() = symbolVector(MiuixIcons.Symbol.ChevronBackward)

val MiuixIcons.ChevronForward: ImageVector get() = symbolVector(MiuixIcons.Symbol.ChevronForward)

val MiuixIcons.Close: ImageVector get() = symbolVector(MiuixIcons.Symbol.Close1)

val MiuixIcons.CloudFill: ImageVector get() = symbolVector(MiuixIcons.Symbol.CloudFill)

val MiuixIcons.ContactsCircle: ImageVector get() = symbolVector(MiuixIcons.Symbol.ContactsCircle)

val MiuixIcons.ConvertFile: ImageVector get() = symbolVector(MiuixIcons.Symbol.ConvertFile)

val MiuixIcons.Copy: ImageVector get() = symbolVector(MiuixIcons.Symbol.Copy)

val MiuixIcons.Delete: ImageVector get() = symbolVector(MiuixIcons.Symbol.Delete)

val MiuixIcons.Download: ImageVector get() = symbolVector(MiuixIcons.Symbol.Download)

val MiuixIcons.Favorites: ImageVector get() = symbolVector(MiuixIcons.Symbol.Favorites)

val MiuixIcons.FavoritesFill: ImageVector get() = symbolVector(MiuixIcons.Symbol.FavoritesFill)

val MiuixIcons.File: ImageVector get() = symbolVector(MiuixIcons.Symbol.File)

val MiuixIcons.Folder: ImageVector get() = symbolVector(MiuixIcons.Symbol.Folder)

val MiuixIcons.Hide: ImageVector get() = symbolVector(MiuixIcons.Symbol.Hide)

val MiuixIcons.Info: ImageVector get() = symbolVector(MiuixIcons.Symbol.Info)

val MiuixIcons.Layers: ImageVector get() = symbolVector(MiuixIcons.Symbol.Layers)

val MiuixIcons.More: ImageVector get() = symbolVector(MiuixIcons.Symbol.More)

val MiuixIcons.Music: ImageVector get() = symbolVector(MiuixIcons.Symbol.Music1)

val MiuixIcons.Playlist: ImageVector get() = symbolVector(MiuixIcons.Symbol.Playlist)

val MiuixIcons.Recent: ImageVector get() = symbolVector(MiuixIcons.Symbol.Recent)

val MiuixIcons.Refresh: ImageVector get() = symbolVector(MiuixIcons.Symbol.Refresh)

val MiuixIcons.Remove: ImageVector get() = symbolVector(MiuixIcons.Symbol.Remove1)

val MiuixIcons.Search: ImageVector get() = symbolVector(MiuixIcons.Symbol.Search)

val MiuixIcons.SearchDevice: ImageVector get() = symbolVector(MiuixIcons.Symbol.SearchDevice)

val MiuixIcons.SelectAll: ImageVector get() = symbolVector(MiuixIcons.Symbol.SelectAll)

val MiuixIcons.Settings: ImageVector get() = symbolVector(MiuixIcons.Symbol.Settings)

val MiuixIcons.Sort: ImageVector get() = symbolVector(MiuixIcons.Symbol.Sort1)

val MiuixIcons.Timer: ImageVector get() = symbolVector(MiuixIcons.Symbol.Timer)

val MiuixIcons.UploadCloud: ImageVector get() = symbolVector(MiuixIcons.Symbol.UploadCloud)
