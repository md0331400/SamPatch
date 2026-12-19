package com.amisayem.sampatch.ui.page.about

import androidx.compose.runtime.Composable
import com.amisayem.sampatch.ui.LocalUiMode
import com.amisayem.sampatch.ui.UiMode

@Composable
fun AboutScreen() {
    when (LocalUiMode.current) {
        UiMode.Miuix -> AboutScreenMiuix()
        UiMode.APatch -> AboutScreenAPatch()
    }
}
