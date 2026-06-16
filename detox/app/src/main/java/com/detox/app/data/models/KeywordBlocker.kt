package com.detox.app.data.models

data class KeywordBlocker(
    val isActive: Boolean = false,
    val blockedKeywords: List<String> = emptyList(),
    val redirectUrl: String = "https://detox.life",
    val searchRecursively: Boolean = false,
    val blockAllExceptSupported: Boolean = false,
    val ignoredApps: List<String> = emptyList()
)
