package com.example.mobileprogfinalproject

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        findViewById<TextView>(R.id.tvPostId).text =
            "Post ID: ${intent.getIntExtra("postId", 0)}"

        findViewById<TextView>(R.id.tvId).text =
            "ID: ${intent.getIntExtra("id", 0)}"

        findViewById<TextView>(R.id.tvName).text =
            "Name: ${intent.getStringExtra("name")}"

        findViewById<TextView>(R.id.tvEmail).text =
            "Email: ${intent.getStringExtra("email")}"

        findViewById<TextView>(R.id.tvBody).text =
            "Body:\n${intent.getStringExtra("body")}"
    }
}
