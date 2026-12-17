package com.example.rania_p3.ui

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.rania_p3.FoodJournalActivity
import com.example.rania_p3.DetailActivity
import com.example.rania_p3.R
import com.example.rania_p3.adapter.WellnessAdapter
import com.example.rania_p3.data.WellnessItem
import com.example.rania_p3.databinding.FragmentCatalogBinding
import com.example.rania_p3.online.OnlineMealsActivity


class NutritionFragment : Fragment() {
    private var _binding: FragmentCatalogBinding? = null
    private val binding get() = _binding!!
    // Mengikuti MessageFragment di modul: data contoh ditulis dengan listOf.
    private val data = listOf(
        WellnessItem("Fruit Bowl", "Banana, strawberry, blueberry & granola", "Campuran buah segar dengan granola. Bisa menjadi pilihan sarapan ringan yang bervariasi.", "320 kcal (estimasi)", "🍓", "Breakfast"),
        WellnessItem("Oatmeal Bowl", "Oat, banana, chia seed & honey", "Oatmeal hangat dengan irisan pisang dan chia seed sebagai pilihan sarapan.", "250 kcal (estimasi)", "🥣", "Breakfast"),
        WellnessItem("Avocado Toast", "Whole-grain toast, egg & avocado", "Roti gandum dengan alpukat dan telur, cocok sebagai menu praktis.", "290 kcal (estimasi)", "🥑", "Breakfast"),
        WellnessItem("Grilled Chicken Salad", "Chicken, vegetables & avocado", "Salad sayuran segar dengan ayam panggang dan potongan alpukat.", "280 kcal (estimasi)", "🥗", "Lunch"),
        WellnessItem("Brown Rice Bowl", "Brown rice, tofu & vegetables", "Nasi merah dengan tahu dan sayuran beragam warna.", "410 kcal (estimasi)", "🍚", "Lunch"),
        WellnessItem("Vegetable Soup", "Carrot, broccoli & potatoes", "Sup sayuran hangat dengan beragam bahan yang mudah ditemukan.", "190 kcal (estimasi)", "🥦", "Dinner"),
        WellnessItem("Salmon Plate", "Salmon, greens & sweet potato", "Ikan panggang, sayuran hijau, dan ubi sebagai menu makan malam.", "430 kcal (estimasi)", "🐟", "Dinner")
    )

    override fun onCreateView(inflater: LayoutInflater, parent: ViewGroup?, state: Bundle?): View {
        _binding = FragmentCatalogBinding.inflate(inflater, parent, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        // MATERI BARU 7: tombol membuka fitur Room Food Journal.
        binding.btnFoodJournal.visibility = View.VISIBLE
        binding.btnFoodJournal.setOnClickListener {
            startActivity(Intent(requireContext(), FoodJournalActivity::class.java))
        }

        binding.btnOnlineMeals.visibility = View.VISIBLE

        binding.btnOnlineMeals.setOnClickListener {
            startActivity(
                Intent(
                    requireContext(),
                    OnlineMealsActivity::class.java
                )
            )
        }

        binding.catalogTitle.text = "Healthy Nutrition"
        binding.catalogSubtitle.text = "Eat well, feel good. Discover simple healthy meals."
        binding.catalogHero.setImageResource(R.drawable.ill_nutrition)
        binding.filterAll.text = "All"
        binding.filterOne.text = "Breakfast"
        binding.filterTwo.text = "Lunch"
        binding.filterThree.text = "Dinner"
        // MATERI MINGGU INI 1: ChipGroup. Pilihan aktif otomatis berpindah warna.
        binding.filterChipGroup.check(R.id.filterAll)
        showList(data)
        binding.filterChipGroup.setOnCheckedStateChangeListener { _, checkedIds ->
            val pilihan = if (checkedIds.isEmpty()) R.id.filterAll else checkedIds[0]
            val kategori = when (pilihan) {
                R.id.filterOne -> "Breakfast"
                R.id.filterTwo -> "Lunch"
                R.id.filterThree -> "Dinner"
                else -> "All"
            }
            showList(filterKategori(kategori))
        }
        binding.listWellness.setOnItemClickListener { _, _, position, _ ->
            val item = binding.listWellness.adapter.getItem(position) as WellnessItem
            openDetail(item)
        }
    }

    // Seperti latihan ListView: gunakan for + if untuk menentukan data yang tampil.
    private fun filterKategori(kategori: String): List<WellnessItem> {
        val hasil = mutableListOf<WellnessItem>()
        for (item in data) {
            if (kategori == "All" || item.category == kategori) {
                hasil.add(item)
            }
        }
        return hasil
    }

    private fun showList(items: List<WellnessItem>) {
        binding.listWellness.adapter = WellnessAdapter(requireContext(), items)
        binding.listCount.text = "${items.size} menu pilihan"
    }

    private fun openDetail(item: WellnessItem) {
        val pindah = Intent(requireContext(), DetailActivity::class.java)
        pindah.putExtra("title", item.title)
        pindah.putExtra("subtitle", item.subtitle)
        pindah.putExtra("detail", item.description)
        pindah.putExtra("info", item.info)
        pindah.putExtra("emoji", item.emoji)
        pindah.putExtra("type", "nutrition")
        startActivity(pindah)
    }
    override fun onDestroyView() { _binding = null; super.onDestroyView() }
}
