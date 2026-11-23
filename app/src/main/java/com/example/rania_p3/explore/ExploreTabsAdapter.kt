package com.example.rania_p3.explore

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter

// MATERI BARU 5: mengikuti TenthTabsAdapter praktikum.
class ExploreTabsAdapter(activity: FragmentActivity) : FragmentStateAdapter(activity) {
    override fun getItemCount(): Int = 3

    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> ExploreNutritionFragment()
            1 -> ExploreWorkoutFragment()
            2 -> ExploreHabitsFragment()
            else -> throw IllegalStateException("Posisi tab tidak valid")
        }
    }
}
