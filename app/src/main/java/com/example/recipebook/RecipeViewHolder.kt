package com.example.recipebook

import android.view.View
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class RecipeViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

    private val titleTextView: TextView = itemView.findViewById(R.id.recipe_title)
    private var currentRecipe: Recipe? = null

    /** Set by the adapter; invoked when the user taps this row. */
    var onRecipeClicked: ((Recipe) -> Unit)? = null

    init {
        itemView.setOnClickListener {
            currentRecipe?.let { recipe -> onRecipeClicked?.invoke(recipe) }
        }
    }

    fun bind(recipe: Recipe) {
        currentRecipe = recipe
        titleTextView.text = recipe.title
    }
}