package com.pdm0126.pparcial2.screens.PostList

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import com.pdm0126.pparcial2.data.repositories.PostRepository.PostApiRepository
import com.pdm0126.pparcial2.data.repositories.PostRepository.PostRepository
import com.pdm0126.pparcial2.model.Post
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class PostListViewModel : ViewModel(){

    private val postRepository: PostRepository = PostApiRepository()

    private val _post = MutableStateFlow<List<Post>>(emptyList())

    val post = _post.asStateFlow()

    private val _loading = MutableStateFlow<Boolean>(false)

    val loading = _loading.asStateFlow()

    private val _saving = MutableStateFlow<Boolean>(false)

    val saving = _saving.asStateFlow()

    private val _saveMessage = MutableStateFlow<String?>(null)

    val saveMessage = _saveMessage.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)

    val error = _error.asStateFlow()

    init {
        loadPost()
    }

    fun loadPost(){
        viewModelScope.launch {
            _error.value = null
            _loading.value = true

            postRepository.getPosts()
                .onSuccess { post ->
                    _post.value = post
                }

                .onFailure { error ->
                    _error.value = "Error al cargar los post: ${error}"
                }
            _loading.value = false
        }
    }

    fun createPost(title: String, body: String, userId: Int){
        viewModelScope.launch {
            _saving.value = true

            postRepository.createPost(title,body,userId)
                .onSuccess { post ->
                    _saveMessage.value = "Post creado con ID ${post.id}"
                }
                .onFailure{ error ->
                    _saveMessage.value = "Error al crear el post ${error.message}"
                }
            _saving.value=false
        }
    }

    fun clearMessage(){
        _saveMessage.value = null
    }

}