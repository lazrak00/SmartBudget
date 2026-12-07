package com.example.smartbudget.data.local

import com.example.smartbudget.data.local.entities.Category

class CategorySeeder(
    private val categoryDao: CategoryDao
) {

    suspend fun seedDefaultCategories() {

        if (categoryDao.getAllCategoriesOnce().isNotEmpty()) {
            return
        }

        val defaults = listOf(

            Category(
                name = "Salary",
                kind = "INCOME",
                icon = "💼",
                color = "#4CAF50"
            ),

            Category(
                name = "Freelance",
                kind = "INCOME",
                icon = "💻",
                color = "#2196F3"
            ),

            Category(
                name = "Gift",
                kind = "INCOME",
                icon = "🎁",
                color = "#9C27B0"
            ),

            Category(
                name = "Food",
                kind = "EXPENSE",
                icon = "🍔",
                color = "#FF9800"
            ),

            Category(
                name = "Transport",
                kind = "EXPENSE",
                icon = "🚗",
                color = "#2196F3"
            ),

            Category(
                name = "Shopping",
                kind = "EXPENSE",
                icon = "🛍️",
                color = "#E91E63"
            ),

            Category(
                name = "Bills",
                kind = "EXPENSE",
                icon = "💡",
                color = "#607D8B"
            ),

            Category(
                name = "Health",
                kind = "EXPENSE",
                icon = "🏥",
                color = "#F44336"
            )
        )

        categoryDao.insertAll(defaults)
    }
}
