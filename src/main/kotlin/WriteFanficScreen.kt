import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun WriteFanficScreen(currentUser: User, onPublished: () -> Unit) {
    var title by remember { mutableStateOf("") }
    var fandom by remember { mutableStateOf("") }
    var text by remember { mutableStateOf("") }
    var error by remember { mutableStateOf("") }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Написать фанфик", fontSize = 28.sp)
        Spacer(Modifier.height(16.dp))

        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("Название") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(
            value = fandom,
            onValueChange = { fandom = it },
            label = { Text("Фандом") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(
            value = text,
            onValueChange = { text = it },
            label = { Text("Текст фанфика") },
            modifier = Modifier.fillMaxWidth().height(300.dp),
            maxLines = 20
        )

        if (error.isNotEmpty()) {
            Spacer(Modifier.height(8.dp))
            Text(error, color = MaterialTheme.colorScheme.error)
        }

        Spacer(Modifier.height(16.dp))
        Button(
            onClick = {
                when {
                    title.isBlank() -> error = "Введи название!"
                    fandom.isBlank() -> error = "Введи фандом!"
                    text.isBlank() -> error = "Напиши текст!"
                    else -> {
                        DataStore.fanfics.add(
                            Fanfic(DataStore.nextId++, title, fandom, currentUser.username, text)
                        )
                        onPublished()
                    }
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) { Text("Опубликовать") }
    }
}