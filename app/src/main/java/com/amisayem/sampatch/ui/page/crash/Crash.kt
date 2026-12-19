package com.amisayem.sampatch.ui.page.crash

import androidx.compose.runtime.Composable
import com.amisayem.sampatch.ui.LocalUiMode
import com.amisayem.sampatch.ui.UiMode

@Composable
fun CrashScreen(message: String) {
    when (LocalUiMode.current) {
        UiMode.Miuix -> CrashScreenMiuix(message)
        UiMode.APatch -> CrashScreenAPatch(message)
    }
}
