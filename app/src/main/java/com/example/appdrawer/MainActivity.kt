package com.example.appdrawer

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    private lateinit var recyclerView: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.app_recycler_view)
        recyclerView.layoutManager = GridLayoutManager(this, 3) // 3 columns

        val apps = listOf(
            AppModel("Calculator", R.drawable.icon1, "com.example.pra1_cal"),
            AppModel("Dice Roller", R.drawable.icon2, "com.example.pra3_diceroller"),
            AppModel("Converter", R.drawable.icon3, "com.example.converter")
        )

        val adapter = AppAdapter(this, apps)
        recyclerView.adapter = adapter
    }
}
