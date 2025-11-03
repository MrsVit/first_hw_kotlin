package com.example.first_homework

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.first_homework.NumberAdapter

class MainActivity : AppCompatActivity() {

    private lateinit var adapter: NumberAdapter
    private var numbers: MutableList<Int> = mutableListOf()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // для восстановление после поворота
        if (savedInstanceState != null) {
            val size = savedInstanceState.getInt("size", 0)
            numbers = (0 until size).toMutableList()
        } else {
            numbers = mutableListOf()
        }

        adapter = NumberAdapter(numbers)

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)
        val columns = resources.getInteger(R.integer.grid_columns)
        recyclerView.layoutManager = GridLayoutManager(this, columns)
        recyclerView.adapter = adapter

        findViewById<View>(R.id.addButton).setOnClickListener {
            adapter.addItem()
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt("size", numbers.size)
    }
}