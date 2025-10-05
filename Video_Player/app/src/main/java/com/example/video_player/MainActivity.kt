package com.example.video_player

import android.net.Uri
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.MediaController
import android.widget.VideoView
import com.example.video_player.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)


        // find VideoView
        val videoView = findViewById<VideoView>(R.id.testView)

        // creat  videoView
        val mediaController = MediaController(this)
        mediaController.setAnchorView(videoView)

        // define path
        val uri: Uri = Uri.parse("android.resource://" + packageName + "/raw/test")

        // set VideoView
        videoView.setMediaController(mediaController)
        videoView.setVideoURI(uri)

        //  play
        videoView.requestFocus()
        videoView.start()

    }
}