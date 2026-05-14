import java.io.File
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import kotlinx.serialization.encodeToString
import kotlinx.serialization.decodeFromString

@Serializable
data class AppData(
    val users: List<UserData>,
    val fanfics: List<FanficData>,
    val nextId: Int
)

@Serializable
data class UserData(val username: String, val password: String)

@Serializable
data class FanficData(
    val id: Int,
    val title: String,
    val fandom: String,
    val author: String,
    val text: String,
    val comments: List<CommentData>,
    val likes: Int
)

@Serializable
data class CommentData(val author: String, val text: String)

private val json = Json { prettyPrint = true }
private val saveFile = File("fanlib_data.json")

fun saveData() {
    val data = AppData(
        users = DataStore.users.map { UserData(it.username, it.password) },
        fanfics = DataStore.fanfics.map { f ->
            FanficData(f.id, f.title, f.fandom, f.author, f.text,
                f.comments.map { CommentData(it.author, it.text) }, f.likes)
        },
        nextId = DataStore.nextId
    )
    saveFile.writeText(json.encodeToString(data))
}

fun loadData() {
    if (!saveFile.exists()) return
    try {
        val data = json.decodeFromString<AppData>(saveFile.readText())
        DataStore.users.clear()
        DataStore.fanfics.clear()
        DataStore.users.addAll(data.users.map { User(it.username, it.password) })
        DataStore.fanfics.addAll(data.fanfics.map { f ->
            Fanfic(f.id, f.title, f.fandom, f.author, f.text,
                f.comments.map { Comment(it.author, it.text) }.toMutableList(), f.likes)
        })
        DataStore.nextId = data.nextId
    } catch (e: Exception) {
        println("Ошибка загрузки: ${e.message}")
    }
}