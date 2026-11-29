package com.example.dating_website.domain.usecase

import com.example.dating_website.domain.model.Gender
import com.example.dating_website.domain.model.Interest
import com.example.dating_website.domain.model.Profile
import com.example.dating_website.domain.repository.ProfileRepository


sealed interface CreateProfileResult {
    data class Success(val profile: Profile) : CreateProfileResult
    data object EmptyFirstName : CreateProfileResult
    data object EmptyLastName : CreateProfileResult
    data object EmptyCity : CreateProfileResult
    data object EmptyAboutMe : CreateProfileResult
    data object FirstNameTooLong : CreateProfileResult
    data object LastNameTooLong : CreateProfileResult
    data object CityTooLong : CreateProfileResult
    data object AboutMeTooLong : CreateProfileResult
    data object NoInterests : CreateProfileResult
    data class Error(val cause: Throwable) : CreateProfileResult
}

class CreateProfileUseCase(private val repository:ProfileRepository) {
    suspend operator fun invoke(
        id: Int,
        firstName: String,
        lastName: String,
        city: String,
        aboutMe: String,
        gender: Gender,
        hobbies: Set<Interest>
    ):CreateProfileResult{
        if (firstName.isBlank()) return CreateProfileResult.EmptyFirstName
        if (lastName.isBlank()) return CreateProfileResult.EmptyLastName
        if (city.isBlank()) return CreateProfileResult.EmptyCity
        if (aboutMe.isBlank()) return CreateProfileResult.EmptyAboutMe

        if (firstName.length > MAX_NAME_LENGTH) return CreateProfileResult.FirstNameTooLong
        if (lastName.length > MAX_NAME_LENGTH) return CreateProfileResult.LastNameTooLong
        if (city.length > MAX_CITY_LENGTH) return CreateProfileResult.CityTooLong
        if (aboutMe.length > MAX_ABOUT_ME_LENGTH) return CreateProfileResult.AboutMeTooLong

        if (hobbies.isEmpty()) return CreateProfileResult.NoInterests

        val profile = Profile(
            id = id,
            firstName = firstName.trim(),
            lastName = lastName.trim(),
            city = city.trim(),
            aboutMe = aboutMe.trim(),
            gender = gender,
            hobbies = hobbies
        )

        return runCatching {
            repository.saveProfile(profile)
            CreateProfileResult.Success(profile)
        }.getOrElse { CreateProfileResult.Error(it) }



    }
    companion object {
        const val MAX_NAME_LENGTH = 50
        const val MAX_CITY_LENGTH = 100
        const val MAX_ABOUT_ME_LENGTH = 300
    }

}