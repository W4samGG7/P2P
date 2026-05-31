package com.pdm0126.pparcial2.screens.PostList

import androidx.compose.material3.Icon
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.pdm0126.pparcial2.model.Post
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBarColors
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import com.pdm0126.pparcial2.components.PostCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PostListScreen(
    viewModel: PostListViewModel = viewModel()
) {
    val posts by viewModel.post.collectAsState()
    val loading by viewModel.loading.collectAsState()
    val saving by viewModel.saving.collectAsState()
    val saveMessage by viewModel.saveMessage.collectAsState()
    val error by viewModel.error.collectAsState()

    var showCreatePost by remember { mutableStateOf(false) }
    val snackbarHostState = remember { SnackbarHostState() }

    var titleInput by remember { mutableStateOf("") }
    var bodyInput by remember { mutableStateOf("") }

    LaunchedEffect(saveMessage) {
        saveMessage?.let { saveMessage ->
            snackbarHostState.showSnackbar(saveMessage )
            viewModel.clearMessage()
        }
    }

    if (loading){
        Scaffold(
            topBar = {
                TopAppBar(
                    title = {Text(text = "Post")},
                    colors = TopAppBarDefaults.topAppBarColors(Color.Cyan)
                )
            }
        ) { padding ->
            CircularProgressIndicator(modifier = Modifier
                .padding(padding))
        }
        return
    }

    if(error != null){
        Scaffold(
            topBar = {
                TopAppBar(
                    title = {Text(text = "Post")},
                    colors = TopAppBarDefaults.topAppBarColors(Color.Cyan)
                )
            }
        ) { padding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(16.dp)
                    .background(Color.White),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterVertically)
            ){
               Text(
                   text = "${error}"
               )
                Button(onClick = {viewModel.loadPost()}) {
                    Text(
                        text = "Reintentar",
                        color = Color.Black
                    )
                }
            }
        }
    }

    Scaffold (
        topBar = {
            TopAppBar(
                title = {Text(text = "Post")},
                colors = TopAppBarDefaults.topAppBarColors(Color.Cyan)
            )
        },
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },

        floatingActionButton = {
            FloatingActionButton(
                onClick = {showCreatePost = true},
                containerColor = Color.Cyan
            ) {
                if(saving){
                    CircularProgressIndicator(color = Color.Black)
                } else{
                    Icon(imageVector = Icons.Default.Add, contentDescription = "Anadir post")
                }
            }
        }
    ) { padding ->
        LazyVerticalGrid(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            columns = GridCells.Fixed(2),
            contentPadding = PaddingValues(16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(posts){ post ->
                PostCard(post)
            }
        }

        if (showCreatePost){
            AlertDialog(
                onDismissRequest = {showCreatePost = false},
                title = { Text("nuevo Post")},
                text = {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedTextField(
                            value = titleInput,
                            onValueChange = {titleInput = it},
                            label = {Text("titulo")},
                            modifier = Modifier.fillMaxWidth()
                        )
                        OutlinedTextField(
                            value = bodyInput,
                            onValueChange = {bodyInput= it},
                            label = {Text("Body")},
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                },
                confirmButton = {
                    TextButton(onClick = {
                        if (titleInput.isNotBlank() && bodyInput.isNotBlank()){
                            viewModel.createPost(title = titleInput, body = bodyInput, userId = 1)
                            titleInput = ""
                            bodyInput= ""
                            showCreatePost = false
                        }
                    }) {
                        Text("Guardar")
                    }
                 },
                dismissButton = {
                    TextButton(onClick = {showCreatePost = false}) {
                        Text("Cancelar")
                    }
                }
            )
        }

    }

}