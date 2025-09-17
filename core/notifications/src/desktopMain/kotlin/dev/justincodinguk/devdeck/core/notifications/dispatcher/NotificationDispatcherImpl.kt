package dev.justincodinguk.devdeck.core.notifications.dispatcher

import dev.justincodinguk.devdeck.core.notifications.manager.NotificationManager
import dev.justincodinguk.devdeck.core.probe.background.BackgroundTaskManager

internal class NotificationDispatcherImpl(
    private val notificationManager: NotificationManager
) : NotificationDispatcher {

    override fun pushNotification(notification: Notification) {
        TODO("Not yet implemented")
    }

    override fun showNotification(id: Int) {
        TODO("Not yet implemented")
    }

    override fun dismissNotification(id: Int) {
        TODO("Not yet implemented")
    }

    override fun pushEdit(notification: Notification) {
        TODO("Not yet implemented")
    }

}