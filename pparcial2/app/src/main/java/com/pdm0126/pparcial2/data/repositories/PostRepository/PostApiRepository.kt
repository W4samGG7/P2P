package com.pdm0126.pparcial2.data.repositories.PostRepository

import com.pdm0126.pparcial2.data.api.KtorClient
import com.pdm0126.pparcial2.data.api.Post.PostDTO
import com.pdm0126.pparcial2.model.Post
import io.ktor.client.request.get

class PostApiRepository : PostRepository{
    override suspend fun getPosts(): Result<List<Post>> {
        try {
            val response: PostDTO = KtorClient.client.get("posts"){

            }
        }catch (e: Exception){

        }
    }

    override suspend fun createPost(title: String, body: String,
                                    userId: Int): Result<Post> {

    }
}