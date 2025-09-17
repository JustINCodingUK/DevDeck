package dev.justincodinguk.devdeck.core.notifications.manager

import dev.justincodinguk.devdeck.core.datastore.Datastore
import dev.justincodinguk.devdeck.core.datastore.qualifiers.InMemoryDatastore
import dev.justincodinguk.devdeck.core.deck_api.task.Process
import dev.justincodinguk.devdeck.core.notifications.dispatcher.Notification
import dev.justincodinguk.devdeck.core.notifications.dispatcher.NotificationDispatcher
import dev.justincodinguk.devdeck.core.probe.background.BackgroundTaskEvent
import dev.justincodinguk.devdeck.core.probe.background.BackgroundTaskManager
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import org.koin.core.context.GlobalContext
import org.koin.core.parameter.parametersOf

internal class NotificationManagerImpl(
    private val backgroundTaskManager: BackgroundTaskManager,
    private val notificationDispatcher: NotificationDispatcher
) : NotificationManager {
    private val notificationScope = CoroutineScope(Dispatchers.Default)
    private val inMemoryDb: Datastore<String> = GlobalContext.get().get(qualifier = InMemoryDatastore)

    override fun registerBackgroundNotifications() {
        notificationScope.launch {
            backgroundTaskManager.getEventStream().collect {
                when(it) {
                    is BackgroundTaskEvent.TaskCompletedEvent -> {
                        val successNotification = bindNotification(
                            process = it.process,
                            title = "Process completed",
                            body = "Task ${it.process.task.name} completed successfully."
                        )

                        notificationDispatcher.pushEdit(successNotification)
                        delay(2500)
                        notificationDispatcher.dismissNotification(it.process.hashCode())
                    }
                    is BackgroundTaskEvent.TaskStartedEvent -> {
                        val notification = bindNotification(
                            process = it.process,
                            actionText = "Stop",
                            onActionClicked = {
                                backgroundTaskManager.stopTask(it.process.id, it.handlerId)
                            }
                        )

                        notificationDispatcher.pushNotification(notification)
                    }
                    is BackgroundTaskEvent.TaskTerminatedEvent -> {
                        notificationDispatcher.dismissNotification(it.process.hashCode())
                    }
                }
            }
        }
    }

    override fun bindNotification(
        process: Process,
        title: String?,
        body: String?,
        actionText: String,
        onActionClicked: () -> Unit
    ) : Notification  {
        val notif = Notification(
            id = process.hashCode(),
            title = title ?: process.task.name,
            body = body ?: "New Task Started",
            actionText = actionText,
            onAction = onActionClicked
        )

        return notif
    }

    override fun getNotificationHistory(): List<Notification> {
        // TODO
        return listOf()
    }
}