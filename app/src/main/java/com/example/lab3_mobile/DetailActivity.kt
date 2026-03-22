package com.example.lab3_mobile

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.lab3_mobile.R

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = getString(R.string.detail_title)

        val day = intent.getIntExtra("day", 0)
        val title = intent.getStringExtra("title") ?: ""
        val shortDescription = intent.getStringExtra("shortDescription") ?: ""
        val fullDescription = intent.getStringExtra("fullDescription") ?: ""
        val imageResId = intent.getIntExtra("imageResId", 0)

        findViewById<TextView>(R.id.tvDetailDay).text = getString(R.string.day_prefix, day)
        findViewById<TextView>(R.id.tvDetailTitle).text = title
        findViewById<TextView>(R.id.tvDetailShortDesc).text = shortDescription
        findViewById<TextView>(R.id.tvDetailFullDesc).text = fullDescription
        findViewById<ImageView>(R.id.ivDetailImage).setImageResource(imageResId)
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return true
    }
}