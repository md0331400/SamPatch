package com.amisayem.sampatch.ui.page.settings

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.amisayem.sampatch.ui.LocalUiMode
import com.amisayem.sampatch.ui.UiMode

@Composable
fun SettingScreen(
    bottomPadding: Dp,
    modifier: Modifier = Modifier,
    isCurrentPage: Boolean = true,
    viewModel: SettingsViewModel = viewModel()
) {
    when (LocalUiMode.current) {
        UiMode.Miuix -> SettingScreenMiuix(bottomPadding, modifier, isCurrentPage, viewModel)
        UiMode.APatch -> SettingScreenAPatch(modifier, viewModel)
    }
}
