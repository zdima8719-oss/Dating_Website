package com.example.dating_website.presentation.ViewModel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dating_website.data.repository.AuthRepositoryImpl
import com.example.dating_website.domain.usecase.EnterUseCase
import com.example.dating_website.domain.usecase.SetRegistrationUseCase
import com.example.dating_website.presentation.session.UserSession
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch


// Состояние экрана авторизации
sealed class AuthState {
    data object Idle : AuthState()            // Ничего не происходит
    data object Loading : AuthState()         // Идет загрузка
    data object Success : AuthState()         // Успех (вход или регистрация)
    data class Error(val message: String) : AuthState() // Ошибка
}

class AuthViewModel(private val context: Context):ViewModel() {

    private val repository = AuthRepositoryImpl(context)
    private val enterUseCase = EnterUseCase(repository)
    private val registerUseCase = SetRegistrationUseCase(repository)

    // 2. Состояние экрана
    private val _state = MutableStateFlow<AuthState>(AuthState.Idle)
    val state: StateFlow<AuthState> = _state

    // 3. Метод для входа
    fun onEnterClick(login: String, password: String) {
        viewModelScope.launch {
            _state.value = AuthState.Loading

            val userId = enterUseCase(login, password)

            if (userId != null) {
                UserSession.saveUserId(context, userId)
                _state.value = AuthState.Success

            } else {
                _state.value = AuthState.Error("Неверный логин или пароль")
            }
        }
    }
    fun onRegisterClick(login: String, password: String) {
        viewModelScope.launch {
            _state.value = AuthState.Loading

            val isSuccess = registerUseCase(login, password)

            if (isSuccess) {
                _state.value = AuthState.Success
            } else {
                _state.value = AuthState.Error("Логин уже занят или поля пусты")
            }
        }
    }


}