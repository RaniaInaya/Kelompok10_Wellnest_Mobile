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
class ExploreWorkoutFragment : Fragment() {
    private var _binding: FragmentExploreListBinding? = null
    private val binding get() = _binding!!

    private val data = listOf(
        ExploreItem("Morning Stretch", "10 min • Light", "Peregangan ringan untuk membuka pagi dengan nyaman.", R.drawable.ill_workout, "🧘", "workout"),
        ExploreItem("Walking Time", "20 min • Cardio", "Jalan kaki dengan tempo sesuai kemampuan dan kebutuhan.", R.drawable.ill_steps, "🚶", "workout"),
        ExploreItem("Home Workout", "15 min • Strength", "Latihan ringan di rumah, termasuk squat dan wall push-up.", R.drawable.ill_workout, "🏋️", "workout"),
        ExploreItem("Relaxing Yoga", "20 min • Light", "Gerakan yoga sederhana dan latihan pernapasan.", R.drawable.ill_workout, "🌱", "workout"),
        ExploreItem("Dance Cardio", "15 min • Cardio", "Gerakan ringan mengikuti irama musik.", R.drawable.ill_steps, "💃", "workout"),
        ExploreItem("Full Body Move", "25 min • Strength", "Kombinasi latihan tubuh dengan jeda istirahat.", R.drawable.ill_workout, "💪", "workout")
    )

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?): View {
        _binding = FragmentExploreListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.exploreTitle.text = "Move at Your Pace"
        binding.exploreSubtitle.text = "Little movements, stronger habits"
        binding.exploreHero.setImageResource(R.drawable.ill_workout)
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
