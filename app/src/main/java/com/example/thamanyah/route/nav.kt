package com.example.thamanyah.route

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.thamanyah.repository.PodcastRepository
import com.example.thamanyah.ui.view.components.BottomBar
import com.example.thamanyah.ui.view.pages.HomeScreen
import com.example.thamanyah.ui.view.pages.SearchScreen
import com.example.thamanyah.viewmodel.PodcastViewModel
import com.example.thamanyah.viewmodel.PodcastViewModelFactory
import com.example.thamanyah.viewmodel.SearchViewModel
import com.example.thamanyah.viewmodel.SearchViewModelFactory

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    // We will track current selected tab here
    var selectedTab by remember { mutableStateOf("home") }

    Scaffold (
        bottomBar = {
            BottomBar (
                currentSelected = selectedTab,
                onItemSelected = { tab ->
                    selectedTab = tab
                    // Navigate based on tab
                    when (tab) {
                        "home" -> navController.navigate("home") {
                            // Avoid building up back stack if already on home
                            popUpTo(navController.graph.startDestinationId) { inclusive = true }
                        }
                        "search" -> navController.navigate("search")
                        // add other routes if you have
                        else -> { /* handle others or ignore */ }
                    }
                }
            )
        }
    ) { innerPadding ->
        NavHost(navController = navController, startDestination = "home", Modifier.padding(innerPadding)) {
            composable("home") {
                val homeViewModel: PodcastViewModel = viewModel(factory = PodcastViewModelFactory(PodcastRepository()))
                HomeScreen(viewModel = homeViewModel, onNavigate = {
                    // For example: If you want SearchScreen via button inside HomeScreen
                    selectedTab = "search"
                    navController.navigate("search")
                })
            }
            composable("search") {
                val searchViewModel: SearchViewModel = viewModel(factory = SearchViewModelFactory(PodcastRepository()))
                SearchScreen(viewModel = searchViewModel, onNavigateBack = {
                    navController.popBackStack()
                    selectedTab = "home"
                })
            }
            // Add other destinations here if needed
        }
    }
}
