package dev.justincodinguk.devdeck.features.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dev.justincodinguk.devdeck.core.data.account.AccountRepository
import dev.justincodinguk.devdeck.core.data.auth.AuthRepository
import dev.justincodinguk.devdeck.util.Result
import dev.justincodinguk.devdeck.util.ext.emitUpdated
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class AuthViewModel(
    private val authRepository: AuthRepository,
    private val accountRepository: AccountRepository
) : ViewModel() {

    private val _authState = MutableStateFlow(AuthState())
    val authState = _authState.asStateFlow()

    init {
        if (accountRepository.isSignedIn) {
            viewModelScope.launch {
                accountRepository.getCurrentUser().collect { result ->
                    handleAuthResult(result) {
                        _authState.emitUpdated {
                            copy(
                                authStatus = AuthStatus.LOGGED_IN,
                                user = it.data
                            )
                        }
                    }
                }
            }
        }
    }

    fun loginWithEmail() {
        viewModelScope.launch {
            val email = authState.value.emailText
            val password = authState.value.passwordText

            authRepository.signIn(email, password).collect { result ->
                handleAuthResult(result) {
                    _authState.emitUpdated {
                        copy(
                            authStatus = AuthStatus.LOGGED_IN,
                            user = it.data
                        )
                    }
                }
            }
        }
    }

    fun loginWithGithub() {
        viewModelScope.launch {
            authRepository.signInWithGithub().collect { result ->
                handleAuthResult(result) {
                    _authState.emitUpdated {
                        copy(
                            authStatus = AuthStatus.LOGGED_IN,
                            user = it.data
                        )
                    }
                }
            }
        }
    }

    fun registerEmailAccount() {
        viewModelScope.launch {
            val newUserFlow = authRepository.registerEmailAccount(
                authState.value.emailText,
                authState.value.passwordText,
                authState.value.displayNameText
            )
            _authState.emit(authState.value.copy(authStatus = AuthStatus.VERIFICATION))
            newUserFlow.collect { result ->
                handleAuthResult(result) {
                    _authState.emitUpdated {
                        copy(
                            authStatus = AuthStatus.LOGGED_IN,
                            user = it.data
                        )
                    }
                }
            }
        }
    }

    fun updateEmailText(newText: String) {
        viewModelScope.launch {
            _authState.emit(authState.value.copy(emailText = newText))
        }
    }

    fun updatePasswordText(newText: String) {
        viewModelScope.launch {
            _authState.emit(authState.value.copy(passwordText = newText))
        }
    }

    fun updateDisplayNameText(newText: String) {
        viewModelScope.launch {
            _authState.emit(authState.value.copy(displayNameText = newText))
        }
    }

    fun updateAuthMode(authMode: AuthMode) {
        viewModelScope.launch {
            _authState.emit(
                authState.value.copy(
                    authMode = authMode,
                    emailText = "",
                    passwordText = ""
                )
            )
        }
    }

    private suspend fun <T> handleAuthResult(result: Result<T>, onSuccess: suspend (Result.Success<T>) -> Unit) {
        when (result) {
            is Result.Success -> onSuccess(result)
            is Result.Loading -> _authState.emitUpdated { copy(authStatus = AuthStatus.WAITING) }
            is Result.Error -> {
                // TODO
            }
        }
    }
}