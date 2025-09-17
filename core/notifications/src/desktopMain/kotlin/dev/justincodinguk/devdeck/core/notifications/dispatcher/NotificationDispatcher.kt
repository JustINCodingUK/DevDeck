package dev.justincodinguk.devdeck.core.notifications.dispatcher

interface NotificationDispatcher {

    fun pushNotification(notification: Notification)

    fun showNotification(id: Int)

    fun pushEdit(notification: Notification)

    fun dismissNotification(id: Int)

}