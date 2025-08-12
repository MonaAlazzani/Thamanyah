package com.example.thamanyah.ui.view.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage


@Composable
fun QueueCard(
    imageUrl: String,
    name: String,
    episodeCount: Int
) {
    Box(
        modifier = Modifier
            .padding(8.dp)
            .size(width = 200.dp, height = 100.dp)
    ) {
        AsyncImage(
            model = imageUrl,
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .matchParentSize()
                .clip(RoundedCornerShape(8.dp))
        )

        // Overlay column at bottom
        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .fillMaxWidth()
                .background(Color(0xAA000000)) // semi-transparent background
                .padding(6.dp)
        ) {
            Text(
                text = name,
                color = Color.White,
                fontSize = 14.sp,
                maxLines = 1
            )
            Text(
                text = "$episodeCount episodes",
                color = Color.LightGray,
                fontSize = 12.sp
            )
        }
    }
}
