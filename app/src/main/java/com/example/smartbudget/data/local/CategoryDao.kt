package com.example.smartbudget.data.local



import androidx.room.*
import com.example.smartbudget.data.local.entities.Category
import kotlinx.coroutines.flow.Flow

@Dao
interface CategoryDao {

    @Insert
    suspend fun insertAll(categories: List<Category>)

    @Insert
    suspend fun insert(category: Category): Long

    @Update
    suspend fun update(category: Category)

    @Query("""
        SELECT * FROM categories
        WHERE kind = :kind
        ORDER BY name ASC
    """)
    fun getCategoriesByKind(kind: String): Flow<List<Category>>

    @Query("SELECT * FROM categories ORDER BY name ASC")
    fun getAllCategories(): Flow<List<Category>>

    @Query("SELECT * FROM categories WHERE id = :id")
    suspend fun getById(id: Long): Category?

    @Query("""
        SELECT COUNT(*) FROM incomes
        WHERE categoryId = :categoryId
    """)
    suspend fun countIncomeUsage(categoryId: Long): Int

    @Query("""
        SELECT COUNT(*) FROM expenses
        WHERE categoryId = :categoryId
    """)
    suspend fun countExpenseUsage(categoryId: Long): Int

    @Query("DELETE FROM budgets WHERE categoryId = :categoryId")
    suspend fun deleteRelatedBudgets(categoryId: Long)

    @Query("SELECT * FROM categories")
    suspend fun getAllCategoriesOnce(): List<Category>

    @Delete
    suspend fun delete(category: Category)
}
