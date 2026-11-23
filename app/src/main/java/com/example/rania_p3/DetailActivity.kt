package com.example.rania_p3

import android.content.Context
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.rania_p3.databinding.ActivityDetailBinding
import com.google.android.material.snackbar.Snackbar

// Sama seperti MessageActivity praktikum: menerima data lewat Intent extras.
class DetailActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { view, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }
        val title = intent.getStringExtra("title") ?: "Wellness Activity"
        val type = intent.getStringExtra("type") ?: "nutrition"
        binding.detailTitle.text = title
        binding.detailEmoji.text = intent.getStringExtra("emoji") ?: "🌿"
        binding.detailSubtitle.text = intent.getStringExtra("subtitle") ?: ""
        binding.detailDescription.text = intent.getStringExtra("detail") ?: ""
        binding.detailInfo.text = intent.getStringExtra("info") ?: ""
        binding.detailBack.setOnClickListener { finish() }
        binding.detailDone.text = when (type) {
            "workout" -> "Mark Workout Done ✓"
            "habit" -> "Back to Wellnest ✓"
            else -> "Mark Healthy Meal ✓"
        }
        binding.detailDone.setOnClickListener {
            // Healthy Habits tab hanya menampilkan tips, tidak mengubah healthyMeal.
            if (type == "habit") {
                finish()
                return@setOnClickListener
            }
            val key = if (type == "workout") "workout" else "healthyMeal"
            val prefs = getSharedPreferences("wellnest_pref", Context.MODE_PRIVATE)
            prefs.edit().putBoolean(key, true).apply()
            binding.detailDone.isEnabled = false
            binding.detailDone.text = "Completed ✓"
            Snackbar.make(binding.root, "$title has been added to today's progress!", Snackbar.LENGTH_LONG)
                .setAction("OK") { Toast.makeText(this, "Great job!", Toast.LENGTH_SHORT).show() }
                .show()
        }
    }
}
