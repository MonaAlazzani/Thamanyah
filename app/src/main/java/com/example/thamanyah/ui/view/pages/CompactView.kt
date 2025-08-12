package com.example.thamanyah.ui.view.pages

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.thamanyah.data.model.Section
import com.example.thamanyah.ui.view.components.QueueCard
import com.example.thamanyah.ui.view.components.SquareCard
import com.example.thamanyah.ui.view.components.TwoLinesGrid
import kotlin.collections.chunked


@Composable
fun CompactView(section: Section){
    if (section.type == "2_lines_grid") {
        val chunkedItems = section.content.chunked(2)

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentHeight()  // Let LazyRow wrap its tallest child height
                .padding(8.dp)
        ) {
            items(chunkedItems) { columnItems ->
                Column(
                    modifier = Modifier
                        .width(300.dp)
                        .wrapContentHeight(),  // Let column wrap content height
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    columnItems.forEach { contentItem ->
                        TwoLinesGrid(
                            imageUrl = contentItem.avatar_url,
                            releaseDate = contentItem.release_date,
                            name = contentItem.name,
                            durationSeconds = formatDuration(contentItem.duration.toIntOrNull() ?: 0)

                        )
                    }
                }
            }
        }

    } else {
        // For other section types, you can have a LazyRow with items here:
        LazyRow(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(start = 8.dp)
        ) {
            items(section.content) { contentItem ->

                if (section.type == "queue") {
                    QueueCard(
                        imageUrl = contentItem.avatar_url,
                        name = contentItem.name,
                        episodeCount = contentItem.episode_count.toIntOrNull()
                            ?: 0
                    )
                } else {
                    SquareCard(
                        name = contentItem.name,
                        description = contentItem.description,
                        avatarUrl = contentItem.avatar_url,
                        duration = contentItem.duration
                    )
                }
            }
        }
    }
}
fun formatDuration(seconds: Int): String {
    val minutes = seconds / 60
    val sec = seconds % 60
    return String.format("%d:%02d", minutes, sec)
}