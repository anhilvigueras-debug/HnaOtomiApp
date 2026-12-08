package com.example.hnaotomiapp.data.repository

import com.example.hnaotomiapp.data.local.UserDao
import com.example.hnaotomiapp.data.local.UserProfileEntity
import com.example.hnaotomiapp.data.local.WordDao
import com.example.hnaotomiapp.data.local.WordEntity
import kotlinx.coroutines.flow.Flow

class HnaRepository(
    private val wordDao: WordDao,
    private val userDao: UserDao
) {
    val allWords: Flow<List<WordEntity>> = wordDao.getAllWords()
    val userProfile: Flow<UserProfileEntity?> = userDao.getUserProfile()

    suspend fun insertWord(word: WordEntity) = wordDao.insertWord(word)
    suspend fun updateWord(word: WordEntity) = wordDao.updateWord(word)
    suspend fun deleteWord(word: WordEntity) = wordDao.deleteWord(word)

    suspend fun saveUserProfile(profile: UserProfileEntity) = userDao.saveUserProfile(profile)
    suspend fun updateUserProfile(profile: UserProfileEntity) = userDao.updateUserProfile(profile)
}