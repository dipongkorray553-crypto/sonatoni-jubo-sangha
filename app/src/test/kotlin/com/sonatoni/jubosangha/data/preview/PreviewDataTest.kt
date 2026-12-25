package com.sonatoni.jubosangha.data.preview

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class PreviewDataTest {
    @Test
    fun `preview totals are consistent`() {
        assertEquals(PreviewData.members.size, PreviewData.totalMembers)
        assertEquals(PreviewData.members.count { it.status == "Active" }, PreviewData.activeMembers)
        assertEquals(PreviewData.members.count { it.status == "Pending" }, PreviewData.pendingApplications)
        assertTrue(PreviewData.totalIncome > 0)
        assertTrue(PreviewData.totalExpense > 0)
        assertEquals(PreviewData.totalIncome - PreviewData.totalExpense, PreviewData.netBalance, 0.001)
    }

    @Test
    fun `preview collections are non-empty for ui`() {
        assertTrue(PreviewData.notices.isNotEmpty())
        assertTrue(PreviewData.events.isNotEmpty())
        assertTrue(PreviewData.transactions.isNotEmpty())
        assertTrue(PreviewData.meetings.isNotEmpty())
        assertTrue(PreviewData.gallery.isNotEmpty())
        assertTrue(PreviewData.notifications.isNotEmpty())
    }
}
