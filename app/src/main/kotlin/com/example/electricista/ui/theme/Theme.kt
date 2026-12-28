package com.example.electricista.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.wrapContentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.electricista.R

private val DarkColorScheme = dynamicDarkColorScheme()
private val LightColorScheme = dynamicLightColorScheme()

@Composable
fun AppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    CompositionLocalProvider(
        content = content
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = MaterialTheme.typography,
            shapes = MaterialTheme.shapes
        ) {
            content()
        }
    }
}

@Composable
fun AppScaffoldContent(content: @Composable () -> Unit) {
    content()
}

@ReadOnlyComposable
@Composable
fun DefaultScreenPadding(): Modifier =
    Modifier.padding(16.dp)

@Composable
fun CenterContent(content: @Composable () -> Unit) {
    content()
}
