package com.example.multimediaapp

import android.os.Bundle
import android.widget.GridView
import androidx.activity.ComponentActivity
import com.example.multimedia.MediaAdapter

class MainActivity : ComponentActivity() {

    private lateinit var gridView: GridView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        gridView = findViewById(R.id.recyclerView)

        val items = listOf(
            MediaItem("Музыка 1", "sound1.mp3", MediaType.AUDIO),
            MediaItem("Музыка 2", "sound2.mp3", MediaType.AUDIO),
            MediaItem("Музыка 3", "sound3.mp3", MediaType.AUDIO),
            MediaItem("Музыка 4", "sound4.mp3", MediaType.AUDIO),
            MediaItem("Видео 1", "video1.mp4", MediaType.VIDEO),
            MediaItem("Видео 2", "video2.mp4", MediaType.VIDEO)
        )

        // Для GridView нужен адаптер типа BaseAdapter
        gridView.adapter = MediaAdapter(this, items)
    }
}
