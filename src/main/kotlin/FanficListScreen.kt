import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun FanficListScreen(
    searchQuery: String,
    onSearchChange: (String) -> Unit,
    onFanficClick: (Fanfic) -> Unit
) {
    var fanfics by remember { mutableStateOf(DataStore.fanfics.toList()) }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Фанфики", fontSize = 28.sp)
        Spacer(Modifier.height(8.dp))

        OutlinedTextField(
            value = searchQuery,
            onValueChange = onSearchChange,
            label = { Text("Поиск по фандому или названию") },
            leadingIcon = { Icon(Icons.Default.Search, null) },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(16.dp))

        val filtered = DataStore.fanfics.filter {
            searchQuery.isBlank() ||
                    it.title.contains(searchQuery, ignoreCase = true) ||
                    it.fandom.contains(searchQuery, ignoreCase = true)
        }

        if (filtered.isEmpty()) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("Фанфиков пока нет. Напиши первый!")
            }
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(filtered) { fanfic ->
                    Card(
                        modifier = Modifier.fillMaxWidth().clickable { onFanficClick(fanfic) }
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(fanfic.title, fontSize = 18.sp)
                                Text("Фандом: ${fanfic.fandom}", fontSize = 14.sp)
                                Text("Автор: ${fanfic.author}", fontSize = 12.sp)
                            }
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.Favorite, null)
                                Spacer(Modifier.width(4.dp))
                                Text("${fanfic.likes}")
                            }
                        }
                    }
                }
            }
        }
    }
}