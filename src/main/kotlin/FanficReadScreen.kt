import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun FanficReadScreen(fanfic: Fanfic, currentUser: User, onBack: () -> Unit) {
    var commentText by remember { mutableStateOf("") }
    var comments by remember { mutableStateOf(fanfic.comments.toList()) }
    var likes by remember { mutableStateOf(fanfic.likes) }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
            IconButton(onClick = onBack) {
                Icon(Icons.Default.ArrowBack, contentDescription = "Назад")
            }
            Text(fanfic.title, fontSize = 24.sp)
        }

        Text("Фандом: ${fanfic.fandom} | Автор: ${fanfic.author}", fontSize = 14.sp)
        Spacer(Modifier.height(16.dp))

        LazyColumn(modifier = Modifier.weight(1f)) {
            item {
                Text(fanfic.text, fontSize = 16.sp)
                Spacer(Modifier.height(24.dp))
                Divider()
                Spacer(Modifier.height(8.dp))
                Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
                    IconButton(onClick = {
                        fanfic.likes++
                        likes = fanfic.likes
                    }) {
                        Icon(Icons.Default.Favorite, null)
                    }
                    Text("$likes лайков")
                }
                Spacer(Modifier.height(16.dp))
                Text("Комментарии", fontSize = 20.sp)
                Spacer(Modifier.height(8.dp))
            }
            items(comments) { comment ->
                Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(comment.author, fontSize = 14.sp)
                        Text(comment.text)
                    }
                }
            }
            item {
                Spacer(Modifier.height(16.dp))
                OutlinedTextField(
                    value = commentText,
                    onValueChange = { commentText = it },
                    label = { Text("Оставить комментарий") },
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(Modifier.height(8.dp))
                Button(
                    onClick = {
                        if (commentText.isNotBlank()) {
                            val comment = Comment(currentUser.username, commentText)
                            fanfic.comments.add(comment)
                            comments = fanfic.comments.toList()
                            commentText = ""
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) { Text("Отправить") }
            }
        }
    }
}