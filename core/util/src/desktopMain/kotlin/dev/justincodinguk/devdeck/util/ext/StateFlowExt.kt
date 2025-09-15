package dev.justincodinguk.devdeck.util.ext

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.updateAndGet

suspend inline fun <T> MutableStateFlow<T>.emitUpdated(
    crossinline transform: T.() -> T
) = emit(updateAndGet(transform))
