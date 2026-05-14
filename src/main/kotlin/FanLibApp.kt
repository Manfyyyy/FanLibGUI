import androidx.compose.ui.window.application
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.rememberWindowState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.ui.unit.dp

fun main() = application {
    loadData()
    Window(
        onCloseRequest = {
            saveData()
            exitApplication()
        },
        title = "FanLib",
        state = rememberWindowState(width = 1200.dp, height = 800.dp)
    ) {
        MaterialTheme(colorScheme = darkColorScheme()) {
            MainScreen()
        }
    }
}