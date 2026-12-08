package com.example.hnaotomiapp.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "words")
data class WordEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val spanish: String,
    val otomi: String,
    val category: String,
    val pronunciation: String
)

@Entity(tableName = "user_profile")
data class UserProfileEntity(
    @PrimaryKey val id: Int = 1,
    val userName: String,
    val streakDays: Int = 1,
    val lessonCompleted: Boolean = false
)

