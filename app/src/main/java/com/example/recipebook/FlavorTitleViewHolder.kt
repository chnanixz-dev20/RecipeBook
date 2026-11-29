package com.example.recipebook

import android.view.View
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class FlavorTitleViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

    private val titleTextView: TextView = itemView.findViewById(R.id.flavor_title)

    fun bind(flavor: Flavor) {
        val name = flavor.name.lowercase()
        titleTextView.text = name.replaceFirstChar { it.uppercase() }
    }
}