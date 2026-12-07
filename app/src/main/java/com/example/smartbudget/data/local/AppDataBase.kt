
package com.example.smartbudget.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.budgetProject.data.local.Converters
import com.example.smartbudget.data.local.entities.*

@TypeConverters(Converters::class)

@Database(
    entities = [
        Account::class,
        Category::class,
        Income::class,
        Expense::class,
        Budget::class
    ],
    version = 1,
    exportSchema = true
)


abstract class AppDatabase : RoomDatabase() {

    abstract fun accountDao(): AccountDao

    abstract fun categoryDao(): CategoryDao

    abstract fun incomeDao(): IncomeDao

    abstract fun expenseDao(): ExpenseDao

    abstract fun budgetDao(): BudgetDao

    companion object {

        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {

            return INSTANCE ?: synchronized(this) {

                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "smartbudget_database"
                ).build()

                INSTANCE = instance

                instance
            }
        }
    }
}
