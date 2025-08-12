package com.example.thamanyah.ui.view.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun DurationBox(durationSeconds: String) {
    Box(
        modifier = Modifier
            .background(Color.Gray.copy(alpha = 0.3f), RoundedCornerShape(80.dp))
            .padding(horizontal = 8.dp, vertical = 4.dp)
    ) {
        Row {
            Text(
                text = durationSeconds,
                fontSize = 12.sp
            )
            Icon(Icons.Default.PlayArrow, contentDescription = null, tint = Color.White)

        }

    }
}


