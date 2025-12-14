package com.flingo.integration_test.data.repository

import com.flingo.integration_test.data.model.VideoItem

class VideoRepository {
    // Big Buck Bunny video URL (public test video)
    private val bigBuckBunnyUrl = "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/BigBuckBunny.mp4"

    suspend fun getVideos(): List<VideoItem> {
        return listOf(
            VideoItem(
                id = "1",
                title = "Big Buck Bunny - Episode 1",
                description = "A large and lovable rabbit deals with three tiny bullies",
                thumbnailUrl = "https://peach.blender.org/wp-content/uploads/title_anouncement.jpg",
                videoUrl = bigBuckBunnyUrl
            ),
            VideoItem(
                id = "2",
                title = "Big Buck Bunny - Episode 2",
                description = "The adventures continue in this classic animation",
                thumbnailUrl = "https://peach.blender.org/wp-content/uploads/title_anouncement.jpg",
                videoUrl = bigBuckBunnyUrl
            ),
            VideoItem(
                id = "3",
                title = "Big Buck Bunny - Episode 3",
                description = "More fun with Big Buck Bunny and friends",
                thumbnailUrl = "https://peach.blender.org/wp-content/uploads/title_anouncement.jpg",
                videoUrl = bigBuckBunnyUrl
            ),
            VideoItem(
                id = "4",
                title = "Big Buck Bunny - Episode 4",
                description = "The final chapter of this amazing story",
                thumbnailUrl = "https://peach.blender.org/wp-content/uploads/title_anouncement.jpg",
                videoUrl = bigBuckBunnyUrl
            ),
            VideoItem(
                id = "5",
                title = "Big Buck Bunny - Special",
                description = "A special edition of Big Buck Bunny",
                thumbnailUrl = "https://peach.blender.org/wp-content/uploads/title_anouncement.jpg",
                videoUrl = bigBuckBunnyUrl
            )
        )
    }
}

