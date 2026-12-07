package com.example.smartbudget.data.local
import androidx.room.*
import com.example.smartbudget.data.local.entities.Account
import kotlinx.coroutines.flow.Flow

// Notice AccountBalance is not an entity. It is a result model for our query.
//
//This is how we calculate account balances without storing duplicated data.

@Dao
interface AccountDao {
// suspend marks a function that can pause while waiting ( like for a database )
    // without freezingthe thread

    // Adds a new account to the database and returns its generated id
    @Insert
    suspend fun insert(account: Account): Long


    // Overwrites the existing account that has the same id
    @Update
    suspend fun update(account: Account)


    // Removes the given account from the database
    @Delete
    suspend fun delete(account: Account)

    // Returns all accounts sorted A-Z by name; emits a new list whenever the data changes
    @Query("SELECT * FROM accounts ORDER BY name ASC")
    fun getAllAccounts(): Flow<List<Account>>

    // Finds one account by its id, or returns null if it doesn't exist
    @Query("SELECT * FROM accounts WHERE id = :id")
    suspend fun getAccountById(id: Long): Account?



    // Returns every account along with its current balance
    // (initial balance + total incomes - total expenses), sorted by name.
    // COALESCE turns "no incomes/expenses" (null) into 0 so the math doesn't break.
    @Query("""
        SELECT
            a.*,
            (
                a.initialBalance
                + COALESCE(
                    (SELECT SUM(i.amount)
                     FROM incomes i
                     WHERE i.accountId = a.id), 0
                )
                - COALESCE(
                    (SELECT SUM(e.amount)
                     FROM expenses e
                     WHERE e.accountId = a.id), 0
                )
            ) AS currentBalance
        FROM accounts a
        ORDER BY a.name ASC
    """)
    fun getAccountsWithBalance(): Flow<List<AccountBalance>>


    // Returns just the current balance of a single account and
    // updates automatically when incomes or expenses change
    @Query("""
        SELECT
            initialBalance
            + COALESCE(
                (SELECT SUM(amount) FROM incomes
                 WHERE accountId = :accountId), 0
            )
            - COALESCE(
                (SELECT SUM(amount) FROM expenses
                 WHERE accountId = :accountId), 0
            )
        FROM accounts
        WHERE id = :accountId
    """)
    fun getAccountBalance(accountId: Long): Flow<Long?>


    // Counts how many incomes are linked to an account
    // (useful to check before deleting an account)
    @Query("""
        SELECT COUNT(*) FROM incomes
        WHERE accountId = :accountId
    """)
    suspend fun countIncomes(accountId: Long): Int


    // Counts how many expenses are linked to an account
    // (useful to check before deleting an account)
    @Query("""
        SELECT COUNT(*) FROM expenses
        WHERE accountId = :accountId
    """)
    suspend fun countExpenses(accountId: Long): Int
}

// Holds an account's info plus its calculated current balance
data class AccountBalance(
    val id: Long,
    val name: String,
    val type: String,
    val initialBalance: Long,
    val currentBalance: Long
)
