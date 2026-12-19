package com.amisayem.sampatch.ui.page.home

import androidx.compose.runtime.Immutable
import com.amisayem.sampatch.APApplication
import com.amisayem.sampatch.util.LatestVersionInfo

@Immutable
data class HomeUiState(
    val deviceInfo: String = "",
    val kernelVersion: String = "",
    val androidVersion: String = "",
    val fingerprint: String = "",
    val selinux: String = "",
    val suPath: String = "",

    val apmCount: Int = 0,
    val kpmCount: Int = 0,
    val suCount: Int = 0,

    val isCheckingUpdate: Boolean = false,
    val newVersionInfo: LatestVersionInfo? = null,

    val isJailbreak: Boolean = false,

    val kpState: APApplication.State = APApplication.State.UNKNOWN_STATE,
    val apState: APApplication.State = APApplication.State.UNKNOWN_STATE,
)
