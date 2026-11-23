package com.example.rania_p3.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import com.example.rania_p3.data.WellnessItem
import com.example.rania_p3.databinding.ItemWellnessBinding

// Mengikuti pola MessageAdapter pada ZIP praktikum: ArrayAdapter + getView + ViewBinding.
class WellnessAdapter(context: Context, items: List<WellnessItem>) :
    ArrayAdapter<WellnessItem>(context, 0, items.toMutableList()) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val binding = ItemWellnessBinding.inflate(LayoutInflater.from(context), parent, false)
        val item = getItem(position)
        if (item != null) {
            binding.itemEmoji.text = item.emoji
            binding.itemTitle.text = item.title
            binding.itemSubtitle.text = item.subtitle
            binding.itemInfo.text = item.info
        }
        return binding.root
    }
}
