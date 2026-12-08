package com.example.hnaotomiapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.hnaotomiapp.ui.components.HnaBottomNavBar
import com.example.hnaotomiapp.ui.components.HnaTab
import com.example.hnaotomiapp.ui.screens.*
import com.example.hnaotomiapp.ui.theme.HnaOtomiAppTheme
import com.example.hnaotomiapp.viewmodel.HnaViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            HnaOtomiAppTheme {
                HnaOtomiMainApp()
            }
        }
    }
}

@Composable
fun HnaOtomiMainApp(
    viewModel: HnaViewModel = viewModel()
) {
    val userProfile by viewModel.userProfile.collectAsState()
    val unlockedLevel by viewModel.unlockedLevel.collectAsState()
    val feedbackMessage by viewModel.feedbackMessage.collectAsState()

    var hasPressedStart by remember { mutableStateOf(false) }
    var selectedTab by remember { mutableStateOf(HnaTab.Mapa) }
    var activeLessonLevel by remember { mutableStateOf<Int?>(null) }

    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(feedbackMessage) {
        feedbackMessage?.let { msg ->
            snackbarHostState.showSnackbar(msg)
            viewModel.clearFeedbackMessage()
        }
    }

    // 1. Si no tiene perfil en Room y aún no presiona EMPEZAR -> Pantalla Azul de Inicio
    if (userProfile == null && !hasPressedStart) {
        SplashStartScreen(
            onStartPressed = { hasPressedStart = true }
        )
    }
    // 2. Si presionó EMPEZAR pero aún no guarda su nombre -> Pantalla de Registro
    else if (userProfile == null) {
        RegisterNameScreen(
            onSaveAndContinue = { name ->
                viewModel.saveUserName(name)
            }
        )
    }
    // 3. Si está dentro de una lección -> Flujo de Flashcards + Cuestionario + Pares
    else if (activeLessonLevel != null) {
        LessonFlowScreen(
            levelNumber = activeLessonLevel!!,
            onExitToMap = { activeLessonLevel = null },
            onLevelFinished = { lvl -> viewModel.completeLevel(lvl) }
        )
    }
    // 4. Navegación principal (Mapa de Niveles, Historia, Diccionario, Perfil)
    else {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            snackbarHost = { SnackbarHost(snackbarHostState) },
            bottomBar = {
                HnaBottomNavBar(
                    selectedTab = selectedTab,
                    onTabSelected = { selectedTab = it }
                )
            }
        ) { innerPadding ->
            when (selectedTab) {
                HnaTab.Mapa -> LessonMapScreen(
                    unlockedLevel = unlockedLevel,
                    streakDays = userProfile?.streakDays ?: 1,
                    onStartLevel = { level -> activeLessonLevel = level },
                    modifier = Modifier.padding(bottom = innerPadding.calculateBottomPadding())
                )
                HnaTab.Historia -> HistoryScreen(
                    modifier = Modifier.padding(bottom = innerPadding.calculateBottomPadding())
                )
                HnaTab.Diccionario -> DictionaryScreen(
                    viewModel = viewModel,
                    modifier = Modifier.padding(bottom = innerPadding.calculateBottomPadding())
                )
                HnaTab.Perfil -> ProfileScreen(
                    profile = userProfile,
                    unlockedLevel = unlockedLevel,
                    onUpdateName = { newName -> viewModel.saveUserName(newName) },
                    modifier = Modifier.padding(bottom = innerPadding.calculateBottomPadding())
                )
            }
        }
    }
}