package com.pdm0126.pparcial2.data.repositories.PostRepository

import com.pdm0126.pparcial2.data.api.KtorClient
import com.pdm0126.pparcial2.data.api.Post.CreatePostDTO
import com.pdm0126.pparcial2.data.api.Post.PostDTO
import com.pdm0126.pparcial2.data.api.Post.toModel
import com.pdm0126.pparcial2.model.Post
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.contentType
import io.ktor.http.ContentType

class PostApiRepository : PostRepository {
    override suspend fun getPosts(): Result<List<Post>> {
        try {
            val response: List<PostDTO> = KtorClient.client.get("posts")
                .body()
            return Result.success(response.map { postDTO -> postDTO.toModel() })
        } catch (e: Exception) {
            return Result.failure(e)
        }
    }

    override suspend fun createPost(
        title: String, body: String,
        userId: Int
    ): Result<Post> {
        try {
            val request = CreatePostDTO(
                title = title,
                body = body,
                userId = userId
            )z

            val response: PostDTO = KtorClient.client.post("posts") {
                contentType(ContentType.Application.Json)
                setBody(request)
            }.body()

            return Result.success(response.toModel())
        } catch (e: Exception) {
            return Result.failure(e)
        }
    }
}
