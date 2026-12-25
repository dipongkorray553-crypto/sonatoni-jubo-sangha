package com.sonatoni.jubosangha.core.navigation

object Routes {
    const val HOME = "home"
    const val MEMBERS = "members"
    const val FINANCE = "finance"
    const val MORE = "more"
    const val PUBLIC_PROFILE = "public_profile"
    const val MEMBER_DETAILS = "member_details/{id}"
    const val MEMBERSHIP_APPLICATION = "membership_application"
    const val APPLICATION_APPROVAL = "application_approval"
    const val COMMITTEE = "committee"
    const val NOTICES = "notices"
    const val EVENTS = "events"
    const val EVENT_DETAILS = "event_details/{id}"
    const val MEETINGS = "meetings"
    const val DONATIONS = "donations"
    const val INCOME_EXPENSE = "income_expense"
    const val RECEIPT = "receipt"
    const val REPORTS = "reports"
    const val GALLERY = "gallery"
    const val NOTIFICATIONS = "notifications"
    const val PROFILE = "profile"
    const val ADMIN = "admin"
    const val SETTINGS = "settings"

    fun memberDetails(id: String) = "member_details/$id"
    fun eventDetails(id: String) = "event_details/$id"
}
