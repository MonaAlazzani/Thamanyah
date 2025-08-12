package com.example.thamanyah.ui.view.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage

@Composable
fun SquareCard(
    name: String,
    description: String,
    avatarUrl: String,
    duration: String
) {
    // تحويل duration من String إلى Int (ثواني)
    val totalSeconds = duration.toIntOrNull() ?: 0
    val hours = totalSeconds / 3600
    val minutes = (totalSeconds % 3600) / 60

    // تنسيق النص بالشكل "1h 30m" أو "30m" فقط لو ما في ساعات
    val durationText = buildString {
        if (hours > 0) append("${hours}h ")
        append("${minutes}m")
    }

    Box(
        modifier = Modifier
            .padding(12.dp)
    ) {
        Column(
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp)
        ) {
            AsyncImage(
                model = avatarUrl,
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(100.dp)
                    .clip(RoundedCornerShape(12.dp))
            )
            Text(text = name, color = Color.White, fontSize = 12.sp)
            Text(text = description.take(10), color = Color.White, fontSize = 12.sp)

            Spacer(modifier = Modifier.weight(1f)) // يدفع duration للصندوق لأسفل
DurationBox(
    durationSeconds = durationText
)
        }
    }
}
