package com.example.rania_p3

import android.os.Bundle
import android.view.View
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.rania_p3.databinding.ActivityWorkoutHistoryBinding
import com.example.rania_p3.journal.data.AppDatabase
import com.example.rania_p3.journal.data.WorkoutHistoryEntity
import com.google.android.material.card.MaterialCardView
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class WorkoutHistoryActivity : AppCompatActivity() {

    private lateinit var binding: ActivityWorkoutHistoryBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityWorkoutHistoryBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnBackHistory.setOnClickListener {
            finish()
        }

        loadWorkoutHistory()
    }

    private fun loadWorkoutHistory() {
        lifecycleScope.launch {
            try {
                val database = AppDatabase.getInstance(
                    this@WorkoutHistoryActivity
                )

                val history = database
                    .workoutHistoryDao()
                    .getAll()

                binding.historyContainer.removeAllViews()

                binding.tvEmptyHistory.visibility =
                    if (history.isEmpty()) {
                        View.VISIBLE
                    } else {
                        View.GONE
                    }

                history.forEach { workout ->
                    addHistoryItem(workout)
                }

            } catch (e: Exception) {
                Toast.makeText(
                    this@WorkoutHistoryActivity,
                    "Gagal memuat riwayat workout",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    private fun addHistoryItem(
        workout: WorkoutHistoryEntity
    ) {
        val density = resources.displayMetrics.density

        val card = MaterialCardView(this).apply {
            radius = 16 * density
            cardElevation = 2 * density
            setCardBackgroundColor(
                getColor(R.color.panel)
            )
        }

        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            val padding = (16 * density).toInt()
            setPadding(padding, padding, padding, padding)
        }

        val title = TextView(this).apply {
            text = "✓ ${workout.title}"
            textSize = 16f
            setTextColor(
                getColor(R.color.ink)
            )
        }

        val formattedDate = SimpleDateFormat(
            "dd MMM yyyy, HH:mm",
            Locale("id", "ID")
        ).format(Date(workout.completedAt))

        val durationText =
            if (workout.durationMinutes > 0) {
                "${workout.durationMinutes} menit"
            } else {
                "Durasi tidak tersedia"
            }

        val detail = TextView(this).apply {
            text = "$durationText  •  $formattedDate"
            textSize = 13f
            setTextColor(
                getColor(R.color.muted)
            )
        }

        content.addView(title)
        content.addView(detail)
        card.addView(content)

        val params = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        ).apply {
            bottomMargin = (12 * density).toInt()
        }

        binding.historyContainer.addView(card, params)
    }
}
