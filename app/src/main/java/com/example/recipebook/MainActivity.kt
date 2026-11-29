package com.example.recipebook

import android.app.AlertDialog
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var titleEditText: EditText
    private lateinit var descriptionEditText: EditText
    private lateinit var adapter: RecipeAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.main_recipes_list)
        titleEditText = findViewById(R.id.main_recipe_title)
        descriptionEditText = findViewById(R.id.main_recipe_description)
        val addSavoryButton: Button = findViewById(R.id.main_add_savory_button)
        val addSweetButton: Button = findViewById(R.id.main_add_sweet_button)

        adapter = RecipeAdapter(onRecipeClicked = ::showRecipeDialog)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        addSavoryButton.setOnClickListener { addRecipe(Flavor.SAVORY) }
        addSweetButton.setOnClickListener { addRecipe(Flavor.SWEET) }
    }

    private fun addRecipe(flavor: Flavor) {
        val title = titleEditText.text.toString().trim()
        val description = descriptionEditText.text.toString().trim()

        if (title.isEmpty()) {
            return
        }

        adapter.addRecipe(Recipe(title = title, description = description, flavor = flavor))

        // Clear the form after adding, as required.
        titleEditText.text.clear()
        descriptionEditText.text.clear()
    }

    private fun showRecipeDialog(recipe: Recipe) {
        AlertDialog.Builder(this)
            .setTitle(recipe.title)
            .setMessage(recipe.description)
            .setPositiveButton("OK", null)
            .show()
    }
}