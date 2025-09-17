package dev.justincodinguk.devdeck.core.notifications.manager

import dev.justincodinguk.devdeck.core.deck_api.task.Process
import dev.justincodinguk.devdeck.core.notifications.dispatcher.Notification

interface NotificationManager {

    fun registerBackgroundNotifications()

    fun bindNotification(
        process: Process,
        title: String? = null,
        body: String? = null,
        actionText: String = "",
        onActionClicked: () -> Unit = {},
    ): Notification

    fun getNotificationHistory(): List<Notification>

}