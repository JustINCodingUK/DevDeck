package dev.justincodinguk.devdeck.core.datastore.impl

import dev.justincodinguk.devdeck.core.datastore.Datastore
import dev.justincodinguk.devdeck.core.datastore.security.SecurityOptions
import org.mapdb.DBMaker
import org.mapdb.Serializer

internal class InMemoryDatastore : Datastore<String> {

    override val securityOptions = SecurityOptions(isEncryptionEnabled = false, encryptionKey = null)

    private val db = DBMaker
        .memoryDirectDB()
        .closeOnJvmShutdown()
        .make()

    override fun put(hashMapKey: String, key: String, value: String) {
        db.hashMap(hashMapKey, Serializer.STRING, Serializer.STRING)
            .createOrOpen().put(key, value)
    }

    override fun retrieve(hashMapKey: String, key: String): String? {
        return db.hashMap(hashMapKey, Serializer.STRING, Serializer.STRING)
            .createOrOpen()[key]
    }

    override fun clear(hashMapKey: String, key: String) {
        db.hashMap(hashMapKey, Serializer.STRING, Serializer.STRING)
            .createOrOpen().remove(key)
    }

    override fun close() {
        db.close()
    }


}