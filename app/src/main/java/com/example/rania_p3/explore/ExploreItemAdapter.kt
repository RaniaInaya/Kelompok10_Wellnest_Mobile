package com.example.rania_p3.explore

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.rania_p3.databinding.ItemExploreBinding

// MATERI BARU 6: sama pola ProductAdapter dengan ViewHolder + ViewBinding.
class ExploreItemAdapter(
    private val items: List<ExploreItem>,
    private val onItemClick: (ExploreItem) -> Unit
) : RecyclerView.Adapter<ExploreItemAdapter.ExploreViewHolder>() {

    inner class ExploreViewHolder(val binding: ItemExploreBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ExploreViewHolder {
        val binding = ItemExploreBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ExploreViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ExploreViewHolder, position: Int) {
        val item = items[position]
        with(holder.binding) {
            tvExploreName.text = item.name
            tvExploreInfo.text = item.info
            tvExploreEmoji.text = item.emoji
            // Praktikum menggunakan Glide untuk gambar URL.
            // Di Wellnest, Glide memuat gambar drawable lokal supaya offline.
            Glide.with(holder.itemView.context)
                .load(item.imageRes)
                .into(imgExplore)
            root.setOnClickListener { onItemClick(item) }
        }
    }

    override fun getItemCount(): Int = items.size
}
