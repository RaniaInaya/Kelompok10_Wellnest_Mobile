
package com.example.rania_p3.online

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.rania_p3.databinding.ActivityRecipeDetailBinding

class RecipeDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRecipeDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityRecipeDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Tombol kembali
        binding.btnBackRecipe.setOnClickListener {
            finish()
        }

        // Informasi utama resep
        binding.tvRecipeEmoji.text =
            intent.getStringExtra("emoji") ?: "🥗"

        binding.tvRecipeTitle.text =
            intent.getStringExtra("title") ?: "Resep Wellnest"

        binding.tvRecipeCategory.text =
            intent.getStringExtra("category") ?: ""

        binding.tvRecipeDescription.text =
            intent.getStringExtra("description") ?: ""

        // Kalori dan jumlah porsi
        binding.tvRecipeSummary.text =
            "±${intent.getIntExtra("calories", 0)} kcal/porsi" +
                    " • ${intent.getIntExtra("servings", 1)} porsi"

        // Waktu persiapan dan memasak
        binding.tvRecipeTime.text =
            "Persiapan ${intent.getIntExtra("prepMinutes", 0)} menit" +
                    " • Memasak ${intent.getIntExtra("cookMinutes", 0)} menit" +
                    " • ${intent.getStringExtra("difficulty") ?: "Easy"}"

        // Bahan-bahan dan takaran
        binding.tvRecipeIngredients.text =
            intent.getStringExtra("ingredients") ?: "-"

        // Langkah membuat resep
        binding.tvRecipeInstructions.text =
            intent.getStringExtra("instructions") ?: "-"

        // Tips, alergen dan penyimpanan
        binding.tvRecipeTips.text =
            intent.getStringExtra("tips") ?: "-"

        binding.tvRecipeAllergens.text =
            intent.getStringExtra("allergens") ?: "-"

        binding.tvRecipeStorage.text =
            intent.getStringExtra("storageNotes") ?: "-"
    }
}
