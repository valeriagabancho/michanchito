package com.example.michanchito.model

data class SavingGoal(
    val id: String,
    val name: String,
    val targetAmount: Double,
    val currentAmount: Double,
    val icon: String // We can use a name or emoji
)