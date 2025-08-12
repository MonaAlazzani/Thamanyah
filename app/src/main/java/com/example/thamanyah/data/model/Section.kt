package com.example.thamanyah.data.model

data class Section(
    val content: List<Content>,
    val content_type: String,
    val name: String,
    val order: String,
    val type: String
)