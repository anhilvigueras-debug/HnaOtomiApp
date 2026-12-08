package com.example.hnaotomiapp.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
    entities = [WordEntity::class, UserProfileEntity::class],
    version = 1,
    exportSchema = false
)
abstract class HnaDatabase : RoomDatabase() {
    abstract fun wordDao(): WordDao
    abstract fun userDao(): UserDao

    companion object {
        @Volatile
        private var INSTANCE: HnaDatabase? = null

        fun getDatabase(context: Context): HnaDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    HnaDatabase::class.java,
                    "hna_otomi_database"
                )
                    .addCallback(DatabaseCallback())
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }

    private class DatabaseCallback : Callback() {
        override fun onCreate(db: SupportSQLiteDatabase) {
            super.onCreate(db)
            INSTANCE?.let { database ->
                CoroutineScope(Dispatchers.IO).launch {
                    val wordDao = database.wordDao()
                    wordDao.insertWord(WordEntity(spanish = "Hola / Salud", otomi = "Nzaki", category = "Saludos", pronunciation = "Nza-ki"))
                    wordDao.insertWord(WordEntity(spanish = "Agua", otomi = "Dehe", category = "Naturaleza", pronunciation = "De-je"))
                    wordDao.insertWord(WordEntity(spanish = "Gato", otomi = "Min'yo", category = "Animales", pronunciation = "Min-yo"))
                    wordDao.insertWord(WordEntity(spanish = "Caballo", otomi = "T'fani", category = "Animales", pronunciation = "Tfa-ni"))
                    wordDao.insertWord(WordEntity(spanish = "Buenos días", otomi = "Ts'nt'u", category = "Saludos", pronunciation = "Tsn-tu"))
                }
            }
        }
    }
}