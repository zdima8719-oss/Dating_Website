package com.example.dating_website.domain.model

enum class Gender{MALE,FEMALE}

enum class Interest(val displayName: String) {
    SPORT("Спорт"),
    TRAVEL("Путешествия"),
    MUSIC("Музыка"),
    MOVIES("Кино"),
    READING("Чтение"),
    COOKING("Кулинария")
}

data class Profile(
    val id:Int,
    val firstName:String,
    val lastName:String,
    val gender:Gender,
    val city:String,
    val aboutMe:String,
    val hobbies:Set<Interest>
)