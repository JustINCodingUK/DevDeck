package dev.justincodinguk.devdeck.core.datastore

import dev.justincodinguk.devdeck.core.datastore.impl.KeyValueDatastore
import dev.justincodinguk.devdeck.core.datastore.qualifiers.EncryptedKeyValueDatastore
import dev.justincodinguk.devdeck.core.datastore.qualifiers.InMemoryDatastore
import dev.justincodinguk.devdeck.core.datastore.qualifiers.UnencryptedKeyValueDatastore
import dev.justincodinguk.devdeck.core.datastore.security.SecurityOptions
import dev.justincodinguk.devdeck.core.di.KoinModule
import org.koin.dsl.module

@KoinModule
val datastoreModule = module {
    factory<Datastore<String>>(qualifier = InMemoryDatastore) { dev.justincodinguk.devdeck.core.datastore.impl.InMemoryDatastore() }
    factory<Datastore<String>>(qualifier = UnencryptedKeyValueDatastore) { (path: String) -> KeyValueDatastore(path, SecurityOptions(false, null)) }
    factory<Datastore<String>> { (path: String, key: String) -> KeyValueDatastore(path, SecurityOptions(true, key))}
}