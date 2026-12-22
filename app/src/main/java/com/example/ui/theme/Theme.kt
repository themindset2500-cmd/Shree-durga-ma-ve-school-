package com.example.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat

private val DarkColorScheme = darkColorScheme(
    primary = NightGold,
    onPrimary = CollegiateNavyDeep,
    primaryContainer = NightNavyContainer,
    onPrimaryContainer = SoftIvory,
    secondary = NightGold,
    onSecondary = CollegiateNavyDeep,
    secondaryContainer = NightGoldSoft,
    onSecondaryContainer = NightGold,
    tertiary = NightForest,
    onTertiary = NightCanvas,
    tertiaryContainer = NightForestSoft,
    onTertiaryContainer = NightForest,
    background = NightCanvas,
    onBackground = SoftIvory,
    surface = NightSurface,
    onSurface = SoftIvory,
    surfaceVariant = NightSurfaceHigh,
    onSurfaceVariant = SoftSlate,
    surfaceContainerLowest = NightCanvas,
    surfaceContainerLow = NightSurface,
    surfaceContainer = NightSurface,
    surfaceContainerHigh = NightSurfaceHigh,
    surfaceContainerHighest = NightOutline,
    outline = NightOutline,
    outlineVariant = NightOutline.copy(alpha = 0.7f),
    error = NightError,
    onError = NightErrorContainer,
    errorContainer = NightErrorContainer,
    onErrorContainer = NightError
)

private val ColorMixNavyLight = androidx.compose.ui.graphics.Color(0xFFE5ECF5)

private val LightColorScheme = lightColorScheme(
    primary = CollegiateNavy,
    onPrimary = CrispAlabaster,
    primaryContainer = ColorMixNavyLight,
    onPrimaryContainer = CollegiateNavyDeep,
    secondary = AntiqueGold,
    onSecondary = CrispAlabaster,
    secondaryContainer = AntiqueGoldSoft,
    onSecondaryContainer = AntiqueGoldText,
    tertiary = ScholarForest,
    onTertiary = CrispAlabaster,
    tertiaryContainer = ScholarForestSoft,
    onTertiaryContainer = ScholarForest,
    background = WarmIvory,
    onBackground = InkCharcoal,
    surface = CrispAlabaster,
    onSurface = InkCharcoal,
    surfaceVariant = ParchmentTint,
    onSurfaceVariant = MutedSlate,
    surfaceContainerLowest = CrispAlabaster,
    surfaceContainerLow = WarmIvory,
    surfaceContainer = ParchmentTint,
    surfaceContainerHigh = ParchmentTint,
    surfaceContainerHighest = WarmHairline,
    outline = WarmHairline,
    outlineVariant = WarmHairline.copy(alpha = 0.8f),
    error = CrimsonAlert,
    onError = CrispAlabaster,
    errorContainer = CrimsonSoft,
    onErrorContainer = CrimsonAlert
)

val AcademicShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window
            if (window != null) {
                WindowCompat.getInsetsController(window, view).apply {
                    isAppearanceLightStatusBars = !darkTheme
                    isAppearanceLightNavigationBars = !darkTheme
                }
            }
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        shapes = AcademicShapes,
        content = content
    )
}
