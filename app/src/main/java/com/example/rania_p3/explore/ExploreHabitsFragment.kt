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
class ExploreHabitsFragment : Fragment() {
    private var _binding: FragmentExploreListBinding? = null
    private val binding get() = _binding!!

    private val data = listOf(
        ExploreItem("Drink Water", "Daily reminder", "Minum air secara teratur sesuai kebutuhan tubuh.", R.drawable.ill_water, "💧", "habit"),
        ExploreItem("Sleep Routine", "Evening habit", "Buat jadwal tidur yang konsisten dan nyaman.", R.drawable.ill_sleep, "🌙", "habit"),
        ExploreItem("Daily Steps", "Move often", "Sempatkan berjalan atau bergerak di sela aktivitas.", R.drawable.ill_steps, "👟", "habit"),
        ExploreItem("Balanced Meals", "Food habit", "Kombinasikan sayuran, protein, dan sumber karbohidrat.", R.drawable.ill_nutrition, "🥗", "habit"),
        ExploreItem("Stretch Break", "Work or study", "Lakukan peregangan ringan setelah duduk lama.", R.drawable.ill_workout, "🧘", "habit"),
        ExploreItem("Habit Checklist", "Track your day", "Centang aktivitas sehat dan pantau progres di Home.", R.drawable.ill_habit, "✅", "habit")
    )

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?): View {
        _binding = FragmentExploreListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.exploreTitle.text = "Grow Every Day"
        binding.exploreSubtitle.text = "Small steps toward better routines"
        binding.exploreHero.setImageResource(R.drawable.ill_habit)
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
