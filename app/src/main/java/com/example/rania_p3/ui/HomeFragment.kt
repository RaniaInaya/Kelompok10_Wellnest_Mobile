package com.example.rania_p3.ui

import android.content.Intent
import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.rania_p3.MainActivity
import com.example.rania_p3.TutorialNourishActivity
import com.example.rania_p3.ExploreActivity
import com.example.rania_p3.FoodJournalActivity
import com.example.rania_p3.R
import com.example.rania_p3.databinding.FragmentHomeBinding
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class HomeFragment : Fragment() {
    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, state: Bundle?): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val prefs = requireContext().getSharedPreferences("wellnest_pref", Context.MODE_PRIVATE)
        val username = prefs.getString("username", "Naya").orEmpty()
        binding.greetingText.text = "🌿 Hi, ${username.replaceFirstChar { it.uppercase() }}! 👋"
        binding.todayDate.text = SimpleDateFormat("EEE, MMM d", Locale.ENGLISH).format(Date())
        // Setiap hari baru progres dimulai 0/4; checkbox hanya berubah saat pengguna menekan.
        val today = SimpleDateFormat("yyyyMMdd", Locale.US).format(Date())
        if (prefs.getString("habitDate", "") != today) {
            prefs.edit().putString("habitDate", today)
                .putBoolean("healthyMeal", false)
                .putBoolean("workout", false)
                .putBoolean("drinkWater", false)
                .putBoolean("sleepEarly", false).apply()
        }
        binding.checkHealthyMeal.isChecked = prefs.getBoolean("healthyMeal", false)
        binding.checkWorkout.isChecked = prefs.getBoolean("workout", false)
        binding.checkDrinkWater.isChecked = prefs.getBoolean("drinkWater", false)
        binding.checkSleepEarly.isChecked = prefs.getBoolean("sleepEarly", false)

        binding.checkHealthyMeal.setOnCheckedChangeListener { _, checked ->
            prefs.edit().putBoolean("healthyMeal", checked).apply()
            updateProgress()
        }
        binding.checkWorkout.setOnCheckedChangeListener { _, checked ->
            prefs.edit().putBoolean("workout", checked).apply()
            updateProgress()
        }
        binding.checkDrinkWater.setOnCheckedChangeListener { _, checked ->
            prefs.edit().putBoolean("drinkWater", checked).apply()
            updateProgress()
        }
        binding.checkSleepEarly.setOnCheckedChangeListener { _, checked ->
            prefs.edit().putBoolean("sleepEarly", checked).apply()
            updateProgress()
        }
        updateProgress()
        binding.cardNutrition.setOnClickListener { (requireActivity() as MainActivity).openTab(R.id.nav_nutrition) }
        binding.cardWorkout.setOnClickListener { (requireActivity() as MainActivity).openTab(R.id.nav_workout) }
        // MATERI MINGGU INI 3 + 4: kartu GridLayout membuka Tutorial Screen melalui Intent.
        binding.cardTutorial.setOnClickListener {
            startActivity(Intent(requireContext(), TutorialNourishActivity::class.java)
                .putExtra("fromMain", true))
        }
        binding.cardHabits.setOnClickListener { (requireActivity() as MainActivity).openTab(R.id.nav_progress) }
        binding.btnSeeAll.setOnClickListener { (requireActivity() as MainActivity).openTab(R.id.nav_progress) }
        // MATERI BARU 5: tombol membuka ExploreActivity (TabLayout + ViewPager2).
        binding.cardExplore.setOnClickListener {
            startActivity(Intent(requireContext(), ExploreActivity::class.java))
        }
        // MATERI BARU 7: Food Journal Room (tambah, lihat, hapus catatan).
        binding.cardFoodJournal.setOnClickListener {
            startActivity(Intent(requireContext(), FoodJournalActivity::class.java))
        }
    }

    // Materi dasar if: hitung checkbox yang dipilih tanpa fungsi list lanjutan.
    private fun updateProgress() {
        var done = 0
        if (binding.checkHealthyMeal.isChecked) done++
        if (binding.checkWorkout.isChecked) done++
        if (binding.checkDrinkWater.isChecked) done++
        if (binding.checkSleepEarly.isChecked) done++
        binding.textProgressNumber.text = "$done/4"
        binding.habitProgress.progress = done * 25
    }

    override fun onDestroyView() { _binding = null; super.onDestroyView() }
}
