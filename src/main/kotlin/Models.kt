data class User(
    val username: String,
    val password: String
)

data class Comment(
    val author: String,
    val text: String
)

data class Fanfic(
    val id: Int,
    val title: String,
    val fandom: String,
    val author: String,
    val text: String,
    val comments: MutableList<Comment> = mutableListOf(),
    var likes: Int = 0
)

object DataStore {
    val users = mutableListOf<User>()
    val fanfics = mutableListOf<Fanfic>()
    var nextId = 1
}