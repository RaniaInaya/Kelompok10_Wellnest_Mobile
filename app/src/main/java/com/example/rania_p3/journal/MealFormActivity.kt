package com.example.rania_p3.journal

import android.os.Bundle
import android.view.MenuItem
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.example.rania_p3.databinding.ActivityMealFormBinding
import com.example.rania_p3.journal.data.AppDatabase
import com.example.rania_p3.journal.data.MealEntity
import kotlinx.coroutines.launch

// MATERI BARU 7: Form Room seperti NoteFormActivity pada praktikum.
class MealFormActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMealFormBinding
    private lateinit var db: AppDatabase

    private var mealId: Int = -1

    private var existingMeal: MealEntity? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMealFormBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { view, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }
        setSupportActionBar(binding.toolbar)
        supportActionBar?.apply {
            title = "Add Healthy Meal"
            setDisplayHomeAsUpEnabled(true)
        }

        db = AppDatabase.getInstance(this)

        mealId = intent.getIntExtra("mealId", -1)
        val isEdit = mealId != -1

        setSupportActionBar(binding.toolbar)
        supportActionBar?.apply {
            title = if (isEdit) "Edit Food Journal" else "Add Healthy Meal"
            setDisplayHomeAsUpEnabled(true)
        }

        binding.btnSaveMeal.text =
            if (isEdit) "Save Changes" else "Save Food Journal"

        if (isEdit) {
            binding.btnSaveMeal.isEnabled = false
            loadMealForEdit()
        }

        binding.btnSaveMeal.setOnClickListener { saveMeal() }

    }

    private fun loadMealForEdit() {
        lifecycleScope.launch {
            try {
                val meal = db.mealDao().getById(mealId)

                if (meal == null) {
                    Toast.makeText(
                        this@MealFormActivity,
                        "Catatan tidak ditemukan",
                        Toast.LENGTH_SHORT
                    ).show()
                    finish()
                    return@launch
                }

                existingMeal = meal

                binding.etMealName.setText(meal.mealName)
                binding.etMealCategory.setText(meal.category)
                binding.etMealCalories.setText(
                    meal.calories.toString()
                )
                binding.etMealNotes.setText(meal.notes)

                binding.btnSaveMeal.isEnabled = true

            } catch (e: Exception) {
                Toast.makeText(
                    this@MealFormActivity,
                    "Gagal memuat catatan",
                    Toast.LENGTH_SHORT
                ).show()
                finish()
            }
        }
    }

    private fun saveMeal() {
        val name = binding.etMealName.text?.toString()?.trim().orEmpty()
        val category = binding.etMealCategory.text?.toString()?.trim().orEmpty()
        val caloriesText = binding.etMealCalories.text?.toString()?.trim().orEmpty()
        val notes = binding.etMealNotes.text?.toString()?.trim().orEmpty()
        val calories = caloriesText.toIntOrNull()

        binding.layoutMealName.error = null
        binding.layoutMealCategory.error = null
        binding.layoutMealCalories.error = null
        if (name.isEmpty()) {
            binding.layoutMealName.error = "Nama makanan wajib diisi"
            return
        }
        if (category.isEmpty()) {
            binding.layoutMealCategory.error = "Kategori wajib diisi"
            return
        }
        if (calories == null || calories <= 0) {
            binding.layoutMealCalories.error = "Isi kalori dengan angka lebih dari 0"
            return
        }

        val oldMeal = existingMeal
        if (mealId != -1 && oldMeal == null) {
            Toast.makeText(
                this,
                "Data edit belum tersedia",
                Toast.LENGTH_SHORT
            ).show()
            return
        }

        binding.btnSaveMeal.isEnabled = false
        lifecycleScope.launch {
            try {
                if (oldMeal != null) {
                    db.mealDao().update(
                        oldMeal.copy(
                            mealName = name,
                            category = category,
                            calories = calories,
                            notes = notes
                        )
                    )

                    Toast.makeText(
                        this@MealFormActivity,
                        "Catatan berhasil diperbarui",
                        Toast.LENGTH_SHORT
                    ).show()

                } else {

                    // MATERI BARU 7: Menyimpan catatan makanan baru ke Room.
                    db.mealDao().insert(
                        MealEntity(
                            mealName = name,
                            category = category,
                            calories = calories,
                            notes = notes
                        )
                    )

                    Toast.makeText(
                        this@MealFormActivity,
                        "Catatan makanan disimpan",
                        Toast.LENGTH_SHORT
                    ).show()
                }

                finish()

            } catch (e: Exception) {
                binding.btnSaveMeal.isEnabled = true
                Toast.makeText(
                    this@MealFormActivity,
                    "Gagal menyimpan catatan",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            android.R.id.home -> { onBackPressedDispatcher.onBackPressed(); true }
            else -> super.onOptionsItemSelected(item)
        }
    }
}
