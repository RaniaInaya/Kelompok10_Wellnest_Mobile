package com.example.rania_p3

import android.os.Bundle
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.rania_p3.databinding.ActivityExploreBinding
import com.example.rania_p3.explore.ExploreTabsAdapter
import com.google.android.material.tabs.TabLayoutMediator

// MATERI BARU 5: pola TenthActivity pada Rania_P3.zip:
// TabLayout + ViewPager2 + TabLayoutMediator + FragmentStateAdapter.
class ExploreActivity : AppCompatActivity() {
    private lateinit var binding: ActivityExploreBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityExploreBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { view, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }
        setSupportActionBar(binding.toolbar)
        supportActionBar?.apply {
            title = "Wellnest Explore"
            setDisplayHomeAsUpEnabled(true)
        }

        // 1. Buat adapter untuk tiga Fragment (sesuai TenthTabsAdapter).
        val tabsAdapter = ExploreTabsAdapter(this)
        // 2. Pasang adapter ke ViewPager2.
        binding.viewPager.adapter = tabsAdapter
        // 3. Hubungkan TabLayout dan ViewPager2.
        TabLayoutMediator(binding.tabLayout, binding.viewPager) { tab, position ->
            when (position) {
                0 -> {
                    tab.text = "Nutrition"
                    tab.icon = ContextCompat.getDrawable(this, R.drawable.ic_nutrition_tab)
                }
                1 -> {
                    tab.text = "Workout"
                    tab.icon = ContextCompat.getDrawable(this, R.drawable.ic_workout_tab)
                }
                2 -> {
                    tab.text = "Habits"
                    tab.icon = ContextCompat.getDrawable(this, R.drawable.ic_progress_tab)
                }
            }
        }.attach()
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            android.R.id.home -> {
                onBackPressedDispatcher.onBackPressed()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}
