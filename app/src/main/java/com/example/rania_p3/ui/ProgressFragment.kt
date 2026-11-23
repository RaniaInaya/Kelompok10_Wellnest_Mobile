package com.example.rania_p3.ui

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.rania_p3.databinding.FragmentProgressBinding
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class ProgressFragment : Fragment() {
    private var _binding: FragmentProgressBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, state: Bundle?): View {
        _binding = FragmentProgressBinding.inflate(inflater, container, false)
        return binding.root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val prefs = requireContext().getSharedPreferences("wellnest_pref", Context.MODE_PRIVATE)
        val today = SimpleDateFormat("yyyyMMdd", Locale.US).format(Date())
        if (prefs.getString("habitDate", "") != today) {
            prefs.edit().putString("habitDate", today)
                .putBoolean("healthyMeal", false).putBoolean("workout", false)
                .putBoolean("drinkWater", false).putBoolean("sleepEarly", false).apply()
        }
        binding.progressHealthy.isChecked = prefs.getBoolean("healthyMeal", false)
        binding.progressWorkout.isChecked = prefs.getBoolean("workout", false)
        binding.progressWater.isChecked = prefs.getBoolean("drinkWater", false)
        binding.progressSleep.isChecked = prefs.getBoolean("sleepEarly", false)

        binding.progressHealthy.setOnCheckedChangeListener { _, checked ->
            prefs.edit().putBoolean("healthyMeal", checked).apply()
            update()
        }
        binding.progressWorkout.setOnCheckedChangeListener { _, checked ->
            prefs.edit().putBoolean("workout", checked).apply()
            update()
        }
        binding.progressWater.setOnCheckedChangeListener { _, checked ->
            prefs.edit().putBoolean("drinkWater", checked).apply()
            update()
        }
        binding.progressSleep.setOnCheckedChangeListener { _, checked ->
            prefs.edit().putBoolean("sleepEarly", checked).apply()
            update()
        }
        update()
    }

    private fun update() {
        var count = 0
        if (binding.progressHealthy.isChecked) count++
        if (binding.progressWorkout.isChecked) count++
        if (binding.progressWater.isChecked) count++
        if (binding.progressSleep.isChecked) count++
        binding.progressNumber.text = "$count / 4 completed"
        binding.progressBar.progress = count * 25
        binding.progressMessage.text = if (count == 4) {
            "Amazing! You've completed your habits today. ♡"
        } else {
            "Small progress is still progress. Keep going! ♡"
        }
    }

    override fun onDestroyView() { _binding = null; super.onDestroyView() }
}
