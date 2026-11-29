package com.example.dating_website.data.local

import android.content.Context
import com.example.dating_website.data.model.LoginProfileDto
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class UserJsonDataSource(private val context: Context) {
    private val gson = Gson()
    private val fileName = "LoginProfile.json"

    // --- ЧТЕНИЕ ---
    fun getUsers(): List<LoginProfileDto> {
        return try {
            // 1. Сначала пытаемся прочитать из внутренней памяти (там новые пользователи)
            val json = context.openFileInput(fileName).bufferedReader().use { it.readText() }
            val type = object : TypeToken<List<LoginProfileDto>>() {}.type
            gson.fromJson(json, type) ?: emptyList()
        } catch (e: Exception) {
            // 2. Если файла во внутренней памяти нет, читаем из assets (начальные данные)
            try {
                val json = context.assets.open("LoginProfile.json").bufferedReader().use { it.readText() }
                val type = object : TypeToken<List<LoginProfileDto>>() {}.type
                gson.fromJson(json, type) ?: emptyList()
            } catch (e: Exception) {
                emptyList()
            }
        }
    }

    // --- ЗАПИСЬ (только во внутреннюю память) ---
    fun saveUser(user: LoginProfileDto) {
        val users = getUsers().toMutableList()
        users.add(user)
        val json = gson.toJson(users)
        context.openFileOutput(fileName, Context.MODE_PRIVATE).use {
            it.write(json.toByteArray())
        }
    }
}