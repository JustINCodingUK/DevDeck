package dev.justincodinguk.devdeck.core.datastore.qualifiers

import org.koin.core.qualifier.Qualifier

object InMemoryDatastore : Qualifier {
    override val value = "inMemoryDatastore"
}

class EncryptedKeyValueDatastore(val key: String) : Qualifier {
    override val value = "encryptedKeyValueDatastore"
}

object UnencryptedKeyValueDatastore : Qualifier {
    override val value = "unencryptedKeyValueDatastore"
}