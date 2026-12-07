package com.example.smartbudget.data.local.entities

import androidx.room.*


@Entity(
    tableName = "incomes",
    foreignKeys = [
        ForeignKey(
            entity = Account::class,
            parentColumns = ["id"],
            childColumns = ["accountId"], // ref for accounts
            onDelete = ForeignKey.RESTRICT // if someone tries to delete an acc that has an income , BLOCK DELETION
        ),
        ForeignKey(
            entity = Category::class,
            parentColumns = ["id"],
            childColumns = ["categoryId"], // ref for category
            onDelete = ForeignKey.RESTRICT
        )
    ],
    indices = [
        Index("accountId"),
        Index("categoryId")
    ]
)
data class Income(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    val accountId: Long,

    val categoryId: Long,

    val amount: Long,

    val date: Long,

    val description: String
)