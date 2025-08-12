package com.example.thamanyah.ui.view.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import androidx.compose.ui.graphics.Color

@Composable
fun Stacked(
    imageUrls: List<String>,
    name: String,
    time: String,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.padding(8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Images stacked horizontally with overlap
        Box(modifier = Modifier.width(100.dp), contentAlignment = Alignment.CenterStart) {
            val displayedImages = imageUrls.take(4)
            displayedImages.forEachIndexed { index, url ->
                AsyncImage(
                    model = url,
                    contentDescription = "Image $index",
                    modifier = Modifier
                        .size(48.dp)
                        .clip(RoundedCornerShape(8.dp))
                        // Offset each image a bit to the right so they overlap slightly
                        .offset(x = (index * 20).dp),
                    contentScale = ContentScale.Crop
                )
            }
        }

        // Name and time column
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = name,
                color = Color.White,
                maxLines = 1
            )
            Text(
                text = time,
                color = Color.Gray,
                maxLines = 1,
                modifier = Modifier.padding(top = 4.dp)
            )
        }

        // Circular play icon
        Surface(
            shape = CircleShape,
            color = Color(0xFF1DB954), // Spotify green for example
            modifier = Modifier.size(40.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = Icons.Filled.PlayArrow,
                    contentDescription = "Play",
                    tint = Color.White,
                    modifier = Modifier.size(24.dp)
                )
            }
        }
    }
}
