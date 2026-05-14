import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun RegisterScreen(onRegistered: () -> Unit, onGoLogin: () -> Unit) {
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var error by remember { mutableStateOf("") }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Card(modifier = Modifier.width(400.dp).padding(16.dp)) {
            Column(
                modifier = Modifier.padding(32.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text("Регистрация", fontSize = 32.sp)

                OutlinedTextField(
                    value = username,
                    onValueChange = { username = it },
                    label = { Text("Логин") },
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = password,
                    onValueChange = { password = it },
                    label = { Text("Пароль") },
                    visualTransformation = PasswordVisualTransformation(),
                    modifier = Modifier.fillMaxWidth()
                )

                if (error.isNotEmpty()) {
                    Text(error, color = MaterialTheme.colorScheme.error)
                }

                Button(
                    onClick = {
                        when {
                            username.isBlank() -> error = "Введи логин!"
                            password.isBlank() -> error = "Введи пароль!"
                            DataStore.users.any { it.username == username } ->
                                error = "Такой пользователь уже существует!"
                            else -> {
                                DataStore.users.add(User(username, password))
                                onRegistered()
                            }
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) { Text("Зарегистрироваться") }

                TextButton(onClick = onGoLogin) {
                    Text("Уже есть аккаунт? Войти")
                }
            }
        }
    }
}