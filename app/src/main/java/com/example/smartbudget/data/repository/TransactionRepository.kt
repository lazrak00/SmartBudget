package com.example.smartbudget.data.repository

import com.example.smartbudget.data.local.*
import com.example.smartbudget.data.local.entities.*
import kotlinx.coroutines.flow.Flow

class TransactionRepository(
    private val database: AppDatabase
) {

    private val incomeDao = database.incomeDao()
    private val expenseDao = database.expenseDao()
    private val accountDao = database.accountDao()
    private val categoryDao = database.categoryDao()

    fun getAllIncomes(): Flow<List<Income>> =
        incomeDao.getAllIncomes()

    fun getAllExpenses(): Flow<List<Expense>> =
        expenseDao.getAllExpenses()

    fun getIncomesByAccount(id: Long): Flow<List<Income>> =
        incomeDao.getIncomesByAccount(id)

    fun getExpensesByAccount(id: Long): Flow<List<Expense>> =
        expenseDao.getExpensesByAccount(id)

    suspend fun addIncome(income: Income): Long {
        validateTransaction(
            income.accountId,
            income.categoryId,
            income.amount
        )

        require(
            categoryDao.getById(income.categoryId)?.kind == "INCOME"
        ) {
            "Select an income category."
        }

        return incomeDao.insert(income)
    }

    suspend fun updateIncome(income: Income) {
        validateTransaction(
            income.accountId,
            income.categoryId,
            income.amount
        )

        require(
            categoryDao.getById(income.categoryId)?.kind == "INCOME"
        ) {
            "Select an income category."
        }

        incomeDao.update(income)
    }

    suspend fun deleteIncome(income: Income) {
        incomeDao.delete(income)
    }

    suspend fun addExpense(expense: Expense): Long {
        validateTransaction(
            expense.accountId,
            expense.categoryId,
            expense.amount
        )

        require(
            categoryDao.getById(expense.categoryId)?.kind == "EXPENSE"
        ) {
            "Select an expense category."
        }

        return expenseDao.insert(expense)
    }

    suspend fun updateExpense(expense: Expense) {
        validateTransaction(
            expense.accountId,
            expense.categoryId,
            expense.amount
        )

        require(
            categoryDao.getById(expense.categoryId)?.kind == "EXPENSE"
        ) {
            "Select an expense category."
        }

        expenseDao.update(expense)
    }

    suspend fun deleteExpense(expense: Expense) {
        expenseDao.delete(expense)
    }

    private suspend fun validateTransaction(
        accountId: Long,
        categoryId: Long,
        amount: Long
    ) {
        require(amount > 0) {
            "Amount must be greater than zero."
        }

        require(accountDao.getAccountById(accountId) != null) {
            "Selected account does not exist."
        }

        require(categoryDao.getById(categoryId) != null) {
            "Selected category does not exist."
        }
    }
}
