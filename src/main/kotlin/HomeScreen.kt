import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun HomeScreen(user: User, onLogout: () -> Unit) {
    var currentScreen by remember { mutableStateOf("list") }
    var selectedFanfic by remember { mutableStateOf<Fanfic?>(null) }
    var searchQuery by remember { mutableStateOf("") }

    Row(modifier = Modifier.fillMaxSize()) {
        // Боковое меню
        NavigationRail {
            Spacer(Modifier.height(16.dp))
            NavigationRailItem(
                selected = currentScreen == "list",
                onClick = { currentScreen = "list" },
                icon = { Icon(Icons.Default.Home, contentDescription = null) },
                label = { Text("Главная") }
            )
            NavigationRailItem(
                selected = currentScreen == "write",
                onClick = { currentScreen = "write" },
                icon = { Icon(Icons.Default.Edit, contentDescription = null) },
                label = { Text("Написать") }
            )
            NavigationRailItem(
                selected = currentScreen == "profile",
                onClick = { currentScreen = "profile" },
                icon = { Icon(Icons.Default.Person, contentDescription = null) },
                label = { Text("Профиль") }
            )
            Spacer(Modifier.weight(1f))
            NavigationRailItem(
                selected = false,
                onClick = onLogout,
                icon = { Icon(Icons.Default.ExitToApp, contentDescription = null) },
                label = { Text("Выйти") }
            )
        }

        // Контент
        when (currentScreen) {
            "list" -> FanficListScreen(
                searchQuery = searchQuery,
                onSearchChange = { searchQuery = it },
                onFanficClick = {
                    selectedFanfic = it
                    currentScreen = "read"
                }
            )
            "read" -> selectedFanfic?.let {
                FanficReadScreen(
                    fanfic = it,
                    currentUser = user,
                    onBack = { currentScreen = "list" }
                )
            }
            "write" -> WriteFanficScreen(
                currentUser = user,
                onPublished = { currentScreen = "list" }
            )
            "profile" -> ProfileScreen(user = user)
        }
    }
}