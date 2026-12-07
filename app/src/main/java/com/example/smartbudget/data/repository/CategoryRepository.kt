package com.example.smartbudget.data.repository

import androidx.room.withTransaction
import com.example.smartbudget.data.local.*
import com.example.smartbudget.data.local.entities.Category
import kotlinx.coroutines.flow.Flow

class CategoryRepository(
    private val database: AppDatabase
) {

    private val categoryDao = database.categoryDao()

    fun getIncomeCategories(): Flow<List<Category>> =
        categoryDao.getCategoriesByKind("INCOME")

    fun getExpenseCategories(): Flow<List<Category>> =
        categoryDao.getCategoriesByKind("EXPENSE")

    suspend fun getCategory(id: Long): Category? =
        categoryDao.getById(id)

    suspend fun addCategory(category: Category): Long {

        require(category.name.isNotBlank()) {
            "Category name is required"
        }

        require(category.kind == "INCOME" ||
                category.kind == "EXPENSE") {
            "Invalid category type"
        }

        return categoryDao.insert(category)
    }

    suspend fun updateCategory(category: Category) {
        categoryDao.update(category)
    }

    suspend fun deleteCategory(category: Category) {

        database.withTransaction {

            val usedByIncome =
                categoryDao.countIncomeUsage(category.id) > 0

            val usedByExpense =
                categoryDao.countExpenseUsage(category.id) > 0

            if (usedByIncome || usedByExpense) {
                throw IllegalStateException(
                    "This category is used by a transaction."
                )
            }

            categoryDao.deleteRelatedBudgets(category.id)

            categoryDao.delete(category)
        }
    }
}
