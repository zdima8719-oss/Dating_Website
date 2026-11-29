package com.example.dating_website.data.model

import com.example.dating_website.domain.model.Gender
import com.example.dating_website.domain.model.Interest

data class ProfileDto(
    val id:Int,
    val firstName:String,
    val lastName:String,
    val gender: String,
    val city:String,
    val aboutMe:String,
    val hobbies:List<String>
)