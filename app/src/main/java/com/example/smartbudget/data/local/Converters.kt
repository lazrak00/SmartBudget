
package com.example.budgetProject.data.local

import androidx.room.TypeConverter

enum class TransactionKind {
    INCOME,
    EXPENSE
}

class Converters {

    @TypeConverter
    fun fromTransactionKind(value: TransactionKind): String {
        return value.name
    }

    @TypeConverter
    fun toTransactionKind(value: String): TransactionKind {
        return TransactionKind.valueOf(value)
    }
}
