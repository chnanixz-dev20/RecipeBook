package com.example.recipebook

/**
 * The RecyclerView shows two kinds of rows mixed together:
 *  - a section header for each flavor ("Savory" / "Sweet")
 *  - the recipes themselves, nested under their flavor's header
 *
 * This sealed class lets the adapter treat both as one list while still
 * knowing, per-position, which type of row it's dealing with.
 */
sealed class RecipeListItem {
    data class FlavorHeader(val flavor: Flavor) : RecipeListItem()
    data class RecipeRow(val recipe: Recipe) : RecipeListItem()
}