package com.example.thamanyah.data.model

data class Content(
    val article_id: String,
    val audio_url: String,
    val audiobook_id: String,
    val author_name: String,
    val avatar_url: String,
    val chapters: List<Any>,
    val description: String,
    val duration: String,            // بدل Int -> String
    val episode_count: String,       // بدل Int -> String
    val episode_id: String,
    val episode_type: String,
    val free_transcript_url: Any,
    val language: String,
    val name: String,
    val number: Any,
    val paid_early_access_audio_url: Any,
    val paid_early_access_date: Any,
    val paid_exclusive_start_time: String,  // بدل Int -> String
    val paid_exclusivity_type: Any,
    val paid_is_early_access: Boolean,
    val paid_is_exclusive: Boolean,
    val paid_is_exclusive_partially: Boolean,
    val paid_is_now_early_access: Boolean,
    val paid_transcript_url: Any,
    val podcastPopularityScore: String,   // بدل Int -> String
    val podcastPriority: String,           // بدل Int -> String
    val podcast_id: String,
    val podcast_name: String,
    val popularityScore: String,           // بدل Int -> String
    val priority: String,                   // بدل Int -> String
    val release_date: String,
    val score: String,                     // بدل Double -> String
    val season_number: Any,
    val separated_audio_url: String
)
