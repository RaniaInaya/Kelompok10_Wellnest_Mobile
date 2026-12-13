package com.example.rania_p3

import android.content.Context
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.rania_p3.databinding.ActivityDetailBinding
import com.google.android.material.snackbar.Snackbar
import androidx.lifecycle.lifecycleScope
import com.example.rania_p3.journal.data.AppDatabase
import com.example.rania_p3.journal.data.WorkoutHistoryEntity
import kotlinx.coroutines.launch
import android.content.Intent
import android.view.View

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

        binding.detailBack.setOnClickListener {
            finish()
        }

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
            } else if (type == "workout") {
                saveWorkoutHistory(title)
                return@setOnClickListener
            }

            val key = if (type == "workout") "workout" else "healthyMeal"
            val prefs = getSharedPreferences("wellnest_pref", Context.MODE_PRIVATE)
            prefs.edit().putBoolean(key, true).apply()

            binding.detailDone.isEnabled = false
            binding.detailDone.text = "Completed ✓"

            Snackbar.make(
                binding.root,
                "$title has been added to today's progress!",
                Snackbar.LENGTH_LONG).setAction("OK") {
                    Toast.makeText(
                        this,
                        "Great job!",
                        Toast.LENGTH_SHORT).show()
                }.show()
        }

        binding.btnWorkoutTutorial.visibility =
            if (type == "workout") View.VISIBLE else View.GONE

        binding.btnWorkoutTutorial.setOnClickListener {
            val intent = Intent(
                this,
                WorkoutWebViewActivity::class.java
            )

            intent.putExtra("workoutTitle", title)
            startActivity(intent)
        }

    }

    private fun saveWorkoutHistory(title: String) {
        // Mengambil durasi dari informasi aktivitas,
        // misalnya "10 minutes" atau "15 min • Strength".
        val info = intent.getStringExtra("info").orEmpty()

        val durationMinutes = Regex(
            """(\d+)\s*(?:minutes?|mins?)\b""",
            RegexOption.IGNORE_CASE
        ).find(info)
            ?.groupValues?.get(1)
            ?.toIntOrNull() ?: 0

        binding.detailDone.isEnabled = false

        lifecycleScope.launch {
            try {
                val database = AppDatabase.getInstance(
                    this@DetailActivity
                )

                // Menyimpan nama, durasi, dan waktu aktivitas.
                database.workoutHistoryDao().insert(
                    WorkoutHistoryEntity(
                        title = title,
                        durationMinutes = durationMinutes
                    )
                )

                // Mempertahankan progress workout asli.
                val prefs = getSharedPreferences(
                    "wellnest_pref",
                    Context.MODE_PRIVATE
                )

                prefs.edit()
                    .putBoolean("workout", true)
                    .apply()

                binding.detailDone.text = "Completed ✓"

                Snackbar.make(
                    binding.root,
                    "$title berhasil disimpan ke riwayat!",
                    Snackbar.LENGTH_LONG
                ).show()


            } catch (e: Exception) {
                binding.detailDone.isEnabled = true

                Toast.makeText(
                    this@DetailActivity,
                    "Gagal menyimpan riwayat workout",
                    Toast.LENGTH_SHORT
                ).show()
            }

        }
    }
}
