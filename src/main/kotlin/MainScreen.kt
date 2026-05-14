import androidx.compose.runtime.*

@Composable
fun MainScreen() {
    var currentScreen by remember { mutableStateOf("login") }
    var currentUser by remember { mutableStateOf<User?>(null) }

    when (currentScreen) {
        "login" -> LoginScreen(
            onLogin = { user ->
                currentUser = user
                currentScreen = "home"
            },
            onGoRegister = { currentScreen = "register" }
        )
        "register" -> RegisterScreen(
            onRegistered = { currentScreen = "login" },
            onGoLogin = { currentScreen = "login" }
        )
        "home" -> HomeScreen(
            user = currentUser!!,
            onLogout = {
                currentUser = null
                currentScreen = "login"
            }
        )
    }
}