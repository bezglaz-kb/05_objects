//  !!!!!!!!! ИНТЕРФЕЙС СО ВЛОЖЕНИНИЯМИ !!!!!!!!!!
interface Attachment {
    val type: String
}
// АУДИО ВЛОЖЕНИЯ
data class Audio (
    val id: Int,
    val ownerId: Int,
    val artist: String,
    val title: String,
    val duration: Int
)
data class AudioAttachment(val audio: Audio) : Attachment {
    override val type: String = "audio"
}
// ВИДЕО ВЛОЖЕНИЯ
data class Video (
    val id: Int,
    val ownerId: Int,
    val title: String,
    val description: String,
    val duration: Int
)
data class VideoAttachment(val video: Video) : Attachment {
    override val type: String = "video"
}
// ФАЙЛ ВО ВЛОЖЕНИЯХ
data class File (
    val id: Int,
    val ownerId: Int,
    val title: String,
    val size: Int,
    val ext: String // Расширение файла
)
data class FileAttachment(val file: File) : Attachment {
    override val type: String = "file"
}
// ГЕОМЕТКА ВО ВЛОЖЕНИЯХ
data class Geo (
    val type: String, //Тип места
    val latitude: Int,
    val longitude: Int
)
data class GeoAttachment(val geo: Geo) : Attachment {
    override val type: String = "geo"
}
// СТИКЕР ВО ВЛОЖЕНИЯХ
data class Sticker (
    val productId: Int,//Идентификатор набора
    val stickerId: Int,
    val animationUrl: String,
    val isAllowed: Boolean
)
data class StickerAttachment(val sticker: Sticker) : Attachment {
    override val type: String = "sticker"
}

data class Post (
    val id: Int,
    val ownerId: Int,
    val fromId: Int,
    val date: Int,
    val text: String,
    val canDelete: Boolean = true,
    val canEdit: Boolean = true,
    val isPinned: Boolean = false,
    val comments: Comments? = Comments(),
    val likes: Likes,
    val attachments: Array<Attachment> = emptyArray()
)

data class Comments (
    val count: Int = 0,
    val canPost: Boolean = true
)

data class Likes (
    val count: Int = 0,
    val canLike: Boolean = true
)

data class Comment (
    val id: Int,
    val fromId: Int,
    val date: Int,
    val text: String
)

class PostNotFoundException (message: String) : RuntimeException (message)

// !!!!!!!!!!!!!! WALLSERVICE !!!!!!!!!!!!!!
object WallService {
    private var posts = emptyArray<Post>()
    private var postId: Int = 0
    private var comments = emptyArray<Comment>()

    fun add(post: Post): Post {
        postId ++
        val postWithId = post.copy (id = postId)
        posts += postWithId
        return postWithId
    }

    fun update(post: Post): Boolean {
        for (index in posts.indices) {
            if (posts[index].id == post.id) {
                posts[index] = posts[index].copy(
                    fromId = post.fromId,
                    date = post.date,
                    text = post.text,
                    comments = post.comments,
                    likes = post.likes,
                    canDelete = post.canDelete,
                    canEdit = post.canEdit,
                    isPinned = post.isPinned,
                    attachments = post.attachments
                )
                return true
            }
        }
        return false
    }

    fun clear() {
        posts = emptyArray()
        postId = 0
    }

    fun createComment(postId: Int, comment: Comment): Comment {
        if (posts.any {it.id == postId}) {
            comments += comment
            return comment
        }
        throw PostNotFoundException("Post with id${postId} not found")
    }
}