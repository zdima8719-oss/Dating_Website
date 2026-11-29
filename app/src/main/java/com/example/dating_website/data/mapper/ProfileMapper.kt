package com.example.dating_website.data.mapper

import com.example.dating_website.data.model.ProfileDto
import com.example.dating_website.domain.model.Gender
import com.example.dating_website.domain.model.Interest
import com.example.dating_website.domain.model.Profile

fun ProfileDto.toDomain(): Profile = Profile(
    id = id,
    firstName = firstName,
    lastName = lastName,
    gender = runCatching { Gender.valueOf(gender) }.getOrDefault(Gender.MALE),
    city = city,
    aboutMe = aboutMe,
    hobbies = hobbies.mapNotNull { runCatching { Interest.valueOf(it) }.getOrNull() }.toSet()
)

fun Profile.toDto(): ProfileDto = ProfileDto(
    id = id,
    firstName = firstName,
    lastName = lastName,
    gender = gender.name,
    city = city,
    aboutMe = aboutMe,
    hobbies = hobbies.map { it.name }
)