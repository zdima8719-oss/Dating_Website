package com.example.dating_website.domain.usecase

import com.example.dating_website.domain.repository.TaskRegistration

class EnterUseCase(private val repository: TaskRegistration) {
    suspend operator fun invoke(login: String, password: String): Int? {
        // Проверка на пустые поля
        if (login.isBlank() || password.isBlank()) {
            return null
        }
        // Вызов репозитория (он вернет ID, если вход успешен)
        return repository.enter(login, password)
    }
}