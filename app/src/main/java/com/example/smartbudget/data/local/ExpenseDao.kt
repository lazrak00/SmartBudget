package com.example.smartbudget.data.local


import androidx.room.*
import com.example.smartbudget.data.local.entities.Expense
import kotlinx.coroutines.flow.Flow

@Dao
interface ExpenseDao {

    @Insert
    suspend fun insert(expense: Expense): Long

    @Update
    suspend fun update(expense: Expense)

    @Delete
    suspend fun delete(expense: Expense)

    @Query("SELECT * FROM expenses ORDER BY date DESC")
    fun getAllExpenses(): Flow<List<Expense>>

    @Query("SELECT * FROM expenses WHERE id = :id")
    suspend fun getExpenseById(id: Long): Expense?

    @Query("""
        SELECT * FROM expenses
        WHERE accountId = :accountId
        ORDER BY date DESC
    """)
    fun getExpensesByAccount(accountId: Long): Flow<List<Expense>>

    @Query("""
        SELECT COALESCE(SUM(amount), 0)
        FROM expenses
        WHERE accountId = :accountId
    """)
    fun getTotalByAccount(accountId: Long): Flow<Long>
}
