package com.example.hnaotomiapp.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector

enum class HnaTab(val label: String, val icon: ImageVector) {
    Mapa("Inicio", Icons.Default.Home),
    Historia("Historia", Icons.Default.AccountBalance),
    Diccionario("Diccionario", Icons.Default.Search),
    Perfil("Perfil", Icons.Default.Person)
}

@Composable
fun HnaBottomNavBar(
    selectedTab: HnaTab,
    onTabSelected: (HnaTab) -> Unit
) {
    NavigationBar(
        containerColor = Color.White,
        contentColor = Color(0xFF1E3A8A)
    ) {
        HnaTab.entries.forEach { tab ->
            NavigationBarItem(
                selected = selectedTab == tab,
                onClick = { onTabSelected(tab) },
                icon = { Icon(imageVector = tab.icon, contentDescription = tab.label) },
                label = { Text(text = tab.label) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = Color(0xFF1E3A8A),
                    selectedTextColor = Color(0xFF1E3A8A),
                    indicatorColor = Color(0xFFDBEAFE),
                    unselectedIconColor = Color.Gray,
                    unselectedTextColor = Color.Gray
                )
            )
        }
    }
}