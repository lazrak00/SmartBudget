package com.example.smartbudget.data.local


import androidx.room.*
import com.example.smartbudget.data.local.entities.Budget
import kotlinx.coroutines.flow.Flow

@Dao
interface BudgetDao {

    @Insert
    suspend fun insert(budget: Budget): Long

    @Update
    suspend fun update(budget: Budget)

    @Query("SELECT * FROM budgets ORDER BY month DESC")
    fun getAllBudgets(): Flow<List<Budget>>

    @Query("""
        SELECT * FROM budgets
        WHERE month = :month
        AND categoryId = :categoryId
        LIMIT 1
    """)
    suspend fun getBudget(
        month: String,
        categoryId: Long?
    ): Budget?

    @Query("""
        SELECT * FROM budgets
        WHERE month = :month
        AND categoryId IS NULL
        LIMIT 1
    """)
    suspend fun getGlobalBudget(month: String): Budget?
}
