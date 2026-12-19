package com.amisayem.sampatch.ui.component.loadingindicator

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.amisayem.sampatch.ui.component.APCircularProgress
import com.amisayem.sampatch.ui.component.APText
import com.amisayem.sampatch.ui.theme.apatch.APatchTheme

@Composable
fun LoadingIndicatorAPatch(
    modifier: Modifier = Modifier,
    text: String? = null
) {
    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        APCircularProgress()

        if (!text.isNullOrEmpty()) {
            Spacer(Modifier.size(12.dp))
            APText(
                text = text,
                color = APatchTheme.colors.textPrimary,
                style = APatchTheme.typography.bodyMedium
            )
        }
    }
}
