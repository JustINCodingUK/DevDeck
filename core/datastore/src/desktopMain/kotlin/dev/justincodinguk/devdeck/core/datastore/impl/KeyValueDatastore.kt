package dev.justincodinguk.devdeck.core.datastore.impl

import dev.justincodinguk.devdeck.core.datastore.Datastore
import dev.justincodinguk.devdeck.core.datastore.security.Encryptor
import dev.justincodinguk.devdeck.core.datastore.security.SecurityOptions
import org.mapdb.DBMaker
import org.mapdb.Serializer
import java.io.File

internal class KeyValueDatastore(
    path: String,
    override val securityOptions: SecurityOptions
) : Datastore<String> {

    private val encryptor: Encryptor? = if(securityOptions.isEncryptionEnabled) {
        Encryptor(File(path), securityOptions.encryptionKey!!)
    } else null

    private val db = DBMaker.fileDB(path)
        .fileMmapEnableIfSupported()
        .closeOnJvmShutdown()
        .make()

    override fun put(hashMapKey: String, key: String, value: String) {
        encryptor?.decrypt()
        db.hashMap(hashMapKey, Serializer.STRING, Serializer.STRING)
            .createOrOpen()[key] = value
        encryptor?.encrypt()
    }

    override fun retrieve(hashMapKey: String, key: String): String? {
        encryptor?.encrypt()
        encryptor?.decrypt()
        val value = db.hashMap(hashMapKey, Serializer.STRING, Serializer.STRING)
            .createOrOpen()[key]
        encryptor?.encrypt()
        return value
    }

    override fun clear(hashMapKey: String, key: String) {
        encryptor?.decrypt()
        db.hashMap(hashMapKey, Serializer.STRING, Serializer.STRING)
            .createOrOpen().remove(key)
        encryptor?.encrypt()
    }

    override fun close() = db.close()
}