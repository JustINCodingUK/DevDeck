package dev.justincodinguk.devdeck.core.notifications.dispatcher

@ConsistentCopyVisibility
data class Notification internal constructor(
    val id: Int,
    val title: String,
    val body: String,
    val actionText: String = "",
    val onAction: () -> Unit = {}
)