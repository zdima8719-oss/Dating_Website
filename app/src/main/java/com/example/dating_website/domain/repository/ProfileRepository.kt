package com.example.dating_website.domain.repository

import com.example.dating_website.domain.model.Profile

interface ProfileRepository {
    suspend fun saveProfile(profile: Profile)
    suspend fun getProfile(id: Int): Profile?
    suspend fun getMyProfile(): Profile?
}