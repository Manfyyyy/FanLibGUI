import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ProfileScreen(user: User) {
    val myFanfics = DataStore.fanfics.filter { it.author == user.username }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Профиль", fontSize = 28.sp)
        Spacer(Modifier.height(16.dp))

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("👤 ${user.username}", fontSize = 22.sp)
                Spacer(Modifier.height(8.dp))
                Text("Фанфиков написано: ${myFanfics.size}")
                Text("Лайков получено: ${myFanfics.sumOf { it.likes }}")
            }
        }

        Spacer(Modifier.height(16.dp))
        Text("Мои фанфики", fontSize = 20.sp)
        Spacer(Modifier.height(8.dp))

        if (myFanfics.isEmpty()) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("Ты ещё ничего не написал!")
            }
        } else {
            myFanfics.forEach { fanfic ->
                Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(fanfic.title, fontSize = 16.sp)
                        Text("${fanfic.fandom} • ❤ ${fanfic.likes}")
                    }
                }
            }
        }
    }
}