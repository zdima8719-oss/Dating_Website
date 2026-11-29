package com.example.dating_website.data.repository

import android.content.Context
import android.util.Log
import com.example.dating_website.data.local.UserJsonDataSource
import com.example.dating_website.data.model.LoginProfileDto
import com.example.dating_website.domain.model.LoginProfile
import com.example.dating_website.domain.repository.TaskRegistration

class AuthRepositoryImpl(context: Context):TaskRegistration {

    private val dataSource=UserJsonDataSource(context)

    private val localLoginProfile= mutableListOf<LoginProfile>()

    private fun checkLogin(login:LoginProfile):Boolean {
        return localLoginProfile.any { it.login == login.login }
    }

    private fun creatureId():Int{
        return System.currentTimeMillis().toInt()
    }

    private fun loadProfilesIfNeeded(){
        if(localLoginProfile.isEmpty()){
            val dtos=dataSource.getUsers()
            localLoginProfile.addAll(dtos.map{LoginProfile(it.id,it.login,it.password)})

        }
    }



    override suspend fun registration(login: String, password: String): Boolean {
        loadProfilesIfNeeded()
        val newLoginProfile=LoginProfile(id=creatureId(),login=login,password=password)
        if(checkLogin(newLoginProfile))return false

        localLoginProfile.add(newLoginProfile)
        dataSource.saveUser(LoginProfileDto(newLoginProfile.id, newLoginProfile.login, newLoginProfile.password))
        Log.d("Login",newLoginProfile.login)

        return true



    }
    override suspend fun enter(login: String, password: String): Int? {
        loadProfilesIfNeeded()
        val foundLogin=localLoginProfile.find { it.login==login && it.password == password }
        val foundId=foundLogin?.id


        return foundId

    }

}



