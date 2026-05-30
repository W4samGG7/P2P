package com.pdm0126.pparcial2.data.repositories.PostRepository

import com.pdm0126.pparcial2.data.api.Post.PostDTO
import com.pdm0126.pparcial2.model.Post

interface PostRepository {
    suspend fun getPosts(): Result<List<Post>>

    suspend fun createPost(
        title: String,
        body: String,
        userId: Int
    ): Result<Post>
}