package com.example.tes.presentation.home

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.tes.R

class ProductActivity : AppCompatActivity() {

    private lateinit var adapter: ProductAdapter
    private val viewModel: ProductViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_product)

        adapter = ProductAdapter(mutableListOf())
        val rv = findViewById<RecyclerView>(R.id.rvProduct)

        rv.layoutManager = LinearLayoutManager(this)
        rv.adapter = adapter

        viewModel.product.observe(this){
            adapter.updateItems(it)
        }

        rv.addOnScrollListener(
            object: RecyclerView.OnScrollListener(){
                override fun onScrolled(recyclerView: RecyclerView, dx: Int, dy: Int) {
                    val lm = rv.layoutManager as LinearLayoutManager
                    val total = lm.itemCount
                    val last = lm.findLastVisibleItemPosition()

                    if (last >= total - 2){
                        viewModel.loadMore()
                    }
                }
            }
        )
    }
}