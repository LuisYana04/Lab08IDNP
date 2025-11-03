package com.example.twoscreens.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.twoscreens.data.ThemePreferenceManager
import com.example.twoscreens.ui.theme.AppTheme
import kotlinx.coroutines.launch

class SettingsActivity : ComponentActivity() {

    private lateinit var themeManager: ThemePreferenceManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        themeManager = ThemePreferenceManager(applicationContext)

        setContent {
            // Observa la preferencia guardada
            val isDark by themeManager.isDarkMode.collectAsState(initial = false)
            val scope = rememberCoroutineScope()

            // 🔹 Usa el mismo AppTheme que MainActivity
            AppTheme(useDarkTheme = isDark) {
                Surface(modifier = Modifier.fillMaxSize()) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = "Configuración del Tema",
                            style = MaterialTheme.typography.headlineSmall
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("Modo oscuro")
                            Spacer(modifier = Modifier.width(12.dp))
                            Switch(
                                checked = isDark,
                                onCheckedChange = { enabled ->
                                    // Guarda la nueva preferencia
                                    scope.launch {
                                        themeManager.setDarkMode(enabled)
                                    }
                                }
                            )
                        }
                        Spacer(modifier = Modifier.height(24.dp))
                        Button(onClick = { finish() }) {
                            Text("Volver")
                        }
                    }
                }
            }
        }
    }
}
