package com.example.rania_p3.explore

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import com.example.rania_p3.DetailActivity
import com.example.rania_p3.R
import com.example.rania_p3.databinding.FragmentExploreListBinding

// MATERI BARU 5 & 6: konten tab dan RecyclerView mengikuti TabCFragment modul.
class ExploreNutritionFragment : Fragment() {
    private var _binding: FragmentExploreListBinding? = null
    private val binding get() = _binding!!

    private val data = listOf(
        ExploreItem("Fruit & Granola Bowl", "320 kcal • Breakfast", "Semangkuk buah, yoghurt, dan granola. Kalori merupakan estimasi porsi.", R.drawable.ill_nutrition, "🍓", "nutrition"),
        ExploreItem("Oatmeal Banana", "250 kcal • Breakfast", "Oatmeal, pisang dan chia seed sebagai inspirasi sarapan praktis.", R.drawable.ill_nutrition, "🥣", "nutrition"),
        ExploreItem("Avocado Toast", "290 kcal • Breakfast", "Roti gandum dan alpukat, bisa disajikan bersama telur.", R.drawable.ill_nutrition, "🥑", "nutrition"),
        ExploreItem("Chicken Salad", "280 kcal • Lunch", "Salad sayuran segar dengan ayam panggang.", R.drawable.ill_nutrition, "🥗", "nutrition"),
        ExploreItem("Brown Rice Bowl", "410 kcal • Lunch", "Nasi merah dengan tahu dan beragam sayuran.", R.drawable.ill_nutrition, "🍚", "nutrition"),
        ExploreItem("Vegetable Soup", "190 kcal • Dinner", "Sup hangat berisi sayuran sederhana.", R.drawable.ill_nutrition, "🥦", "nutrition")
    )

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?): View {
        _binding = FragmentExploreListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.exploreTitle.text = "Eat Well, Feel Good"
        binding.exploreSubtitle.text = "Healthy meal inspiration for every day"
        binding.exploreHero.setImageResource(R.drawable.ill_nutrition)
        binding.exploreCount.text = "${data.size} pilihan Wellnest"

        val itemAdapter = ExploreItemAdapter(data) { selectedItem ->
            val pindah = Intent(requireContext(), DetailActivity::class.java)
            pindah.putExtra("title", selectedItem.name)
            pindah.putExtra("subtitle", selectedItem.info)
            pindah.putExtra("detail", selectedItem.description)
            pindah.putExtra("info", selectedItem.info)
            pindah.putExtra("emoji", selectedItem.emoji)
            pindah.putExtra("type", selectedItem.type)
            startActivity(pindah)
        }
        // Persis pola praktikum: GridLayoutManager 2 kolom + adapter.
        binding.rvExplore.layoutManager = GridLayoutManager(requireContext(), 2)
        binding.rvExplore.adapter = itemAdapter
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
