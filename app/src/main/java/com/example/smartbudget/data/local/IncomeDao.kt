package com.example.smartbudget.data.local


import androidx.room.*
import com.example.smartbudget.data.local.entities.Income
import kotlinx.coroutines.flow.Flow

@Dao
interface IncomeDao {

    @Insert
    suspend fun insert(income: Income): Long

    @Update
    suspend fun update(income: Income)

    @Delete
    suspend fun delete(income: Income)

    @Query("SELECT * FROM incomes ORDER BY date DESC")
    fun getAllIncomes(): Flow<List<Income>>

    @Query("SELECT * FROM incomes WHERE id = :id")
    suspend fun getIncomeById(id: Long): Income?

    @Query("""
        SELECT * FROM incomes
        WHERE accountId = :accountId
        ORDER BY date DESC
    """)
    fun getIncomesByAccount(accountId: Long): Flow<List<Income>>

    @Query("""
        SELECT COALESCE(SUM(amount), 0)
        FROM incomes
        WHERE accountId = :accountId
    """)
    fun getTotalByAccount(accountId: Long): Flow<Long>
}
