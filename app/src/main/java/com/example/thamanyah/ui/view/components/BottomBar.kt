package com.example.thamanyah.ui.view.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun BottomBar(
    currentSelected: String,
    onItemSelected: (String) -> Unit
) {
    val items = listOf(
        "home" to Icons.Default.Home,
        "search" to Icons.Default.Search,
        "group" to Icons.Default.AccountCircle,
        "book" to Icons.Default.DateRange,
        "settings" to Icons.Default.Settings
    )

    NavigationBar(
        containerColor = Color.Black,
        tonalElevation = 0.dp,
        modifier = Modifier.fillMaxWidth()
    ) {
        items.forEach { (key, icon) ->
            val selected = currentSelected == key
                   NavigationBarItem(
                        selected = selected,
                        onClick = { onItemSelected(key) },
                        icon = {
                            Icon(
                                imageVector = icon,
                                contentDescription = key,
                                tint = if (selected) Color.White else Color.Gray
                            )
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Color.White,
                            unselectedIconColor = Color.Gray,
                            selectedTextColor = Color.Transparent,
                            unselectedTextColor = Color.Transparent,
                            indicatorColor = Color.Transparent // هذه تحدد لون الخلفية عند التحديد
                        )
                    )

        }
    }
}
