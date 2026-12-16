package com.maxrave.simpmusic.viewModel

/**
 * MusiMax: a mix card on Home. Preset cards carry their YouTube Music search queries; the AI card
 * ([MixCard.isAi]) opens a prompt field and turns the request into queries through the AI provider
 * configured in Settings.
 */
data class MixCard(
    val title: String,
    val emoji: String,
    val queries: List<String>,
    val isAi: Boolean = false,
)

/** What the MusiMax mix row is doing. */
sealed interface MixState {
    data object Idle : MixState

    data class Loading(
        val name: String,
    ) : MixState

    data class Error(
        val message: String?,
    ) : MixState
}

/** The preset mix cards, with the daily card following the local hour. */
fun musimaxMixCards(hourOfDay: Int): List<MixCard> {
    val (dailyTitle, dailyEmoji, dailyQueries) =
        when (hourOfDay) {
            in 5..10 -> Triple("Morning Mix", "☀️", listOf("energetic morning music", "آهنگ های شاد صبحگاهی"))
            in 11..16 -> Triple("Focus Mix", "🎧", listOf("chill focus playlist", "موزیک آرام برای کار"))
            in 17..21 -> Triple("Evening Mix", "🌇", listOf("evening vibes songs", "آهنگ های عصرانه"))
            else -> Triple("Late Night Mix", "🌙", listOf("late night songs", "آهنگ های شبانه"))
        }
    return listOf(
        MixCard("Persian Pop", "🎵", listOf("persian pop hits", "بهترین پاپ فارسی")),
        MixCard("Persian Classic", "🪘", listOf("موسیقی سنتی ایرانی", "persian traditional music")),
        MixCard("Farsi Rap", "🎤", listOf("رپ فارسی", "persian rap")),
        MixCard("Golden Era", "📻", listOf("آهنگ های قدیمی ایرانی", "ebi googoosh dariush best songs")),
        MixCard(dailyTitle, dailyEmoji, dailyQueries),
        MixCard("AI Mix", "✨", emptyList(), isAi = true),
    )
}