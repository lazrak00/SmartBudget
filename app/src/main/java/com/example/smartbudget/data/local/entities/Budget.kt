package com.example.smartbudget.data.local.entities

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "budgets",
    indices = [
        Index(
            value = ["month", "categoryId"],
            unique = true
        )
    ]
)
data class Budget(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    val month: String,

    val categoryId: Long?,

    val limitAmount: Long
)