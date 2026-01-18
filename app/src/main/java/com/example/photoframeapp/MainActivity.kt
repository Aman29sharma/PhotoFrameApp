package com.example.photoframeapp

import android.os.Bundle
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    var currentIndex = 0
    lateinit var image: ImageView

    // Image IDs array
    val imageIds = arrayOf(
        R.id.pic0,
        R.id.pic1,
        R.id.pic3,
        R.id.pic4
    )

    var names = arrayOf("Virat Kohli", "Rohit Sharma", "Hardik Pandya", "KL Rahul")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        supportActionBar?.hide()

        val prev = findViewById<ImageButton>(R.id.imgPrev)
        val next = findViewById<ImageButton>(R.id.imgNext)
        val text = findViewById<TextView>(R.id.textView2)

        prev.setOnClickListener {
            // Hide current image
            image = findViewById(imageIds[currentIndex])
            image.alpha = 0f

            // Move to previous image
            currentIndex = if (currentIndex - 1 < 0) {
                imageIds.size - 1
            } else {
                currentIndex - 1
            }

            // Show previous image
            image = findViewById(imageIds[currentIndex])
            image.alpha = 1f

            // Update text
            text.text = names[currentIndex]
        }

        next.setOnClickListener {
            // Hide current image
            image = findViewById(imageIds[currentIndex])
            image.alpha = 0f

            // Move to next image
            currentIndex = if (currentIndex + 1 >= imageIds.size) {
                0
            } else {
                currentIndex + 1
            }

            // Show next image
            image = findViewById(imageIds[currentIndex])
            image.alpha = 1f

            // Update text
            text.text = names[currentIndex]
        }
    }
}