package com.example.echonet.data

data class TrainingPair(
    val id: String = "",
    val text: String = "",
    val language: String = "",
    val audioPath: String = "",
    val createdAt: Long = 0L
)