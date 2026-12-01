package com.jfrox.security.mobile

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { JfroxApp() }
    }
}

@Composable
fun JfroxApp() {
    MaterialTheme(colorScheme = darkColorScheme(primary = Color(0xFF69DC96))) {
        Surface(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier.fillMaxSize().padding(24.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("JFROX", style = MaterialTheme.typography.headlineLarge,
                    color = MaterialTheme.colorScheme.primary)
                Spacer(Modifier.height(12.dp))
                Text("Security companion", style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(24.dp))
                Text("Not connected to an installation")
                Text("Authentication and pairing are not implemented yet.",
                    style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}
