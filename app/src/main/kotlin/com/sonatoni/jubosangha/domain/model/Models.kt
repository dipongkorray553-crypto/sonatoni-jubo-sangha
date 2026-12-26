package com.sonatoni.jubosangha.domain.model

data class Member(
    val id: String,
    val nameBn: String,
    val nameEn: String,
    val role: String,
    val phone: String,
    val area: String,
    val status: String, // Active/Pending/Inactive
    val bloodGroup: String = "",
    val joined: String = ""
)

data class Notice(
    val id: String,
    val titleBn: String,
    val titleEn: String,
    val date: String,
    val category: String,
    val bodyBn: String,
    val bodyEn: String,
    val pinned: Boolean = false
)

data class EventItem(
    val id: String,
    val titleBn: String,
    val titleEn: String,
    val date: String,
    val time: String,
    val location: String,
    val status: String, // Upcoming/Ongoing/Completed
    val descriptionBn: String,
    val descriptionEn: String
)

data class Transaction(
    val id: String,
    val titleBn: String,
    val titleEn: String,
    val amount: Double,
    val type: String, // IN/OUT
    val category: String,
    val date: String,
    val method: String
)

data class Meeting(
    val id: String,
    val titleBn: String,
    val titleEn: String,
    val date: String,
    val time: String,
    val location: String,
    val agendaBn: String,
    val agendaEn: String
)

data class GalleryItem(
    val id: String,
    val titleBn: String,
    val titleEn: String,
    val category: String,
    val date: String
)

data class NotificationItem(
    val id: String,
    val titleBn: String,
    val titleEn: String,
    val bodyBn: String,
    val bodyEn: String,
    val time: String,
    val read: Boolean = false
)

data class ActivityItem(
    val id: String,
    val titleBn: String,
    val titleEn: String,
    val time: String,
    val type: String
)
