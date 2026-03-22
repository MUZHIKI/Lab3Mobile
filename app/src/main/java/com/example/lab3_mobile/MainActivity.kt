package com.example.lab3_mobile

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: TipAdapter
    private val tipsList = mutableListOf<Tip>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        loadTipsFromResources()

        adapter = TipAdapter(tipsList) { tip ->
            val intent = Intent(this, DetailActivity::class.java).apply {
                putExtra("day", tip.dayNumber)
                putExtra("title", tip.title)
                putExtra("shortDescription", tip.shortDescription)
                putExtra("fullDescription", tip.fullDescription)
                putExtra("imageResId", tip.imageResId)
            }
            startActivity(intent)
        }
        recyclerView.adapter = adapter
    }

    private fun loadTipsFromResources() {
        val titles = resources.getStringArray(R.array.tip_titles)
        val shortDescs = resources.getStringArray(R.array.tip_short_descriptions)
        val fullDescs = resources.getStringArray(R.array.tip_full_descriptions)

        // Image resources are predefined as ic_tip_01 ... ic_tip_30
        for (i in 1..30) {
            val imageResId = resources.getIdentifier("ic_tip_${String.format("%02d", i)}", "drawable", packageName)
            tipsList.add(
                Tip(
                    dayNumber = i,
                    title = titles[i - 1],
                    shortDescription = shortDescs[i - 1],
                    fullDescription = fullDescs[i - 1],
                    imageResId = imageResId
                )
            )
        }
    }
}