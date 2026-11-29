package com.example.dating_website.domain.repository

interface TaskRegistration {
    suspend fun registration(login:String,password:String):Boolean
    suspend fun enter(login:String,password:String):Int?
}