package com.example.hnaotomiapp.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.hnaotomiapp.data.local.HnaDatabase
import com.example.hnaotomiapp.data.local.UserProfileEntity
import com.example.hnaotomiapp.data.local.WordEntity
import com.example.hnaotomiapp.data.repository.HnaRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class HnaViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: HnaRepository

    val allWords: StateFlow<List<WordEntity>>
    val userProfile: StateFlow<UserProfileEntity?>

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    val filteredWords: StateFlow<List<WordEntity>>

    private val _feedbackMessage = MutableStateFlow<String?>(null)
    val feedbackMessage: StateFlow<String?> = _feedbackMessage.asStateFlow()

    // Nivel actual desbloqueado en el Mapa de Lecciones (1, 2 o 3)
    private val _unlockedLevel = MutableStateFlow(1)
    val unlockedLevel: StateFlow<Int> = _unlockedLevel.asStateFlow()

    init {
        val db = HnaDatabase.getDatabase(application)
        repository = HnaRepository(db.wordDao(), db.userDao())

        allWords = repository.allWords.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

        userProfile = repository.userProfile.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = null
        )

        // Sincronizar nivel desbloqueado si el usuario ya completó la lección en Room
        viewModelScope.launch {
            userProfile.collect { profile ->
                if (profile?.lessonCompleted == true && _unlockedLevel.value < 2) {
                    _unlockedLevel.value = 2
                }
            }
        }

        filteredWords = combine(allWords, _searchQuery) { words, query ->
            if (query.isBlank()) {
                words
            } else {
                words.filter {
                    it.spanish.contains(query, ignoreCase = true) ||
                            it.otomi.contains(query, ignoreCase = true) ||
                            it.category.contains(query, ignoreCase = true)
                }
            }
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )
    }

    fun onSearchQueryChange(newQuery: String) {
        _searchQuery.value = newQuery
    }

    fun clearFeedbackMessage() {
        _feedbackMessage.value = null
    }

    // CREATE / UPDATE palabra en Room
    fun saveOrUpdateWord(
        id: Int = 0,
        spanish: String,
        otomi: String,
        category: String,
        pronunciation: String
    ): Boolean {
        if (spanish.isBlank() || otomi.isBlank()) {
            _feedbackMessage.value = "Error: Los campos Español y Otomí son obligatorios"
            return false
        }

        val cleanCategory = category.ifBlank { "General" }
        val cleanPronunciation = pronunciation.ifBlank { otomi.trim() }

        viewModelScope.launch {
            val entity = WordEntity(
                id = id,
                spanish = spanish.trim(),
                otomi = otomi.trim(),
                category = cleanCategory.trim(),
                pronunciation = cleanPronunciation.trim()
            )
            if (id == 0) {
                repository.insertWord(entity)
                _feedbackMessage.value = "Palabra '${entity.otomi}' agregada al diccionario"
            } else {
                repository.updateWord(entity)
                _feedbackMessage.value = "Palabra '${entity.otomi}' actualizada correctamente"
            }
        }
        return true
    }

    // DELETE palabra en Room
    fun deleteWord(word: WordEntity) {
        viewModelScope.launch {
            repository.deleteWord(word)
            _feedbackMessage.value = "Palabra '${word.otomi}' eliminada del diccionario"
        }
    }

    // CREATE / UPDATE nombre de perfil en Room
    fun saveUserName(name: String): Boolean {
        if (name.isBlank()) {
            _feedbackMessage.value = "Por favor ingresa tu nombre para continuar"
            return false
        }
        viewModelScope.launch {
            val current = userProfile.value
            val updated = UserProfileEntity(
                id = 1,
                userName = name.trim(),
                streakDays = current?.streakDays ?: 1,
                lessonCompleted = current?.lessonCompleted ?: false
            )
            repository.saveUserProfile(updated)
            _feedbackMessage.value = "Perfil de ${name.trim()} guardado"
        }
        return true
    }

    // Completar nivel en el mapa y guardar progreso/logros en Room
    fun completeLevel(levelNumber: Int) {
        if (levelNumber >= _unlockedLevel.value && _unlockedLevel.value < 3) {
            _unlockedLevel.value = levelNumber + 1
        }
        viewModelScope.launch {
            val current = userProfile.value ?: UserProfileEntity(id = 1, userName = "Estudiante UPP")
            repository.saveUserProfile(
                current.copy(
                    lessonCompleted = true,
                    streakDays = if (current.lessonCompleted) current.streakDays else current.streakDays + 1
                )
            )
            _feedbackMessage.value = "¡Nivel $levelNumber completado y guardado!"
        }
    }
}