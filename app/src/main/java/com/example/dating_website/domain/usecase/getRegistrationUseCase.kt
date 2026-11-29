package com.example.dating_website.domain.usecase

import com.example.dating_website.domain.repository.TaskRegistration


class SetRegistrationUseCase(private val repository: TaskRegistration) {
    suspend operator fun invoke(login: String, password: String): Boolean {
        // Проверка на пустые поля
        if (login.isBlank() || password.isBlank()) {
            return false
        }
        // Вызов репозитория
        return repository.registration(login, password)
    }
}