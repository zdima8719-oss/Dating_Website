package com.example.dating_website.data.repository

import android.content.Context
import com.example.dating_website.data.mapper.toDomain
import com.example.dating_website.data.mapper.toDto
import com.example.dating_website.data.model.ProfileDto
import com.example.dating_website.domain.model.Profile
import com.example.dating_website.domain.repository.ProfileRepository
import com.google.gson.Gson
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class ProfileRepositoryImpl(private val context: Context) : ProfileRepository {

    private val gson = Gson()
    private val fileName = "profiles.json"

    override suspend fun saveProfile(profile: Profile) = withContext(Dispatchers.IO) {
        val profiles = getAll().toMutableList()
        profiles.removeAll { it.id == profile.id }
        profiles.add(profile)
        context.openFileOutput(fileName, Context.MODE_PRIVATE).use {
            it.write(gson.toJson(profiles.map { p -> p.toDto() }).toByteArray())
        }
    }

    override suspend fun getProfile(id: Int): Profile? = withContext(Dispatchers.IO) {
        getAll().firstOrNull { it.id == id }
    }

    override suspend fun getMyProfile(): Profile? = withContext(Dispatchers.IO) {
        // id текущего пользователя берём не здесь — см. ViewModel
        // этот метод либо не нужен, либо принимает id
        null
    }

    private fun getAll(): List<Profile> {
        return try {
            val json = context.openFileInput(fileName).bufferedReader().use { it.readText() }
            val dtos = gson.fromJson(json, Array<ProfileDto>::class.java)?.toList() ?: emptyList()
            dtos.map { it.toDomain() }
        } catch (e: Exception) {
            emptyList()
        }
    }
}