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
import android.widget.AdapterView
import android.widget.ArrayAdapter
import androidx.core.widget.doAfterTextChanged
import android.app.DatePickerDialog
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

// MATERI BARU 7: sama seperti NoteFragment pada modul: RecyclerView, FAB dan DAO.
class FoodJournalFragment : Fragment() {
    private var _binding: FragmentFoodJournalBinding? = null
    private val binding get() = _binding!!
    private lateinit var db: AppDatabase
    private lateinit var adapter: MealJournalAdapter
    private val meals = mutableListOf<MealEntity>()

    private val allMeals = mutableListOf<MealEntity>()

    private val selectedDate = Calendar.getInstance()

    private var searchQuery = ""
    private var selectedCategory = "Semua kategori"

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

        binding.etSearchMeal.doAfterTextChanged { text ->
            searchQuery = text?.toString().orEmpty()
            applyFilters()
        }

        setupCategoryFilter()

        binding.spinnerMealCategory.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener {

                override fun onItemSelected(
                    parent: AdapterView<*>?,
                    view: View?,
                    position: Int,
                    id: Long
                ) {
                    selectedCategory = parent
                        ?.getItemAtPosition(position)
                        ?.toString()
                        ?: "Semua kategori"

                    applyFilters()
                }

                override fun onNothingSelected(
                    parent: AdapterView<*>?
                ) {
                    selectedCategory = "Semua kategori"
                    applyFilters()
                }
            }

        binding.btnSummaryDate.setOnClickListener {
            showSummaryDatePicker()
        }
    }

    // Setelah kembali dari Form, daftar dibaca ulang dari database Room.
    override fun onResume() {
        super.onResume()
        if (_binding != null) fetchMeals()
    }

    private fun setupCategoryFilter() {

        val categories = listOf("Semua kategori") +
                allMeals.map { it.category.trim() }
                    .filter { it.isNotEmpty() }
                    .distinct()
                    .sorted()

        val spinnerAdapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_item,
            categories
        )

        spinnerAdapter.setDropDownViewResource(
            android.R.layout.simple_spinner_dropdown_item
        )

        binding.spinnerMealCategory.adapter = spinnerAdapter

        val selectedIndex = categories.indexOf(selectedCategory)

        if (selectedIndex >= 0) {
            binding.spinnerMealCategory.setSelection(selectedIndex)
        } else {
            selectedCategory = "Semua kategori"
            binding.spinnerMealCategory.setSelection(0)
        }
    }

    private fun applyFilters() {

        if (_binding == null || !::adapter.isInitialized) return

        val filteredMeals = allMeals.filter { meal ->

            val matchesName = meal.mealName.contains(
                searchQuery.trim(),
                ignoreCase = true
            )

            val matchesCategory =
                selectedCategory == "Semua kategori" ||
                        meal.category.equals(
                            selectedCategory,
                            ignoreCase = true
                        )

            matchesName && matchesCategory
        }

        meals.clear()
        meals.addAll(filteredMeals)

        adapter.notifyDataSetChanged()

        binding.tvMealCount.text =
            "${meals.size} dari ${allMeals.size} catatan ditampilkan"

        binding.tvEmptyMeals.text =
            if (allMeals.isEmpty()) {
                "Belum ada catatan makanan.\n" +
                        "Tekan + untuk menyimpan menu pertamamu ♡"
            } else {
                "Tidak ada catatan yang sesuai dengan pencarian."
            }

        binding.tvEmptyMeals.visibility =
            if (meals.isEmpty()) View.VISIBLE else View.GONE
    }

    private fun showSummaryDatePicker() {

        val year = selectedDate.get(Calendar.YEAR)
        val month = selectedDate.get(Calendar.MONTH)
        val day = selectedDate.get(Calendar.DAY_OF_MONTH)

        DatePickerDialog(
            requireContext(),
            { _, selectedYear, selectedMonth, selectedDay ->

                selectedDate.set(
                    selectedYear,
                    selectedMonth,
                    selectedDay
                )

                updateDailySummary()
            },
            year,
            month,
            day
        ).show()
    }

    private fun updateDailySummary() {

        if (_binding == null) return

        // Menentukan awal tanggal yang dipilih.
        val startDate = selectedDate.clone() as Calendar

        startDate.set(Calendar.HOUR_OF_DAY, 0)
        startDate.set(Calendar.MINUTE, 0)
        startDate.set(Calendar.SECOND, 0)
        startDate.set(Calendar.MILLISECOND, 0)

        // Menentukan awal hari berikutnya.
        val endDate = startDate.clone() as Calendar
        endDate.add(Calendar.DAY_OF_MONTH, 1)

        // Mengambil catatan yang dibuat pada tanggal tersebut.
        val dailyMeals = allMeals.filter { meal ->
            meal.createdAt >= startDate.timeInMillis &&
                    meal.createdAt < endDate.timeInMillis
        }

        // Menghitung jumlah makanan dan total kalori.
        val mealCount = dailyMeals.size
        val totalCalories = dailyMeals.sumOf {
            it.calories.toLong()
        }

        // Menampilkan tanggal yang dipilih.
        val dateFormat = SimpleDateFormat(
            "dd MMMM yyyy",
            Locale("id", "ID")
        )

        binding.btnSummaryDate.text =
            dateFormat.format(startDate.time)

        // Menampilkan hasil perhitungan.
        binding.tvDailyMealCount.text = mealCount.toString()
        binding.tvDailyCalories.text = "$totalCalories kcal"
    }

    private fun fetchMeals() {
        viewLifecycleOwner.lifecycleScope.launch {

            val result = db.mealDao().getAll()

            if (_binding == null) return@launch

            allMeals.clear()
            allMeals.addAll(result)

            setupCategoryFilter()
            applyFilters()
            updateDailySummary()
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
