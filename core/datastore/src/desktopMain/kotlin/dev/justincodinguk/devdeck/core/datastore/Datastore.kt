package dev.justincodinguk.devdeck.core.datastore

import dev.justincodinguk.devdeck.core.datastore.security.SecurityOptions

interface Datastore<T> {

    val securityOptions: SecurityOptions

    fun put(hashMapKey: String, key: String, value: T)

    fun retrieve(hashMapKey: String, key: String) : T?

    fun clear(hashMapKey: String, key: String)

    fun close()

}