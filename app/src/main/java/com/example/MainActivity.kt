package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.ui.screens.*
import com.example.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      MyApplicationTheme {
        SiFeliApp()
      }
    }
  }
}

sealed class BottomNavItem(val route: String, val icon: ImageVector, val selectedIcon: ImageVector, val label: String) {
    object Home : BottomNavItem("home", Icons.Outlined.Home, Icons.Filled.Home, "Beranda")
    object Deteksi : BottomNavItem("deteksi", Icons.Outlined.MonitorHeart, Icons.Filled.MonitorHeart, "Deteksi")
    object Edukasi : BottomNavItem("edukasi", Icons.Outlined.Article, Icons.Filled.Article, "Edukasi")
    object Lainnya : BottomNavItem("lainnya", Icons.Outlined.Menu, Icons.Filled.Menu, "Lainnya")
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SiFeliApp() {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    var showLainnyaModal by remember { mutableStateOf(false) }

    val items = listOf(
        BottomNavItem.Home,
        BottomNavItem.Deteksi,
        BottomNavItem.Edukasi,
        BottomNavItem.Lainnya
    )

    // Only show bottom bar on top level screens
    val showBottomBar = items.any { it.route == currentRoute }

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                NavigationBar(
                    containerColor = MaterialTheme.colorScheme.surface,
                    tonalElevation = 8.dp
                ) {
                    items.forEach { item ->
                        val selected = currentRoute == item.route
                        NavigationBarItem(
                            icon = {
                                Icon(
                                    imageVector = if (selected) item.selectedIcon else item.icon,
                                    contentDescription = item.label
                                )
                            },
                            label = { Text(item.label) },
                            selected = selected,
                            onClick = {
                                if (item.route == "lainnya") {
                                    showLainnyaModal = true
                                } else {
                                    navController.navigate(item.route) {
                                        popUpTo(navController.graph.startDestinationId) { saveState = true }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                }
                            }
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = BottomNavItem.Home.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(BottomNavItem.Home.route) { HomeScreen(navController) }
            composable(BottomNavItem.Deteksi.route) { DeteksiScreen() }
            composable(BottomNavItem.Edukasi.route) { EdukasiScreen(navController) }
            composable("edukasi_detail/{title}/{img}") { backStackEntry ->
                val title = backStackEntry.arguments?.getString("title") ?: ""
                val img = backStackEntry.arguments?.getString("img") ?: ""
                EdukasiDetailScreen(navController, title, img)
            }
            composable("faq") { FaqScreen(navController) }
            composable("pengumuman") { PengumumanScreen(navController) }
            composable("profil") { ProfilScreen(navController) }
        }

        if (showLainnyaModal) {
            ModalBottomSheet(
                onDismissRequest = { showLainnyaModal = false },
                containerColor = MaterialTheme.colorScheme.surface
            ) {
                LainnyaModalContent(navController, onDismiss = { showLainnyaModal = false })
            }
        }
    }
}
