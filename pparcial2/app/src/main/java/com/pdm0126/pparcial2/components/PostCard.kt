package com.pdm0126.pparcial2.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.pdm0126.pparcial2.model.Post

@Composable
fun PostCard(post: Post){
    Card(
        modifier = Modifier.fillMaxWidth().height(440.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        ),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier.padding(12.dp)
        ) {
            Text(
                text = " Usuario: ${post.userId}"
            )
            Text(
                text = "Id: ${post.id}"
            )
            Text(
                text = "Titulo: ${post.title}",
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = "Contenido: ${post.body}",
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PostCardPreview(){
    PostCard(
        post = Post(
            1,
        1,
    "sunt aut facere repellat provident occaecati excepturi optio reprehenderit",
    "quia et suscipit suscipit recusandae consequuntur expedita et " +
            "cum reprehenderit molestiae ut ut quas totam" +
            "nostrum rerum est autem sunt rem eveniet architecto"
        )
    )
}