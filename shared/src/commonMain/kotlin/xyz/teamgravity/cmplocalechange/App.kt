package xyz.teamgravity.cmplocalechange

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import cmplocalechange.shared.generated.resources.Res
import cmplocalechange.shared.generated.resources.english
import cmplocalechange.shared.generated.resources.hello_world
import cmplocalechange.shared.generated.resources.select_language
import cmplocalechange.shared.generated.resources.uzbek
import org.jetbrains.compose.resources.stringResource

@Composable
@Preview
fun App() {
    MaterialTheme {
        val store = rememberDataStore()
        val viewmodel = viewModel { AppViewModel(store) }
        val languageCode by viewmodel.languageCode.collectAsStateWithLifecycle()
        var dropDownExpanded by remember { mutableStateOf(false) }

        CompositionLocalProvider(LocalAppLocale provides languageCode) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(
                    space = 16.dp,
                    alignment = Alignment.CenterVertically
                ),
                modifier = Modifier
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.primaryContainer)
                    .fillMaxSize()
            ) {
                Text(
                    text = stringResource(Res.string.hello_world)
                )
                Box {
                    TextButton(
                        onClick = {
                            dropDownExpanded = !dropDownExpanded
                        }
                    ) {
                        Text(
                            text = stringResource(Res.string.select_language)
                        )
                    }
                    DropdownMenu(
                        expanded = dropDownExpanded,
                        onDismissRequest = {
                            dropDownExpanded = false
                        }
                    ) {
                        DropdownMenuItem(
                            text = {
                                Text(
                                    text = stringResource(Res.string.english)
                                )
                            },
                            onClick = {
                                viewmodel.onSwitchLanguage("en")
                                dropDownExpanded = false
                            }
                        )
                        DropdownMenuItem(
                            text = {
                                Text(
                                    text = stringResource(Res.string.uzbek)
                                )
                            },
                            onClick = {
                                viewmodel.onSwitchLanguage("uz")
                                dropDownExpanded = false
                            }
                        )
                    }
                }
            }
        }
    }
}