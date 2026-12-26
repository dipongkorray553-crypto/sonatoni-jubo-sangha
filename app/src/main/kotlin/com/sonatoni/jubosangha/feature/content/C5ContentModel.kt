package com.sonatoni.jubosangha.feature.content

/**
 * Pure, data-source-neutral content types for Phase C5.
 * Lists intentionally contain no sample records: an empty list means backend data is unavailable.
 */
enum class NoticeCategory(val key: String) {
    ALL("all"), GENERAL("general"), IMPORTANT("important"), EVENTS("events"), MEMBERSHIP("membership")
}

data class NoticeItem(
    val id: String,
    val titleBn: String,
    val titleEn: String,
    val category: NoticeCategory,
    val dateText: String?,
    val contentBn: String,
    val contentEn: String,
    val important: Boolean = false
)

object C5ContentLogic {
    fun filterNotices(
        notices: List<NoticeItem>,
        query: String,
        category: NoticeCategory,
        isBn: Boolean
    ): List<NoticeItem> {
        val normalized = query.trim().lowercase()
        return notices.filter { item ->
            val categoryMatches = category == NoticeCategory.ALL || item.category == category
            val textMatches = normalized.isEmpty() ||
                (if (isBn) item.titleBn else item.titleEn).lowercase().contains(normalized) ||
                (if (isBn) item.contentBn else item.contentEn).lowercase().contains(normalized)
            categoryMatches && textMatches
        }
    }

    fun noticeCategoryLabel(category: NoticeCategory, isBn: Boolean): String = when (category) {
        NoticeCategory.ALL -> if (isBn) "সকল" else "All"
        NoticeCategory.GENERAL -> if (isBn) "সাধারণ" else "General"
        NoticeCategory.IMPORTANT -> if (isBn) "গুরুত্বপূর্ণ" else "Important"
        NoticeCategory.EVENTS -> if (isBn) "ইভেন্ট" else "Events"
        NoticeCategory.MEMBERSHIP -> if (isBn) "সদস্যপদ" else "Membership"
    }
}
