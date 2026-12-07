package com.example.smartbudget.data.local.entities

import androidx.room.*;

@Entity(
    tableName = "expenses",
    foreignKeys = [
        ForeignKey(
            entity = Account::class,
            parentColumns = ["id"],
            childColumns = ["accountId"],
            onDelete = ForeignKey.RESTRICT
        ),
        ForeignKey(
            entity = Category::class,
            parentColumns = ["id"],
            childColumns = ["categoryId"],
            onDelete = ForeignKey.RESTRICT
        )
    ],
    indices = [
        Index("accountId"),
        Index("categoryId")
    ]
)
data class Expense(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    val accountId: Long,

    val categoryId: Long,

    val amount: Long,

    val date: Long,

    val description: String,

    // Nullable because attaching a receipt is optional
    val receiptPath: String? = null
)