package com.inconceptlabs.designsystem.utils

import android.view.View
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Indication
import androidx.compose.foundation.gestures.waitForUpOrCancellation
import androidx.compose.runtime.Composable
import androidx.compose.ui.input.pointer.AwaitPointerEventScope
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.input.pointer.PointerInputChange
import androidx.compose.ui.input.pointer.changedToUp
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.util.fastAll
import androidx.compose.ui.util.fastAny
import androidx.fragment.app.Fragment
import com.inconceptlabs.designsystem.theme.AppTheme
import com.inconceptlabs.designsystem.theme.ThemeTokens
import com.inconceptlabs.designsystem.theme.colors.ColorScheme
import com.inconceptlabs.designsystem.theme.indication.NoIndication
import com.inconceptlabs.designsystem.theme.typography.Barlow
import com.inconceptlabs.designsystem.theme.typography.Typography

@Suppress("FunctionName")
fun Fragment.ProvideThemedContent(
    colorScheme: ColorScheme = ColorScheme.Light,
    typography: Typography = Barlow,
    indication: Indication = NoIndication,
    themeTokens: ThemeTokens = ThemeTokens.Default,
    content: @Composable () -> Unit,
): View {
    return ComposeView(requireContext()).apply {
        setContent {
            AppTheme(
                colorScheme = colorScheme,
                typography = typography,
                indication = indication,
                tokens = themeTokens,
                content = content
            )
        }
    }
}

@Suppress("FunctionName")
fun ComponentActivity.ProvideThemedContent(
    colorScheme: ColorScheme = ColorScheme.Light,
    typography: Typography = Barlow,
    indication: Indication = NoIndication,
    themeTokens: ThemeTokens = ThemeTokens.Default,
    content: @Composable () -> Unit,
) {
    setContent {
        AppTheme(
            colorScheme = colorScheme,
            typography = typography,
            indication = indication,
            tokens = themeTokens,
            content = content,
        )
    }
}

/**
 * Custom pointer event handler that ignores out-of-bounds events.
 *
 * Unlike the standard [waitForUpOrCancellation], this function maintains
 * the pressed state even when the pointer moves outside the composable's bounds.
 * It mimics traditional Android touch listener behavior, only changing state
 */
suspend fun AwaitPointerEventScope.waitForUpOrCancellationIgnoringBounds(
    pass: PointerEventPass = PointerEventPass.Main,
): PointerInputChange? {
    while (true) {
        val event = awaitPointerEvent(pass)
        if (event.changes.fastAll { it.changedToUp() }) {
            return event.changes[0]
        }

        if (event.changes.fastAny { it.isConsumed }) {
            return null
        }

        val consumeCheck = awaitPointerEvent(PointerEventPass.Final)
        if (consumeCheck.changes.fastAny { it.isConsumed }) {
            return null
        }
    }
}