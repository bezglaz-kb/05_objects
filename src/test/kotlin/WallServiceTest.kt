import org.junit.Assert.*
import org.junit.Test
import org.junit.Before

class WallServiceTest {
    @Before
    fun clearBeforeTest() {
        WallService.clear()
    }

    @Test
    fun createCommentTrue() {
        val post1 = Post(
            id = 0,
            ownerId = 1,
            fromId = 2,
            date = 20260608,
            text = "createCommentTrue",
            likes = Likes()
        )
        val addedPost = WallService.add(post1)
        val comment = Comment(1,2,20260609,"AFFTOR JJOT")
        val result = WallService.createComment(addedPost.id,comment)
        assertEquals(comment,result)
    }

    @Test(expected = PostNotFoundException::class)
    fun createCommentFalse() {
        val comment = Comment(1,2,20260609,"AFFTOR NE JJOT")
        val result = WallService.createComment(99,comment)
    }

    @Test
    fun addPostWithAttachnents() {
        val attachmentsArray = arrayOf(
            AudioAttachment (Audio(1,2,"Prodigy","Firestarter",300)),
            StickerAttachment (Sticker(1,2,"url",true))
        )
        val post = Post(
            0,1,2,22,"Post with audio & sticker", likes = Likes(), attachments = attachmentsArray
        )
        val result = WallService.add(post)
        assertEquals(2,result.attachments.size)
        assertEquals("audio",result.attachments[0].type)
        assertEquals("sticker",result.attachments[1].type)
    }

    @Test
    fun addPostNullComment() {
        val post1 = Post(
            id = 0,
            ownerId = 1,
            fromId = 1,
            date = 20260608,
            text = "Today",
            comments = null,
            likes = Likes()
        )

        val createdPost = WallService.add(post1)
        assertNotEquals(0, createdPost.id)
    }

    @Test
    fun updatePostNullComment() {
        val originalPost = WallService.add(
            Post(0,1,1,16,"Текст поста", likes = Likes())
        )
        assertNotNull(originalPost.comments)

        val updatePost = originalPost.copy(text = "Новый текст поста", comments = null)
        val isUpdated = WallService.update(updatePost)
        assertTrue(isUpdated)
    }

    @Test
    fun addPost() {
        val post1 = Post(
            id = 0,
            ownerId = 1,
            fromId = 1,
            date = 20260608,
            text = "Today",
            comments = Comments(),
            likes = Likes()
        )

        val createdPost = WallService.add(post1)
        assertNotEquals(0, createdPost.id)
    }

    @Test
    fun updatePostTrue() {
        val originalPost = Post(
            id = 0,
            ownerId = 1,
            fromId = 1,
            date = 20260608,
            text = "Today",
            comments = Comments(),
            likes = Likes()
        )
        val addedPost = WallService.add(originalPost)

        val updatePost = Post(
            id = 1,
            ownerId = 1,
            fromId = 1,
            date = 20260608,
            text = "Tomorrow",
            comments = Comments(),
            likes = Likes()
        )
        val result = WallService.update(updatePost)

        assertTrue(result)
    }

    @Test
    fun updatePostFalse() {
        val originalPost = Post(
            id = 0,
            ownerId = 1,
            fromId = 1,
            date = 20260608,
            text = "Today",
            comments = Comments(),
            likes = Likes()
        )
        val addedPost = WallService.add(originalPost)

        val updatePost = Post(
            id = 999,
            ownerId = 1,
            fromId = 1,
            date = 20260608,
            text = "Tomorrow",
            comments = Comments(),
            likes = Likes()
        )
        val result = WallService.update(updatePost)

        assertFalse(result)
    }
}