package com.example.hnaotomiapp.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.hnaotomiapp.data.local.UserProfileEntity
import com.example.hnaotomiapp.data.local.WordEntity
import com.example.hnaotomiapp.viewmodel.HnaViewModel

// Paleta oficial de los mockups HÑA
val RoyalBlue = Color(0xFF1E3A8A)
val AccentOrange = Color(0xFFF97316)
val AccentGreen = Color(0xFF10B981)
val AccentPink = Color(0xFFEC4899)
val GoldMedal = Color(0xFFF59E0B)
val LightBg = Color(0xFFF8FAFC)

// =========================================================================
// 1. PANTALLA DE INICIO (Mockup-Pantalla de inicio: Fondo azul + EMPEZAR)
// =========================================================================
@Composable
fun SplashStartScreen(
    onStartPressed: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(RoyalBlue)
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Spacer(modifier = Modifier.height(40.dp))

        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Surface(
                shape = RoundedCornerShape(28.dp),
                color = Color.White,
                modifier = Modifier.size(130.dp)
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.AutoAwesome,
                        contentDescription = null,
                        tint = RoyalBlue,
                        modifier = Modifier.size(44.dp)
                    )
                    Text(
                        text = "HÑA",
                        fontSize = 30.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = RoyalBlue
                    )
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Lengua y Cultura Otomí",
                color = Color.White.copy(alpha = 0.85f),
                fontSize = 16.sp
            )
        }

        Button(
            onClick = onStartPressed,
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp),
            shape = RoundedCornerShape(27.dp),
            colors = ButtonDefaults.buttonColors(containerColor = AccentOrange)
        ) {
            Text(
                text = "EMPEZAR",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }
    }
}

// =========================================================================
// 2. PANTALLA DE REGISTRO (Mockup-Registro: ¡Hola! ¿Cómo te llamas?)
// =========================================================================
@Composable
fun RegisterNameScreen(
    onSaveAndContinue: (String) -> Unit
) {
    var nameInput by remember { mutableStateOf("") }
    var showError by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Spacer(modifier = Modifier.height(48.dp))

        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = "¡Hola!\n¿Cómo te llamas?",
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF0F172A),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(32.dp))

            OutlinedTextField(
                value = nameInput,
                onValueChange = {
                    nameInput = it
                    showError = false
                },
                placeholder = { Text("Escribe tu nombre...") },
                singleLine = true,
                isError = showError,
                shape = RoundedCornerShape(24.dp),
                modifier = Modifier.fillMaxWidth()
            )

            if (showError) {
                Text(
                    text = "Ingresa tu nombre para guardar tu perfil",
                    color = MaterialTheme.colorScheme.error,
                    fontSize = 12.sp,
                    modifier = Modifier.padding(top = 6.dp)
                )
            }
        }

        Button(
            onClick = {
                if (nameInput.isBlank()) showError = true
                else onSaveAndContinue(nameInput)
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp),
            shape = RoundedCornerShape(27.dp),
            colors = ButtonDefaults.buttonColors(containerColor = AccentGreen)
        ) {
            Text(
                text = "GUARDAR Y CONTINUAR",
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }
    }
}

// =========================================================================
// 3. MAPA DE LECCIONES CON NIVELES DESBLOQUEABLES (Mockup-Mapa de lecciones)
// =========================================================================
@Composable
fun LessonMapScreen(
    unlockedLevel: Int,
    streakDays: Int,
    onStartLevel: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        // Barra superior azul con bandera y racha
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(RoyalBlue)
                .statusBarsPadding()
                .padding(horizontal = 20.dp, vertical = 14.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(text = "🇲🇽", fontSize = 24.sp)
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "HÑÄHÑU",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.LocalFireDepartment,
                    contentDescription = "Racha",
                    tint = AccentOrange
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = "$streakDays",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
            }
        }

        // Camino de niveles desbloqueables
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(vertical = 36.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            LevelNodeItem(
                levelNumber = 1,
                title = "NIVEL 1: Saludos",
                isUnlocked = unlockedLevel >= 1,
                isCompleted = unlockedLevel > 1,
                onClick = { onStartLevel(1) }
            )

            Box(
                modifier = Modifier
                    .width(4.dp)
                    .height(48.dp)
                    .background(if (unlockedLevel >= 2) RoyalBlue else Color(0xFFCBD5E1))
            )

            LevelNodeItem(
                levelNumber = 2,
                title = "NIVEL 2: Naturaleza",
                isUnlocked = unlockedLevel >= 2,
                isCompleted = unlockedLevel > 2,
                onClick = { onStartLevel(2) }
            )

            Box(
                modifier = Modifier
                    .width(4.dp)
                    .height(48.dp)
                    .background(if (unlockedLevel >= 3) RoyalBlue else Color(0xFFCBD5E1))
            )

            LevelNodeItem(
                levelNumber = 3,
                title = "NIVEL 3: Animales",
                isUnlocked = unlockedLevel >= 3,
                isCompleted = false,
                onClick = { onStartLevel(3) }
            )
        }
    }
}

@Composable
fun LevelNodeItem(
    levelNumber: Int,
    title: String,
    isUnlocked: Boolean,
    isCompleted: Boolean,
    onClick: () -> Unit
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Surface(
            modifier = Modifier
                .size(84.dp)
                .clip(CircleShape)
                .clickable(enabled = isUnlocked) { onClick() },
            shape = CircleShape,
            color = when {
                isCompleted -> AccentGreen
                isUnlocked -> RoyalBlue
                else -> Color(0xFFE2E8F0)
            },
            shadowElevation = if (isUnlocked) 6.dp else 0.dp
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = when {
                        isCompleted -> Icons.Default.Check
                        isUnlocked -> Icons.Default.Star
                        else -> Icons.Default.Lock
                    },
                    contentDescription = title,
                    tint = if (isUnlocked) Color.White else Color(0xFF64748B),
                    modifier = Modifier.size(38.dp)
                )
            }
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = title,
            fontWeight = FontWeight.Bold,
            fontSize = 14.sp,
            color = if (isUnlocked) Color(0xFF0F172A) else Color.Gray
        )
        if (isUnlocked && !isCompleted) {
            Text(
                text = "Toca para iniciar",
                fontSize = 12.sp,
                color = AccentOrange,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

// =========================================================================
// 4. FLUJO INTERACTIVO DE LECCIÓN: FLASHCARDS + QUIZ + PARES + COMPLETADA
// =========================================================================
@Composable
fun LessonFlowScreen(
    levelNumber: Int,
    onExitToMap: () -> Unit,
    onLevelFinished: (Int) -> Unit
) {
    // Pasos: 0=Flashcard 1, 1=Flashcard 2, 2=Cuestionario, 3=Une los pares, 4=¡LECCIÓN COMPLETADA!
    var step by remember { mutableIntStateOf(0) }
    val progress = (step + 1) / 5f

    // Datos dinámicos según el nivel elegido
    val cards = remember(levelNumber) {
        when (levelNumber) {
            1 -> listOf(
                Triple("Nzaki", "Hola / Salud", "Pronunciación: Nza-ki"),
                Triple("Ts'nt'u", "Buenos días", "Pronunciación: Tsn-tu")
            )
            2 -> listOf(
                Triple("Dehe", "Agua", "Pronunciación: De-je"),
                Triple("Hyadi", "Sol", "Pronunciación: Jya-di")
            )
            else -> listOf(
                Triple("Min'yo", "Gato", "Pronunciación: Min-yo"),
                Triple("T'fani", "Caballo", "Pronunciación: Tfa-ni")
            )
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .statusBarsPadding()
            .padding(20.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        // Barra superior con botón cerrar X y barra de progreso rosa
        if (step < 4) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onExitToMap) {
                    Icon(Icons.Default.Close, contentDescription = "Salir")
                }
                LinearProgressIndicator(
                    progress = { progress },
                    modifier = Modifier
                        .weight(1f)
                        .height(10.dp)
                        .clip(RoundedCornerShape(5.dp)),
                    color = AccentPink,
                    trackColor = Color(0xFFFCE7F3)
                )
            }
        } else {
            Spacer(modifier = Modifier.height(12.dp))
        }

        // Contenido de cada etapa
        when (step) {
            // ETAPA 0 Y 1: FLASHCARDS ("Aprende esta palabra")
            0, 1 -> {
                val currentCard = cards[step]
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Aprende esta palabra",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF0F172A)
                    )
                    Spacer(modifier = Modifier.height(24.dp))

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(240.dp),
                        shape = RoundedCornerShape(24.dp),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFF1F5F9))
                    ) {
                        Column(
                            modifier = Modifier.fillMaxSize(),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.RecordVoiceOver,
                                contentDescription = null,
                                tint = RoyalBlue,
                                modifier = Modifier.size(64.dp)
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            Text(
                                text = currentCard.third,
                                fontSize = 14.sp,
                                color = Color(0xFF475569)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    Text(
                        text = currentCard.first,
                        fontSize = 28.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = RoyalBlue
                    )
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                        contentDescription = "Audio",
                        tint = Color(0xFF0F172A),
                        modifier = Modifier.padding(vertical = 6.dp)
                    )
                    Text(
                        text = currentCard.second,
                        fontSize = 18.sp,
                        color = Color(0xFF334155)
                    )
                }

                Button(
                    onClick = { step++ },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    shape = RoundedCornerShape(26.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = AccentPink)
                ) {
                    Text("COMPROBAR", fontWeight = FontWeight.Bold, color = Color.White)
                }
            }

            // ETAPA 2: CUESTIONARIO DE OPCIÓN MÚLTIPLE
            2 -> {
                var selectedOpt by remember { mutableStateOf<String?>(null) }
                var errorMsg by remember { mutableStateOf(false) }

                val questionText = when (levelNumber) {
                    1 -> "¿Cómo se dice 'Hola' en otomí?"
                    2 -> "¿Cómo se dice 'Agua' en otomí?"
                    else -> "¿Cómo se dice 'Gato' en otomí?"
                }
                val correctAnswer = when (levelNumber) {
                    1 -> "B) Nzaki"
                    2 -> "B) Dehe"
                    else -> "B) Min'yo"
                }
                val options = when (levelNumber) {
                    1 -> listOf("A) Ts'nt'u", "B) Nzaki", "C) Dehe")
                    2 -> listOf("A) T'fani", "B) Dehe", "C) Min'yo")
                    else -> listOf("A) Dehe", "B) Min'yo", "C) Nzaki")
                }

                Column(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = questionText,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF0F172A)
                    )
                    Spacer(modifier = Modifier.height(24.dp))

                    options.forEach { opt ->
                        OutlinedCard(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 6.dp)
                                .clickable {
                                    selectedOpt = opt
                                    errorMsg = false
                                },
                            shape = RoundedCornerShape(14.dp),
                            border = BorderStroke(
                                width = 2.dp,
                                color = if (selectedOpt == opt) AccentPink else Color(0xFFCBD5E1)
                            ),
                            colors = CardDefaults.outlinedCardColors(
                                containerColor = if (selectedOpt == opt) Color(0xFFFDF2F8) else Color.White
                            )
                        ) {
                            Text(
                                text = opt,
                                modifier = Modifier.padding(16.dp),
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }

                    if (errorMsg) {
                        Text(
                            text = "Respuesta incorrecta, intenta con la opción correcta.",
                            color = MaterialTheme.colorScheme.error,
                            fontSize = 13.sp,
                            modifier = Modifier.padding(top = 8.dp)
                        )
                    }
                }

                Button(
                    onClick = {
                        if (selectedOpt == correctAnswer) {
                            step++
                        } else {
                            errorMsg = true
                        }
                    },
                    enabled = selectedOpt != null,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    shape = RoundedCornerShape(26.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = AccentPink)
                ) {
                    Text("COMPROBAR", fontWeight = FontWeight.Bold, color = Color.White)
                }
            }

            // ETAPA 3: UNE LOS PARES (Mockup-Relaciones)
            3 -> {
                var selectedOtomi by remember { mutableStateOf<String?>(null) }
                var matchedPairs by remember { mutableStateOf(setOf<String>()) }

                val pairs = mapOf(
                    "Dehe" to "Agua",
                    "Min'yo" to "Gato",
                    "T'fani" to "Caballo"
                )
                val otomiList = listOf("Dehe", "Min'yo", "T'fani")
                val spanishList = listOf("Caballo", "Agua", "Gato")

                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Une los pares",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Toca una palabra en Otomí y luego su significado",
                        fontSize = 13.sp,
                        color = Color.Gray
                    )
                    Spacer(modifier = Modifier.height(24.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            otomiList.forEach { ot ->
                                val isMatched = matchedPairs.contains(ot)
                                val isSelected = selectedOtomi == ot
                                OutlinedButton(
                                    onClick = { if (!isMatched) selectedOtomi = ot },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(52.dp),
                                    shape = RoundedCornerShape(12.dp),
                                    colors = ButtonDefaults.outlinedButtonColors(
                                        containerColor = when {
                                            isMatched -> Color(0xFFDCFCE7)
                                            isSelected -> Color(0xFFFCE7F3)
                                            else -> Color.White
                                        }
                                    )
                                ) {
                                    Text(ot, fontWeight = FontWeight.Bold, color = Color(0xFF0F172A))
                                }
                            }
                        }

                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            spanishList.forEach { sp ->
                                val matchingOtomi = pairs.entries.find { it.value == sp }?.key
                                val isMatched = matchingOtomi != null && matchedPairs.contains(matchingOtomi)
                                OutlinedButton(
                                    onClick = {
                                        if (!isMatched && selectedOtomi != null) {
                                            if (pairs[selectedOtomi] == sp) {
                                                matchedPairs = matchedPairs + selectedOtomi!!
                                                selectedOtomi = null
                                            } else {
                                                selectedOtomi = null
                                            }
                                        }
                                    },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(52.dp),
                                    shape = RoundedCornerShape(12.dp),
                                    colors = ButtonDefaults.outlinedButtonColors(
                                        containerColor = if (isMatched) Color(0xFFDCFCE7) else Color.White
                                    )
                                ) {
                                    Text(sp, color = Color(0xFF0F172A))
                                }
                            }
                        }
                    }
                }

                Button(
                    onClick = {
                        onLevelFinished(levelNumber)
                        step = 4
                    },
                    enabled = matchedPairs.size == 3,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    shape = RoundedCornerShape(26.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = AccentPink)
                ) {
                    Text("COMPROBAR", fontWeight = FontWeight.Bold, color = Color.White)
                }
            }

            // ETAPA 4: ¡LECCIÓN COMPLETADA! (Mockup-Lecciones completadas)
            4 -> {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        imageVector = Icons.Default.EmojiEvents,
                        contentDescription = null,
                        tint = GoldMedal,
                        modifier = Modifier.size(96.dp)
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = "¡LECCIÓN\nCOMPLETADA!",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.ExtraBold,
                        textAlign = TextAlign.Center,
                        color = Color(0xFF0F172A)
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "Has desbloqueado el siguiente nivel y guardado tu progreso en SQLite.",
                        textAlign = TextAlign.Center,
                        color = Color.Gray
                    )
                }

                Button(
                    onClick = onExitToMap,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp),
                    shape = RoundedCornerShape(27.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = AccentOrange)
                ) {
                    Text("VOLVER AL INICIO", fontWeight = FontWeight.Bold, color = Color.White)
                }
            }
        }
    }
}

// =========================================================================
// 5. SECCIÓN HISTORIA (Mockup-Historia)
// =========================================================================
@Composable
fun HistoryScreen(
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White)
            .statusBarsPadding()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "HISTORIA",
            fontSize = 24.sp,
            fontWeight = FontWeight.ExtraBold,
            color = Color(0xFF0F172A)
        )

        Spacer(modifier = Modifier.height(20.dp))

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(190.dp),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = RoyalBlue)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(
                    imageVector = Icons.Default.AccountBalance,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(56.dp)
                )
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = "Cultura Hñähñu • Valle del Mezquital",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    textAlign = TextAlign.Center
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Los otomíes (Hñähñu) son considerados uno de los pueblos originarios más antiguos del Altiplano Central de México. Mucho antes de que los mexicas fundaran Tenochtitlan, los otomíes ya habitaban el Valle de México, el Valle de Toluca y gran parte de lo que hoy es el estado de Hidalgo.\n\nSu lengua pertenece a la familia lingüística oto-mangue y destaca por su riqueza tonal y vocálica. Preservar el Hñähñu mediante herramientas digitales permite que las nuevas generaciones fortalezcan su identidad cultural incluso sin conexión a internet.",
            fontSize = 15.sp,
            lineHeight = 23.sp,
            color = Color(0xFF334155),
            textAlign = TextAlign.Justify
        )
    }
}

// =========================================================================
// 6. DICCIONARIO CON BUSCADOR Y CRUD COMPLETO (Mockup-Diccionario)
// =========================================================================
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DictionaryScreen(
    viewModel: HnaViewModel,
    modifier: Modifier = Modifier
) {
    val words by viewModel.filteredWords.collectAsState()
    val searchQuery by viewModel.searchQuery.collectAsState()

    var showWordDialog by remember { mutableStateOf(false) }
    var editingWord by remember { mutableStateOf<WordEntity?>(null) }
    var wordToDelete by remember { mutableStateOf<WordEntity?>(null) }

    Scaffold(
        modifier = modifier,
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    editingWord = null
                    showWordDialog = true
                },
                containerColor = RoyalBlue,
                contentColor = Color.White
            ) {
                Icon(Icons.Default.Add, contentDescription = "Agregar palabra")
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White)
                .statusBarsPadding()
                .padding(innerPadding)
                .padding(horizontal = 20.dp, vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "DICCIONARIO",
                fontSize = 22.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color(0xFF0F172A)
            )

            Spacer(modifier = Modifier.height(14.dp))

            OutlinedTextField(
                value = searchQuery,
                onValueChange = { viewModel.onSearchQueryChange(it) },
                placeholder = { Text("Ingrese palabra (Español u Otomí)...") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Buscar") },
                trailingIcon = {
                    if (searchQuery.isNotEmpty()) {
                        IconButton(onClick = { viewModel.onSearchQueryChange("") }) {
                            Icon(Icons.Default.Clear, contentDescription = "Limpiar")
                        }
                    }
                },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp)
            )

            Spacer(modifier = Modifier.height(14.dp))

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(10.dp),
                contentPadding = PaddingValues(bottom = 80.dp)
            ) {
                items(words, key = { it.id }) { word ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = LightBg),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = word.otomi,
                                    fontSize = 19.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = RoyalBlue
                                )
                                Text(
                                    text = "${word.spanish} • [${word.pronunciation}]",
                                    fontSize = 14.sp,
                                    color = Color(0xFF475569)
                                )
                                Text(
                                    text = word.category,
                                    fontSize = 11.sp,
                                    color = AccentGreen,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                            IconButton(onClick = {
                                editingWord = word
                                showWordDialog = true
                            }) {
                                Icon(Icons.Default.Edit, contentDescription = "Editar", tint = RoyalBlue)
                            }
                            IconButton(onClick = { wordToDelete = word }) {
                                Icon(Icons.Default.Delete, contentDescription = "Eliminar", tint = Color(0xFFDC2626))
                            }
                        }
                    }
                }
            }
        }
    }

    if (showWordDialog) {
        WordFormDialog(
            initialWord = editingWord,
            onDismiss = { showWordDialog = false },
            onSave = { sp, ot, cat, pron ->
                val ok = viewModel.saveOrUpdateWord(
                    id = editingWord?.id ?: 0,
                    spanish = sp,
                    otomi = ot,
                    category = cat,
                    pronunciation = pron
                )
                if (ok) showWordDialog = false
            }
        )
    }

    wordToDelete?.let { target ->
        AlertDialog(
            onDismissRequest = { wordToDelete = null },
            title = { Text("Eliminar palabra") },
            text = { Text("¿Seguro que deseas eliminar '${target.otomi}' (${target.spanish}) de SQLite?") },
            confirmButton = {
                TextButton(onClick = {
                    viewModel.deleteWord(target)
                    wordToDelete = null
                }) {
                    Text("Eliminar", color = MaterialTheme.colorScheme.error, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { wordToDelete = null }) { Text("Cancelar") }
            }
        )
    }
}

@Composable
fun WordFormDialog(
    initialWord: WordEntity?,
    onDismiss: () -> Unit,
    onSave: (String, String, String, String) -> Unit
) {
    var spanish by remember { mutableStateOf(initialWord?.spanish ?: "") }
    var otomi by remember { mutableStateOf(initialWord?.otomi ?: "") }
    var category by remember { mutableStateOf(initialWord?.category ?: "Saludos") }
    var pronunciation by remember { mutableStateOf(initialWord?.pronunciation ?: "") }
    var validationError by remember { mutableStateOf(false) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (initialWord == null) "Nueva Palabra Otomí" else "Editar Palabra", fontWeight = FontWeight.Bold) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(
                    value = spanish,
                    onValueChange = { spanish = it; validationError = false },
                    label = { Text("Español *") },
                    singleLine = true
                )
                OutlinedTextField(
                    value = otomi,
                    onValueChange = { otomi = it; validationError = false },
                    label = { Text("Otomí *") },
                    singleLine = true
                )
                OutlinedTextField(
                    value = category,
                    onValueChange = { category = it },
                    label = { Text("Categoría") },
                    singleLine = true
                )
                OutlinedTextField(
                    value = pronunciation,
                    onValueChange = { pronunciation = it },
                    label = { Text("Pronunciación") },
                    singleLine = true
                )
                if (validationError) {
                    Text("Español y Otomí son obligatorios.", color = MaterialTheme.colorScheme.error, fontSize = 12.sp)
                }
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    if (spanish.isBlank() || otomi.isBlank()) validationError = true
                    else onSave(spanish, otomi, category, pronunciation)
                },
                colors = ButtonDefaults.buttonColors(containerColor = RoyalBlue)
            ) {
                Text(if (initialWord == null) "Guardar" else "Actualizar")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancelar") }
        }
    )
}

// =========================================================================
// 7. PERFIL CON LOGROS DORADOS (Mockup-Perfil)
// =========================================================================
@Composable
fun ProfileScreen(
    profile: UserProfileEntity?,
    unlockedLevel: Int,
    onUpdateName: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var isEditingName by remember { mutableStateOf(false) }
    var newName by remember(profile) { mutableStateOf(profile?.userName ?: "") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White)
            .statusBarsPadding()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "PERFIL",
            fontSize = 22.sp,
            fontWeight = FontWeight.ExtraBold,
            color = Color(0xFF0F172A)
        )

        Surface(
            modifier = Modifier.size(104.dp),
            shape = CircleShape,
            color = Color(0xFFDBEAFE)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = Icons.Default.Face,
                    contentDescription = null,
                    tint = RoyalBlue,
                    modifier = Modifier.size(64.dp)
                )
            }
        }

        if (isEditingName) {
            OutlinedTextField(
                value = newName,
                onValueChange = { newName = it },
                label = { Text("Editar nombre") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            Button(
                onClick = {
                    if (newName.isNotBlank()) {
                        onUpdateName(newName)
                        isEditingName = false
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = RoyalBlue)
            ) {
                Text("Guardar nombre en Room")
            }
        } else {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = profile?.userName ?: "Estudiante UPP",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
                IconButton(onClick = { isEditingName = true }) {
                    Icon(Icons.Default.Edit, contentDescription = "Editar nombre", tint = RoyalBlue)
                }
            }
        }

        Text(
            text = "LOGROS",
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Gray
        )

        // LOGRO 1 (Dorado)
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp),
            shape = RoundedCornerShape(12.dp),
            color = if (profile?.lessonCompleted == true) GoldMedal else Color(0xFFE2E8F0)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Text(
                    text = if (profile?.lessonCompleted == true) "LOGRO 1: PRIMEROS SALUDOS" else "LOGRO 1 (Bloqueado)",
                    fontWeight = FontWeight.Bold,
                    color = if (profile?.lessonCompleted == true) Color.White else Color.Gray
                )
            }
        }

        // LOGRO 2 (Dorado al avanzar al nivel 3)
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp),
            shape = RoundedCornerShape(12.dp),
            color = if (unlockedLevel >= 3) GoldMedal else Color(0xFFE2E8F0)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Text(
                    text = if (unlockedLevel >= 3) "LOGRO 2: EXPLORADOR HÑÄHÑU" else "LOGRO 2 (Completa Nivel 2)",
                    fontWeight = FontWeight.Bold,
                    color = if (unlockedLevel >= 3) Color.White else Color.Gray
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Tu esfuerzo está dando frutos. ¡Sigue practicando tu otomí hoy!",
            fontSize = 13.sp,
            color = Color.Gray,
            textAlign = TextAlign.Center
        )
    }
}