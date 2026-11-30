// 同 icon.extended 的兼容层（见 MiuixIconsExtendedCompat.kt 的说明）：
// rc02 时代 icon.basic 包里本应用只引用 ArrowRight 与 Check（原写作
// MiuixIcons.Basic.<名>，rc03 起 MiuixIcons 已无 Basic 子对象，调用点已改 MiuixIcons.<名>）。
// 这里在原包名下补同名扩展属性。改名按库内自身迁移对齐：rc03 的 miuix-ui 里
// 原用 Basic.ArrowRight 的组件（BreadcrumbBar、Dropdown、MorphHeaderRow）一律改用
// Symbol.Next；原用 Basic.Check 的 Dropdown 勾选标记改用 Symbol.Ok。
package top.yukonga.miuix.kmp.icon.basic

import androidx.compose.ui.graphics.vector.ImageVector
import top.yukonga.miuix.kmp.icon.MiuixIcons
import top.yukonga.miuix.kmp.icon.symbol.Next
import top.yukonga.miuix.kmp.icon.symbol.Ok
import top.yukonga.miuix.kmp.symbol.VariableSymbol
import top.yukonga.miuix.kmp.symbol.toImageVector

private val symbolVectorCache = HashMap<String, ImageVector>()

private fun symbolVector(symbol: VariableSymbol): ImageVector =
    synchronized(symbolVectorCache) {
        symbolVectorCache.getOrPut(symbol.name) { symbol.toImageVector() }
    }

val MiuixIcons.ArrowRight: ImageVector get() = symbolVector(MiuixIcons.Symbol.Next)

val MiuixIcons.Check: ImageVector get() = symbolVector(MiuixIcons.Symbol.Ok)
