package com.example.rania_p3.ui

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.rania_p3.DetailActivity
import com.example.rania_p3.R
import com.example.rania_p3.adapter.WellnessAdapter
import com.example.rania_p3.data.WellnessItem
import com.example.rania_p3.databinding.FragmentCatalogBinding
import com.example.rania_p3.WorkoutHistoryActivity

class WorkoutFragment : Fragment() {
    private var _binding: FragmentCatalogBinding? = null
    private val binding get() = _binding!!
    // Mengikuti MessageFragment di modul: data contoh ditulis dengan listOf.
    private val data = listOf(
        WellnessItem("Morning Stretch", "Easy stretching • 10 mins", "Gerakan peregangan sederhana untuk memulai aktivitas pagi. Lakukan perlahan sesuai kenyamanan.", "10 minutes", "🧘", "Light"),
        WellnessItem("Home Workout", "Bodyweight movement • 15 mins", "Gerakan ringan di rumah tanpa alat berat seperti squat dan wall push-up.", "15 minutes", "🏋️", "Strength"),
        WellnessItem("Yoga for Relaxation", "Breathing & stretching • 20 mins", "Rangkaian gerakan yoga ringan dan latihan pernapasan untuk relaksasi.", "20 minutes", "🌱", "Light"),
        WellnessItem("Walking Time", "Walk at your own pace • 20 mins", "Jalan kaki dengan intensitas yang nyaman di sekitar rumah atau taman.", "20 minutes", "🚶", "Cardio"),
        WellnessItem("Dance Cardio", "Fun movement • 15 mins", "Gerakan kardio sederhana mengikuti musik favorit, sesuai kemampuan tubuh.", "15 minutes", "💃", "Cardio"),
        WellnessItem("Full Body Workout", "Simple strength routine • 25 mins", "Latihan seluruh tubuh dengan kombinasi gerakan ringan dan istirahat cukup.", "25 minutes", "💪", "Strength"),
        WellnessItem("Evening Cooldown", "Gentle movement • 10 mins", "Peregangan perlahan untuk menutup aktivitas harian.", "10 minutes", "🌙", "Light")
    )

    override fun onCreateView(inflater: LayoutInflater, parent: ViewGroup?, state: Bundle?): View {
        _binding = FragmentCatalogBinding.inflate(inflater, parent, false)
        return binding.root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        binding.catalogTitle.text = "Move Today, Be Stronger"
        binding.catalogSubtitle.text = "Small steps, big changes. Choose your movement."
        binding.catalogHero.setImageResource(R.drawable.ill_workout)
        binding.filterAll.text = "All"
        binding.filterOne.text = "Light"
        binding.filterTwo.text = "Cardio"
        binding.filterThree.text = "Strength"

        // MATERI MINGGU INI 1: ChipGroup. Pilihan aktif otomatis berpindah warna.
        binding.filterChipGroup.check(R.id.filterAll)
        showList(data)

        binding.filterChipGroup.setOnCheckedStateChangeListener { _, checkedIds ->
            val pilihan = if (checkedIds.isEmpty()) R.id.filterAll else checkedIds[0]
            val kategori = when (pilihan) {
                R.id.filterOne -> "Light"
                R.id.filterTwo -> "Cardio"
                R.id.filterThree -> "Strength"
                else -> "All"
            }

            showList(filterKategori(kategori))
        }

        binding.listWellness.setOnItemClickListener { _, _, position, _ ->
            val item = binding.listWellness.adapter.getItem(position) as WellnessItem

            val pindah = Intent(requireContext(), DetailActivity::class.java)

            pindah.putExtra("title", item.title)
            pindah.putExtra("subtitle", item.subtitle)
            pindah.putExtra("detail", item.description)
            pindah.putExtra("info", item.info)
            pindah.putExtra("emoji", item.emoji)
            pindah.putExtra("type", "workout")

            startActivity(pindah)
        }

        binding.btnWorkoutHistory.visibility = View.VISIBLE

        binding.btnWorkoutHistory.setOnClickListener {
            startActivity(
                Intent(
                    requireContext(),
                    WorkoutHistoryActivity::class.java
                )
            )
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
        binding.listCount.text = "${items.size} aktivitas pilihan"
    }

    override fun onDestroyView() {
        _binding = null;
        super.onDestroyView()
    }
}
