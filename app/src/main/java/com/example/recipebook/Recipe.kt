package com.example.recipebook

/**
 * A single recipe: title, description, and which flavor group it belongs to.
 */
data class Recipe(
    val title: String,
    val description: String,
    val flavor: Flavor
)