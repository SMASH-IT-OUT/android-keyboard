package org.futo.inputmethod.latin.uix.theme.presets

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import org.futo.inputmethod.latin.R
import org.futo.inputmethod.latin.uix.extendedDarkColorScheme
import org.futo.inputmethod.latin.uix.theme.ThemeOption
import org.futo.inputmethod.latin.uix.theme.selector.ThemePreview

// Samsung keyboard look (Smash, Dec 2026). Colours are read off a screenshot of the
// Samsung keyboard (dark mode) on Smash's A52:
//   background         #010101
//   letter keys        #2D2D2F (also the number row, comma and period)
//   functional keys    #171719 (shift, delete, !#1, enter)
//   key text           #FBFAFF
//   active shift arrow #5A8FF9 (blue)
private val SamsungBackground = Color(0xFF010101)
private val SamsungLetterKey = Color(0xFF2D2D2F)
private val SamsungFunctionalKey = Color(0xFF171719)
private val SamsungKeyText = Color(0xFFFBFAFF)
private val SamsungBlue = Color(0xFF5A8FF9)

private val darkScheme = extendedDarkColorScheme(
    primary = SamsungBlue,
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFF1F3A6E),
    onPrimaryContainer = Color(0xFFD8E2FF),
    // StickyOn keys (shift while active) use secondary / onSecondary: Samsung keeps the
    // dark key and turns the arrow blue.
    secondary = SamsungFunctionalKey,
    onSecondary = SamsungBlue,
    secondaryContainer = Color(0xFF3A3A3D),
    onSecondaryContainer = SamsungKeyText,
    tertiary = Color(0xFFB0C6FF),
    onTertiary = Color(0xFF002D6E),
    tertiaryContainer = Color(0xFF1F3A6E),
    onTertiaryContainer = Color(0xFFD8E2FF),
    error = Color(0xFFFFB4AB),
    onError = Color(0xFF690005),
    errorContainer = Color(0xFF93000A),
    onErrorContainer = Color(0xFFFFDAD6),
    outline = Color(0xFF8E8E93),
    outlineVariant = Color(0xFF3A3A3D),
    surface = SamsungBackground,
    onSurface = SamsungKeyText,
    onSurfaceVariant = Color(0xFFC7C7CC),
    surfaceContainerHighest = SamsungLetterKey,
    shadow = Color(0xFF000000).copy(alpha = 0.7f),
    keyboardSurface = SamsungBackground,
    keyboardContainer = SamsungLetterKey,
    keyboardContainerVariant = SamsungFunctionalKey,
    onKeyboardContainer = SamsungKeyText,
    keyboardPress = Color(0xFF464649),
    keyboardFade0 = SamsungBackground,
    keyboardFade1 = SamsungBackground,
    primaryTransparent = SamsungBlue.copy(alpha = 0.3f),
    onSurfaceTransparent = SamsungKeyText.copy(alpha = 0.1f),
    navigationBarColor = SamsungBackground,
).let { scheme ->
    scheme.copy(
        extended = scheme.extended.copy(
            advancedThemeOptions = scheme.extended.advancedThemeOptions.copy(
                // About 12 px corners on the A52 (2.625 px per dp): 9 dp x 0.5 = 4.5 dp.
                keyRoundness = 0.5f,
                keyBorders = true,
                // Samsung's enter key is a dark rounded key like shift, not a coloured pill.
                functionalEnterKey = true,
            )
        )
    )
}

val SamsungDark = ThemeOption(
    dynamic = false,
    key = "SamsungDark",
    name = R.string.theme_samsung_dark,
    available = { true }
) {
    darkScheme
}

@Composable
@Preview
private fun PreviewTheme() {
    ThemePreview(SamsungDark)
}
