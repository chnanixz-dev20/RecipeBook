package com.example.recipebook

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView

private const val VIEW_TYPE_FLAVOR_HEADER = 0
private const val VIEW_TYPE_RECIPE = 1

/**
 * Shows a list of recipes grouped by flavor:
 *   Savory
 *     Recipe A
 *     Recipe B
 *   Sweet
 *     Recipe C
 *
 * [onRecipeClicked] is invoked when a recipe row is tapped (used to show the
 * description dialog). Swiping is handled externally via ItemTouchHelper,
 * which calls [removeRecipeAt].
 */
class RecipeAdapter(
    private val onRecipeClicked: (Recipe) -> Unit
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    private val recipes = mutableListOf<Recipe>()
    private var items = listOf<RecipeListItem>()

    fun addRecipe(recipe: Recipe) {
        recipes.add(recipe)
        rebuildItems()
    }

    /** Removes the recipe shown at [position] in the flattened list (if it is a recipe row). */
    fun removeRecipeAt(position: Int) {
        if (position < 0 || position >= items.size) return
        val item = items[position]
        if (item is RecipeListItem.RecipeRow) {
            recipes.remove(item.recipe)
            rebuildItems()
        }
    }

    fun getItemAtPosition(position: Int): RecipeListItem = items[position]

    private fun rebuildItems() {
        val newItems = mutableListOf<RecipeListItem>()

        val savory = recipes.filter { it.flavor == Flavor.SAVORY }
        val sweet = recipes.filter { it.flavor == Flavor.SWEET }

        if (savory.isNotEmpty()) {
            newItems.add(RecipeListItem.FlavorHeader(Flavor.SAVORY))
            savory.forEach { newItems.add(RecipeListItem.RecipeRow(it)) }
        }
        if (sweet.isNotEmpty()) {
            newItems.add(RecipeListItem.FlavorHeader(Flavor.SWEET))
            sweet.forEach { newItems.add(RecipeListItem.RecipeRow(it)) }
        }

        items = newItems
        notifyDataSetChanged()
    }

    override fun getItemViewType(position: Int): Int =
        when (items[position]) {
            is RecipeListItem.FlavorHeader -> VIEW_TYPE_FLAVOR_HEADER
            is RecipeListItem.RecipeRow -> VIEW_TYPE_RECIPE
        }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return if (viewType == VIEW_TYPE_FLAVOR_HEADER) {
            FlavorTitleViewHolder(inflater.inflate(R.layout.item_flavor_title, parent, false))
        } else {
            RecipeViewHolder(inflater.inflate(R.layout.item_recipe, parent, false))
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        when (val item = items[position]) {
            is RecipeListItem.FlavorHeader -> (holder as FlavorTitleViewHolder).bind(item.flavor)
            is RecipeListItem.RecipeRow -> {
                (holder as RecipeViewHolder).bind(item.recipe)
                holder.onRecipeClicked = onRecipeClicked
            }
        }
    }

    override fun getItemCount(): Int = items.size
}