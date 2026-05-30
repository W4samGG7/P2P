package com.pdm0126.pparcial2.data.api.Post

import kotlinx.serialization.Serializable

@Serializable
data class CreatePostDTO(
    val title: String,
    val body: String,
    val userId: Int
)