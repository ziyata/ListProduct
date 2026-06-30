package com.example.tes.presentation.home

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.tes.data.Product
import com.example.tes.R

class ProductAdapter (private val items: MutableList<Product>):
        RecyclerView.Adapter<ProductAdapter.ViewHolder>() {

    inner class ViewHolder(view: View): RecyclerView.ViewHolder(view){
        val title = view.findViewById<TextView>(R.id.tvTitle)
        val image = view.findViewById<ImageView>(R.id.imgProduct)
        val desc = view.findViewById<TextView>(R.id.tvDesc)

    }

    override fun onCreateViewHolder(
        p0: ViewGroup,
        p1: Int
    ): ViewHolder {
        val view = LayoutInflater.from(p0.context)
            .inflate(R.layout.item_card, p0, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(p0: ViewHolder, p1: Int) {
        val item = items[p1]
        p0.title.text=item.title
        p0.desc.text=item.description
        Glide.with(p0.itemView)
            .load(item.imageUrl)
            .into(p0.image)
    }

    override fun getItemCount() = items.size

    fun updateItems(newItems: List<Product>) {
        items.clear()
        items.addAll(newItems)
        notifyDataSetChanged()
    }
}

