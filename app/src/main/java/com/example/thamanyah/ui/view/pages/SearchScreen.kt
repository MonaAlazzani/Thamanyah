package com.example.thamanyah.ui.view.pages

import SectionCard
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.Alignment
import com.example.thamanyah.ui.view.components.SquareCard
import com.example.thamanyah.viewmodel.SearchViewModel
import kotlinx.coroutines.delay

@Composable
fun SearchScreen(
    viewModel: SearchViewModel,
    onNavigateBack: () -> Unit
) {
    val searchResults by viewModel.searchResults.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val error by viewModel.error.collectAsState()

    var query by remember { mutableStateOf("") }
    val coroutineScope = rememberCoroutineScope()

    // Manage debounced query input
    LaunchedEffect(query) {
        // تأخير 200 مللي ثانية بعد توقف المستخدم عن الكتابة قبل تنفيذ البحث
        delay(200)
        if (query.isNotBlank()) {
            viewModel.search(query)
        } else {
            viewModel.search("") // إعادة تعيين النتائج إذا الحقل فارغ
        }
    }

    Column(modifier = Modifier
        .fillMaxSize()
        .padding(16.dp)) {

        OutlinedTextField(
            value = query,
            onValueChange = {
                query = it
            },
            label = { Text("ابحث هنا") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            trailingIcon = {
                IconButton(onClick = { query = "" }) {
                    Icon(Icons.Default.Search, contentDescription = "Clear search")
                }
            }
        )

        Spacer(modifier = Modifier.height(12.dp))
        when {
            isLoading -> {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.CenterHorizontally))
            }
            error != null -> {
                Text("خطأ: $error", color = Color.Red)
            }
            searchResults != null && searchResults!!.sections.isNotEmpty() -> {
                val results = searchResults
                LazyColumn {
                    items(results!!.sections) { section ->
                        SectionCard(name = section.name)
                        CompactView(section = section)
                    }
                }
            }
            query.isNotBlank() && !isLoading -> {
                Text("لا توجد نتائج للبحث")
            }
        }




        Spacer(modifier = Modifier.weight(1f))

    }
}
