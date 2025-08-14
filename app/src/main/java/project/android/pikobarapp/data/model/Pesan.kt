package project.android.pikobarapp.data.model

enum class IconType {
    DEFAULT,
}

data class Pesan(
    val id: Int,
    val title: String,
    val content: String,
    val date: String,
    val isUnread: Boolean,
    val iconType: IconType = IconType.DEFAULT
)
