
package com.example.rania_p3.online

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.rania_p3.data.model.HealthyMeal
import com.example.rania_p3.databinding.ItemWellnessBinding

class OnlineMealAdapter(
    private val onMealClick: (HealthyMeal) -> Unit
) : RecyclerView.Adapter<OnlineMealAdapter.MealViewHolder>() {

    private val items = mutableListOf<HealthyMeal>()

    class MealViewHolder(val binding: ItemWellnessBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): MealViewHolder {

        val binding = ItemWellnessBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )

        return MealViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: MealViewHolder,
        position: Int
    ) {
        val meal = items[position]

        holder.binding.itemEmoji.text = meal.emoji

        holder.binding.itemTitle.text = meal.title

        holder.binding.itemSubtitle.text =
            "${meal.category} • " +
                    "${meal.prepMinutes + meal.cookMinutes} menit • " +
                    meal.difficulty

        holder.binding.itemInfo.text =
            "±${meal.calories} kcal/porsi • ${meal.servings} porsi"

        holder.binding.root.setOnClickListener {
            onMealClick(meal)
        }
    }

    override fun getItemCount(): Int = items.size

    fun updateMeals(newMeals: List<HealthyMeal>) {
        items.clear()
        items.addAll(newMeals)
        notifyDataSetChanged()
    }
}
