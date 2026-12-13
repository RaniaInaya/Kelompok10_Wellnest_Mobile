package com.example.rania_p3.journal

import android.text.format.DateFormat
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.rania_p3.databinding.ItemFoodJournalBinding
import com.example.rania_p3.journal.data.MealEntity
import com.google.android.material.dialog.MaterialAlertDialogBuilder

// MATERI BARU 7: RecyclerView Adapter + ViewHolder, pola NoteAdapter di modul.
class MealJournalAdapter(
    private val meals: List<MealEntity>,
    private val onEdit: (MealEntity) -> Unit,
    private val onDelete: (MealEntity) -> Unit
) : RecyclerView.Adapter<MealJournalAdapter.MealViewHolder>() {

    class MealViewHolder(val binding: ItemFoodJournalBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MealViewHolder {
        val binding = ItemFoodJournalBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return MealViewHolder(binding)
    }

    override fun onBindViewHolder(holder: MealViewHolder, position: Int) {
        val meal = meals[position]
        holder.binding.tvFoodName.text = meal.mealName
        holder.binding.tvFoodMeta.text = "${meal.category}  •  ${meal.calories} kcal"
        holder.binding.tvFoodNote.text = meal.notes.ifBlank { "Tidak ada catatan tambahan" }
        holder.binding.tvFoodDate.text = DateFormat.format("dd MMM yyyy, HH:mm", meal.createdAt)
        holder.binding.btnDeleteFood.setOnClickListener {
            MaterialAlertDialogBuilder(holder.itemView.context)
                .setTitle("Hapus catatan makanan?")
                .setMessage("Catatan ${meal.mealName} akan dihapus dari Food Journal.")
                .setPositiveButton("Hapus") { _, _ -> onDelete(meal) }
                .setNegativeButton("Batal", null)
                .show()
        }

        holder.binding.btnEditFood.setOnClickListener {
            onEdit(meal)
        }
    }

    override fun getItemCount(): Int = meals.size
}
