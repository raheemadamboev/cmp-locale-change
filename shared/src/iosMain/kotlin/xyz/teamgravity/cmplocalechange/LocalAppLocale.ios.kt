package xyz.teamgravity.cmplocalechange

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ProvidableCompositionLocal
import androidx.compose.runtime.ProvidedValue
import androidx.compose.runtime.staticCompositionLocalOf
import platform.Foundation.NSUserDefaults

actual object LocalAppLocale {
    private val defaultLocale: String = getDefaultLocale()

    private val LocalAppLocale: ProvidableCompositionLocal<String> = staticCompositionLocalOf { defaultLocale }

    actual val current: String
        @Composable
        get() = LocalAppLocale.current

    @Composable
    actual infix fun provides(value: String?): ProvidedValue<*> {
        val newLocale = value ?: defaultLocale

        if (value == null) {
            NSUserDefaults.standardUserDefaults.removeObjectForKey("AppleLanguages")
        } else {
            NSUserDefaults.standardUserDefaults.setObject(
                value = listOf(newLocale),
                forKey = "AppleLanguages"
            )
        }

        return LocalAppLocale provides newLocale
    }
}