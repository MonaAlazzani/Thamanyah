package com.example.thamanyah.ui.view.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ChipsRow(
    items: List<String>,
) {
    var selectedIndex by remember { mutableIntStateOf(-1) }

    LazyRow(
        modifier = Modifier.padding(12.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        contentPadding = PaddingValues(horizontal = 8.dp)
    ) {
        itemsIndexed(items) { index, item ->
            val isSelected = index == selectedIndex
            val backgroundColor = if (isSelected) Color(0xFFFF9800) /* Orange */ else Color.Black
            val textColor = Color.White

            Box(
                modifier = Modifier
                    .background(backgroundColor, RoundedCornerShape(16.dp))
                    .clickable {
                        selectedIndex = if (isSelected) -1 else index
                    }
                    .padding(horizontal = 16.dp, vertical = 8.dp)
            ) {
                Text(text = item, color = textColor, fontSize = 14.sp)
            }
        }
    }
}
