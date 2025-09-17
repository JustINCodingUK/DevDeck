package dev.justincodinguk.devdeck.core.notifications

import dev.justincodinguk.devdeck.core.di.KoinModule
import dev.justincodinguk.devdeck.core.notifications.dispatcher.NotificationDispatcher
import dev.justincodinguk.devdeck.core.notifications.dispatcher.NotificationDispatcherImpl
import dev.justincodinguk.devdeck.core.notifications.manager.NotificationManager
import dev.justincodinguk.devdeck.core.notifications.manager.NotificationManagerImpl
import org.koin.dsl.module

@KoinModule
val notificationsModule = module {
    factory<NotificationDispatcher> { NotificationDispatcherImpl(get()) }
    single<NotificationManager> { NotificationManagerImpl(get(), get()) }
}