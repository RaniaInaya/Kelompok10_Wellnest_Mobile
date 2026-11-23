package com.example.rania_p3

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import com.example.rania_p3.databinding.ActivityMainBinding
import com.example.rania_p3.ui.HomeFragment
import com.example.rania_p3.ui.NutritionFragment
import com.example.rania_p3.ui.WorkoutFragment
import com.example.rania_p3.ui.ProgressFragment
import com.example.rania_p3.ui.ProfileFragment
import com.google.android.material.dialog.MaterialAlertDialogBuilder

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Pengaman sederhana: halaman utama hanya boleh dibuka setelah login.
        if (!getSharedPreferences("wellnest_pref", MODE_PRIVATE).getBoolean("isLogin", false)) {
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
            return
        }
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { view, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayShowTitleEnabled(true)
        binding.toolbar.setOnMenuItemClickListener { item ->
            when (item.itemId) {
                R.id.action_notification -> {
                    MaterialAlertDialogBuilder(this)
                        .setTitle("Wellnest Reminder")
                        .setMessage("Take a little time today to nourish, move and grow. ♡")
                        .setPositiveButton("OK", null).show()
                    true
                }
                // MATERI BARU 5: membuka TabLayout dari menu Toolbar.
                R.id.action_explore -> {
                    startActivity(Intent(this, ExploreActivity::class.java))
                    true
                }
                // MATERI BARU 7: Food Journal juga dapat dibuka melalui Toolbar.
                R.id.action_food_journal -> {
                    startActivity(Intent(this, FoodJournalActivity::class.java))
                    true
                }
                R.id.action_logout -> { confirmLogout(); true }
                else -> false
            }
        }
        binding.bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> replaceFragment(HomeFragment())
                R.id.nav_nutrition -> replaceFragment(NutritionFragment())
                R.id.nav_workout -> replaceFragment(WorkoutFragment())
                R.id.nav_progress -> replaceFragment(ProgressFragment())
                R.id.nav_profile -> replaceFragment(ProfileFragment())
                else -> return@setOnItemSelectedListener false
            }
            true
        }
        if (savedInstanceState == null) {
            binding.bottomNavigation.selectedItemId = R.id.nav_home
            if (supportFragmentManager.findFragmentById(R.id.contentFrame) == null) {
                replaceFragment(HomeFragment())
            }
        }
    }

    private fun replaceFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.contentFrame, fragment)
            .commit()
    }

    fun openTab(tabId: Int) { binding.bottomNavigation.selectedItemId = tabId }

    fun confirmLogout() {
        MaterialAlertDialogBuilder(this)
            .setTitle("Log Out")
            .setMessage("Are you sure you want to leave Wellnest?")
            .setPositiveButton("Yes") { _, _ ->
                getSharedPreferences("wellnest_pref", MODE_PRIVATE)
                    .edit().putBoolean("isLogin", false).apply()
                startActivity(Intent(this, LoginActivity::class.java))
                finish()
            }
            .setNegativeButton("No") { dialog, _ -> dialog.dismiss() }
            .show()
    }
}
