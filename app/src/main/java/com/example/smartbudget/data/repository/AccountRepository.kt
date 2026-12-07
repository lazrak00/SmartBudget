package com.example.smartbudget.data.repository

import androidx.room.withTransaction
import com.example.smartbudget.data.local.*
import com.example.smartbudget.data.local.entities.Account
import kotlinx.coroutines.flow.Flow

// Why use withTransaction?
//
//Because checking and deleting should be one atomic database operation. This reduces the risk of another operation changing the data between the check and the deletion.

class AccountRepository(
    private val database: AppDatabase
) {

    private val accountDao = database.accountDao()
    private val incomeDao = database.incomeDao()
    private val expenseDao = database.expenseDao()

    fun getAccounts(): Flow<List<Account>> =
        accountDao.getAllAccounts()

    fun getAccountsWithBalance(): Flow<List<AccountBalance>> =
        accountDao.getAccountsWithBalance()

    fun getBalance(accountId: Long): Flow<Long?> =
        accountDao.getAccountBalance(accountId)

    suspend fun getAccount(id: Long): Account? =
        accountDao.getAccountById(id)

    suspend fun addAccount(account: Account): Long {
        require(account.name.isNotBlank()) {
            "Account name is required"
        }

        return accountDao.insert(account)
    }

    suspend fun updateAccount(account: Account) {
        require(account.name.isNotBlank()) {
            "Account name is required"
        }

        accountDao.update(account)
    }

    suspend fun deleteAccount(account: Account) {

        database.withTransaction {

            val hasIncomes =
                accountDao.countIncomes(account.id) > 0

            val hasExpenses =
                accountDao.countExpenses(account.id) > 0

            if (hasIncomes || hasExpenses) {
                throw IllegalStateException(
                    "This account cannot be deleted because it has transactions."
                )
            }

            accountDao.delete(account)
        }
    }
}
