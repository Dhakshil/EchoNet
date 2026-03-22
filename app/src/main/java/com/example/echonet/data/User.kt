package com.example.echonet.data

data class User(
    val id: String = "",
    val name: String = "",
    val email: String = "",
    val primaryLanguage: String = "Telugu",
    val sessionsCompleted: Int = 0,
    val patternsLearned: Int = 0,
)