package com.example.rania_p3.journal

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.rania_p3.databinding.FragmentFoodJournalBinding
import com.example.rania_p3.journal.data.AppDatabase
import com.example.rania_p3.journal.data.MealEntity
import kotlinx.coroutines.launch

// MATERI BARU 7: sama seperti NoteFragment pada modul: RecyclerView, FAB dan DAO.
class FoodJournalFragment : Fragment() {
    private var _binding: FragmentFoodJournalBinding? = null
    private val binding get() = _binding!!
    private lateinit var db: AppDatabase
    private lateinit var adapter: MealJournalAdapter
    private val meals = mutableListOf<MealEntity>()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFoodJournalBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        (requireActivity() as AppCompatActivity).setSupportActionBar(binding.toolbar)
        (requireActivity() as AppCompatActivity).supportActionBar?.apply {
            title = "Food Journal"
            setDisplayHomeAsUpEnabled(true)
        }

        db = AppDatabase.getInstance(requireContext())
        adapter = MealJournalAdapter(
            meals = meals,
            onEdit = { meal -> editMeal(meal) },
            onDelete = { meal -> deleteMeal(meal) }
        )

        binding.rvMeals.layoutManager = LinearLayoutManager(requireContext())
        binding.rvMeals.adapter = adapter
        binding.fabAddMeal.setOnClickListener {
            startActivity(Intent(requireContext(), MealFormActivity::class.java))
        }
    }

    // Setelah kembali dari Form, daftar dibaca ulang dari database Room.
    override fun onResume() {
        super.onResume()
        if (_binding != null) fetchMeals()
    }

    private fun fetchMeals() {
        viewLifecycleOwner.lifecycleScope.launch {
            val result = db.mealDao().getAll()
            if (_binding == null) return@launch
            meals.clear()
            meals.addAll(result)
            adapter.notifyDataSetChanged()
            binding.tvMealCount.text = "${meals.size} catatan tersimpan"
            binding.tvEmptyMeals.visibility = if (meals.isEmpty()) View.VISIBLE else View.GONE
        }
    }

    private fun editMeal(meal: MealEntity) {
        val intent = Intent(
            requireContext(),
            MealFormActivity::class.java
        )

        intent.putExtra("mealId", meal.id)
        startActivity(intent)
    }

    private fun deleteMeal(meal: MealEntity) {
        viewLifecycleOwner.lifecycleScope.launch {
            db.mealDao().delete(meal)
            fetchMeals()
        }
    }

    override fun onDestroyView() {
        binding.rvMeals.adapter = null
        _binding = null
        super.onDestroyView()
    }
}
