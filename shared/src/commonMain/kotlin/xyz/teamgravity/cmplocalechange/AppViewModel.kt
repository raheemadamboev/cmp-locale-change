package xyz.teamgravity.cmplocalechange

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.WhileSubscribed
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.seconds

class AppViewModel(
    private val store: DataStore<Preferences>
) : ViewModel() {

    private val languageCodeKey: Preferences.Key<String> = stringPreferencesKey("language_code")

    val languageCode: StateFlow<String?> = store
        .data
        .map { it[languageCodeKey] }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5.seconds),
            initialValue = getDefaultLocale()
        )

    ///////////////////////////////////////////////////////////////////////////
    // API
    ///////////////////////////////////////////////////////////////////////////

    fun onSwitchLanguage(languageCode: String) {
        viewModelScope.launch {
            store.edit { it[languageCodeKey] = languageCode }
        }
    }
}