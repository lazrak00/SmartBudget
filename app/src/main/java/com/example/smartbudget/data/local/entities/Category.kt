package com.example.smartbudget.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "categories")
data class Category(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    val name: String,

    // INCOME or EXPENSE for ex salary -> income , food -> expense
    val kind: String,

    val icon: String,

    val color: String
)