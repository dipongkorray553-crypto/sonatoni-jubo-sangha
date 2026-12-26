package com.sonatoni.jubosangha.feature.content

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class C5ContentLogicTest {
    private val notices = listOf(
        NoticeItem("n1", "সদস্য সভার নোটিশ", "Membership meeting notice", NoticeCategory.MEMBERSHIP, null, "সদস্যদের জন্য", "For members", false),
        NoticeItem("n2", "অনুষ্ঠানের ঘোষণা", "Event announcement", NoticeCategory.EVENTS, null, "সাংস্কৃতিক অনুষ্ঠান", "Cultural event", true),
        NoticeItem("n3", "সাধারণ ঘোষণা", "General announcement", NoticeCategory.GENERAL, null, "প্রয়োজনীয় তথ্য", "Important information", false)
    )

    @Test
    fun emptySourceReturnsNoNoticeResults() {
        assertTrue(C5ContentLogic.filterNotices(emptyList(), "", NoticeCategory.ALL, false).isEmpty())
    }

    @Test
    fun categoryFilterMatchesOnlySelectedCategory() {
        val result = C5ContentLogic.filterNotices(notices, "", NoticeCategory.EVENTS, false)
        assertEquals(listOf("n2"), result.map { it.id })
    }

    @Test
    fun englishSearchMatchesTitleAndContent() {
        val titleResult = C5ContentLogic.filterNotices(notices, "event", NoticeCategory.ALL, false)
        val contentResult = C5ContentLogic.filterNotices(notices, "cultural", NoticeCategory.ALL, false)
        assertEquals(listOf("n2"), titleResult.map { it.id })
        assertEquals(listOf("n2"), contentResult.map { it.id })
    }

    @Test
    fun bengaliSearchMatchesBengaliTitle() {
        val result = C5ContentLogic.filterNotices(notices, "সদস্য", NoticeCategory.ALL, true)
        assertEquals(listOf("n1"), result.map { it.id })
    }

    @Test
    fun categoryLabelsAreBilingual() {
        assertEquals("সকল", C5ContentLogic.noticeCategoryLabel(NoticeCategory.ALL, true))
        assertEquals("All", C5ContentLogic.noticeCategoryLabel(NoticeCategory.ALL, false))
        assertEquals("গুরুত্বপূর্ণ", C5ContentLogic.noticeCategoryLabel(NoticeCategory.IMPORTANT, true))
        assertEquals("Membership", C5ContentLogic.noticeCategoryLabel(NoticeCategory.MEMBERSHIP, false))
    }
}
