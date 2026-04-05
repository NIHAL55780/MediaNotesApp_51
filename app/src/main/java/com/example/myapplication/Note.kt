package com.example.myapplication

data class Note(
    val id: Int = 0,
    val title: String,
    val description: String,
    val imagePath: String?,
    val date: String,
    val category: String
)