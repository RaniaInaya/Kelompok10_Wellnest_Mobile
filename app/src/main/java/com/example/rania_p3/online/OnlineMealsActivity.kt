
package com.example.rania_p3.online

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.rania_p3.R
import com.example.rania_p3.data.api.RetrofitClient
import com.example.rania_p3.data.model.HealthyMeal
import com.example.rania_p3.databinding.ActivityOnlineMealsBinding
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch
import retrofit2.HttpException

class OnlineMealsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityOnlineMealsBinding

    private var allMeals: List<HealthyMeal> = emptyList()

    private val adapter = OnlineMealAdapter { meal ->
        startActivity(
            Intent(this, RecipeDetailActivity::class.java).apply {
                putExtra("title", meal.title)
                putExtra("category", meal.category)
                putExtra("description", meal.description)
                putExtra("emoji", meal.emoji)
                putExtra("calories", meal.calories)
                putExtra("servings", meal.servings)
                putExtra("prepMinutes", meal.prepMinutes)
                putExtra("cookMinutes", meal.cookMinutes)
                putExtra("difficulty", meal.difficulty)
                putExtra("ingredients", meal.ingredients)
                putExtra("instructions", meal.instructions)
                putExtra("tips", meal.tips)
                putExtra("allergens", meal.allergens)
                putExtra("storageNotes", meal.storageNotes)
            }
        )
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityOnlineMealsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Tombol kembali
        binding.btnBackOnline.setOnClickListener {
            finish()
        }

        // Menampilkan daftar resep
        binding.rvOnlineMeals.layoutManager =
            LinearLayoutManager(this)

        binding.rvOnlineMeals.adapter = adapter

        // Tombol coba lagi saat koneksi gagal
        binding.btnRetry.setOnClickListener {
            loadMeals()
        }

        // Tombol refresh data Supabase
        binding.btnRefreshMeals.setOnClickListener {
            loadMeals()
        }

        // Pencarian nama, deskripsi, dan bahan
        binding.etSearchMeals.addTextChangedListener(
            object : TextWatcher {

                override fun beforeTextChanged(
                    s: CharSequence?,
                    start: Int,
                    count: Int,
                    after: Int
                ) = Unit

                override fun onTextChanged(
                    s: CharSequence?,
                    start: Int,
                    before: Int,
                    count: Int
                ) {
                    applyFilters()
                }

                override fun afterTextChanged(
                    s: Editable?
                ) = Unit
            }
        )

        // Filter kategori resep
        binding.recipeChipGroup
            .setOnCheckedStateChangeListener { _, _ ->
                applyFilters()
            }

        binding.recipeChipGroup.check(R.id.chipAllRecipes)

        // Ambil resep pertama kali
        loadMeals()
    }

    private fun selectedCategory(): String {
        return when (binding.recipeChipGroup.checkedChipId) {
            R.id.chipBreakfastRecipes -> "Breakfast"
            R.id.chipLunchRecipes -> "Lunch"
            R.id.chipDinnerRecipes -> "Dinner"
            else -> "All"
        }
    }

    private fun applyFilters() {

        val query =
            binding.etSearchMeals.text.toString().trim()

        val category = selectedCategory()

        val filtered = allMeals.filter { meal ->

            val categoryMatch =
                category == "All" ||
                        meal.category == category

            val queryMatch =
                query.isEmpty() ||
                        meal.title.contains(
                            query,
                            ignoreCase = true
                        ) ||
                        meal.description.contains(
                            query,
                            ignoreCase = true
                        ) ||
                        meal.ingredients.contains(
                            query,
                            ignoreCase = true
                        )

            categoryMatch && queryMatch
        }

        adapter.updateMeals(filtered)

        binding.tvOnlineStatus.text =
            if (allMeals.isEmpty()) {
                "Belum ada resep online."
            } else if (filtered.isEmpty()) {
                "Tidak ada resep yang cocok. Coba kata kunci atau kategori lain."
            } else {
                "${filtered.size} dari ${allMeals.size} resep online"
            }
    }

    private fun loadMeals() {

        binding.progressMeals.visibility = View.VISIBLE
        binding.btnRetry.visibility = View.GONE
        binding.btnRefreshMeals.isEnabled = false

        binding.tvOnlineStatus.text =
            "Memuat resep dari Supabase..."

        lifecycleScope.launch {
            try {

                // Mengambil data dari Supabase
                allMeals = RetrofitClient.service.getMeals(
                    RetrofitClient.API_KEY
                )

                // Menampilkan hasilnya
                applyFilters()

            } catch (e: CancellationException) {
                throw e

            } catch (e: HttpException) {

                binding.tvOnlineStatus.text =
                    "Gagal memuat: HTTP ${e.code()}"

                binding.btnRetry.visibility = View.VISIBLE

            } catch (e: Exception) {

                binding.tvOnlineStatus.text =
                    "Koneksi gagal. Periksa internet dan konfigurasi Supabase."

                binding.btnRetry.visibility = View.VISIBLE

            } finally {

                binding.progressMeals.visibility = View.GONE
                binding.btnRefreshMeals.isEnabled = true
            }
        }
    }
}
