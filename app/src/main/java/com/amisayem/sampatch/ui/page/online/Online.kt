package com.amisayem.sampatch.ui.page.online

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import com.amisayem.sampatch.ui.LocalUiMode
import com.amisayem.sampatch.ui.UiMode

@Composable
fun OnlineScreen(
    kpmOnly: Boolean,
    onBack: () -> Unit,
    viewModel: OnlineViewModel = viewModel()
) {
    when (LocalUiMode.current) {
        UiMode.Miuix -> OnlineScreenMiuix(kpmOnly, onBack, viewModel)
        UiMode.APatch -> OnlineScreenAPatch(kpmOnly, onBack, viewModel)
    }
}
