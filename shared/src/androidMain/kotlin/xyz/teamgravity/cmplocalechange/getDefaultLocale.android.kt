package xyz.teamgravity.cmplocalechange

import java.util.Locale

actual fun getDefaultLocale(): String {
    return Locale.getDefault().toString()
}