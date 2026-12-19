package com.amisayem.sampatch.ui.page.superuser

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.amisayem.sampatch.ui.LocalUiMode
import com.amisayem.sampatch.ui.UiMode

@Composable
fun SuperUserScreen(
    bottomPadding: Dp,
    modifier: Modifier = Modifier,
    isCurrentPage: Boolean = true,
    viewModel: SuperUserViewModel = viewModel()
) {
    when (LocalUiMode.current) {
        UiMode.Miuix -> SuperUserScreenMiuix(bottomPadding, modifier, isCurrentPage, viewModel)
        UiMode.APatch -> SuperUserScreenAPatch(modifier, isCurrentPage, viewModel)
    }
}
