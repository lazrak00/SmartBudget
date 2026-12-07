package com.example.smartbudget.data.local.entities


import androidx.room.*;


@Entity(tableName = "accounts")
data class Account(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    val name: String,

    val type: String, // cash or bank

    // Stored in minor currency units (cents)
    val initialBalance: Long
)
