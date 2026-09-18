package com.nick.migrainecalendar.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val MigraeneColorScheme = darkColorScheme(
    primary = androidx.compose.ui.graphics.Color(0xFF5A7896),
    secondary = androidx.compose.ui.graphics.Color(0xFF8AA0B5),
    error = androidx.compose.ui.graphics.Color(0xFFD32F2F),
)

@Composable
fun MigraeneKalenderTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = MigraeneColorScheme,
        content = content,
    )
}
