package com.example.thamanyah.ui.view.pages

import HomeAppBar
import SectionCard
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import com.example.thamanyah.data.model.Section
import com.example.thamanyah.ui.view.components.QueueCard

import com.example.thamanyah.ui.view.components.SquareCard
import com.example.thamanyah.ui.view.components.TwoLinesGrid
import com.example.thamanyah.viewmodel.PodcastViewModel
import kotlin.collections.chunked
import kotlin.collections.forEach
import androidx.compose.material3.Scaffold
import androidx.compose.material3.ScaffoldDefaults.contentWindowInsets
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.thamanyah.ui.view.components.BottomBar
import com.example.thamanyah.ui.view.components.ChipsRow

@Composable
fun HomeScreen(
    viewModel: PodcastViewModel,
    onNavigate: () -> Unit
) {
    val podcastData by viewModel.podcastData.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val error by viewModel.error.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.fetchHomeSections()
    }

    Box(modifier = Modifier.padding(12.dp)) {
        when {
            isLoading -> {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator(color = Color.White)
                }
            }

            error != null -> {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text(text = "Error: $error", color = Color.Red)
                }
            }

            podcastData != null -> {
                LazyColumn(modifier = Modifier.padding(16.dp)) {
                    item {
                        HomeAppBar(
                            userName = "Mona Alazzani",
                            userAvatarUrl = "https://i.pinimg.com/736x/2a/be/bf/2abebf2c9e4e0907b4fb4c7466366a82.jpg",
                            unreadAlertCount = 4
                        )
                    }
                    item {
                        ChipsRow(
                            items = podcastData!!.sections.map { it.name }
                        )

                    }
                    items(podcastData!!.sections) { section ->
                        Column {
                            SectionCard(name = section.name)
                            CompactView(section = section)
                        }
                    }
                }
            }
        }
    }
}
