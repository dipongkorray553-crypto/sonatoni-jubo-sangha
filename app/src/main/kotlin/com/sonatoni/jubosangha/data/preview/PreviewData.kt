package com.sonatoni.jubosangha.data.preview

import com.sonatoni.jubosangha.domain.model.*

/**
 * PREVIEW / SAMPLE DATA ONLY.
 * This is a local preview layer for Phase 2 UI development.
 * It is NOT real organizational data and MUST be replaced by real repositories
 * (Room/DataStore/remote API) in later phases.
 */
object PreviewData {
    const val PREVIEW_NOTICE_BN = "নমুনা ডাটা (প্রিভিউ)"
    const val PREVIEW_NOTICE_EN = "Sample preview data"

    val members = listOf(
        Member("M-001","রফিকুল ইসলাম","Rafiqul Islam","সভাপতি","01711-000001","সোনাতনী","Active","A+","2022-01-10"),
        Member("M-002","নাসরিন আক্তার","Nasrin Akter","সাধারণ সম্পাদক","01711-000002","সোনাতনী","Active","B+","2022-03-15"),
        Member("M-003","কামাল হোসেন","Kamal Hossain","কোষাধ্যক্ষ","01711-000003","বাজার পাড়া","Active","O+","2022-05-20"),
        Member("M-004","সুমি বেগম","Sumi Begum","সদস্য","01711-000004","উত্তর পাড়া","Pending","AB+","2026-11-01"),
        Member("M-005","আরিফ মাহমুদ","Arif Mahmud","সদস্য","01711-000005","দক্ষিণ পাড়া","Active","B-","2024-06-12"),
        Member("M-006","মিন্টু মিয়া","Mintu Mia","যুগ্ম সম্পাদক","01711-000006","সোনাতনী","Inactive","O-","2023-02-08")
    )

    val notices = listOf(
        Notice("N-001","মাসিক সাধারণ সভা আহ্বান","Monthly General Meeting Notice","2026-12-20","Meeting",
            "আগামী শুক্রবার বিকাল ৪টায় সংগঠনের কার্যালয়ে মাসিক সাধারণ সভা অনুষ্ঠিত হবে। সকল সদস্যের উপস্থিতি কাম্য।",
            "Monthly general meeting will be held this Friday at 4:00 PM at the office. All members are requested to attend.", true),
        Notice("N-002","শীতবস্ত্র বিতরণ কর্মসূচি","Winter Clothes Distribution","2026-12-18","Program",
            "শীতার্ত মানুষের মাঝে শীতবস্ত্র বিতরণ কর্মসূচি অনুষ্ঠিত হবে। স্বেচ্ছাসেবক আবেদন করুন।",
            "Winter clothes distribution program will be organized. Volunteers may apply.", false),
        Notice("N-003","সদস্য ফি পরিশোধের অনুরোধ","Membership Fee Reminder","2026-12-10","Finance",
            "ডিসেম্বর মাসের সদস্য ফি পরিশোধ করার জন্য অনুরোধ করা হলো।",
            "Members are requested to pay December membership fees.", false)
    )

    val events = listOf(
        EventItem("E-001","বার্ষিক সাংস্কৃতিক অনুষ্ঠান","Annual Cultural Program","2026-12-28","5:00 PM","সোনাতনী মাঠ","Upcoming",
            "সংগঠনের বার্ষিক সাংস্কৃতিক অনুষ্ঠান ও পুরস্কার বিতরণী।","Annual cultural program and award ceremony."),
        EventItem("E-002","রক্তদান ক্যাম্প","Blood Donation Camp","2026-12-30","10:00 AM","কমিউনিটি সেন্টার","Upcoming",
            "স্বেচ্ছায় রক্তদান ক্যাম্প। সবাই অংশগ্রহণ করুন।","Voluntary blood donation camp. Everyone is welcome."),
        EventItem("E-003","বৃক্ষরোপণ অভিযান","Tree Plantation Drive","2026-11-15","9:00 AM","সোনাতনী এলাকা","Completed",
            "পরিবেশ সুরক্ষায় বৃক্ষরোপণ অভিযান সম্পন্ন হয়েছে।","Tree plantation drive completed for environmental protection.")
    )

    val transactions = listOf(
        Transaction("T-001","মাসিক সদস্য ফি","Monthly Member Fees",12500.0,"IN","Membership","2026-12-01","Cash"),
        Transaction("T-002","দান (স্থানীয় ব্যবসায়ী)","Donation (Local Business)",25000.0,"IN","Donation","2026-12-05","Bank"),
        Transaction("T-003","ইভেন্ট সামগ্রী ক্রয়","Event Materials Purchase",4300.0,"OUT","Event","2026-12-07","Cash"),
        Transaction("T-004","অফিস ভাড়া","Office Rent",3000.0,"OUT","Operations","2026-12-10","bKash"),
        Transaction("T-005","শীতবস্ত্র ক্রয়","Winter Clothes Purchase",15000.0,"OUT","Welfare","2026-12-12","Bank")
    )

    val meetings = listOf(
        Meeting("Mtg-001","কার্যনির্বাহী কমিটি সভা","Executive Committee Meeting","2026-12-22","7:00 PM","সংগঠনের কার্যালয়","বাজেট পর্যালোচনা ও ইভেন্ট পরিকল্পনা","Budget review and event planning"),
        Meeting("Mtg-002","সাধারণ সদস্য সভা","General Member Meeting","2026-12-27","4:00 PM","সোনাতনী মাঠ অফিস","বার্ষিক রিপোর্ট ও নতুন সদস্য","Annual report and new members")
    )

    val gallery = listOf(
        GalleryItem("G-001","বৃক্ষরোপণ ২০২৬","Tree Plantation 2026","Social Work","2026-11-15"),
        GalleryItem("G-002","খেলাধুলা প্রতিযোগিতা","Sports Competition","Event","2026-10-05"),
        GalleryItem("G-003","শীতবস্ত্র বিতরণ","Winter Relief","Welfare","2025-12-20"),
        GalleryItem("G-004","সভা ও পরিকল্পনা","Meeting & Planning","Meeting","2026-09-01")
    )

    val notifications = listOf(
        NotificationItem("NT-1","নতুন সদস্য আবেদন","New Membership Application","সুমি বেগম সদস্য হিসেবে আবেদন করেছেন।","Sumi Begum applied for membership.","10 min ago", false),
        NotificationItem("NT-2","দান গ্রহণ","Donation Received","৳২৫,০০০ দান রেকর্ড করা হয়েছে (প্রিভিউ)।","৳25,000 donation recorded (preview).","1 hr ago", false),
        NotificationItem("NT-3","আসন্ন ইভেন্ট","Upcoming Event","বার্ষিক সাংস্কৃতিক অনুষ্ঠান ৩ দিন বাকি।","Annual Cultural Program in 3 days.","Today", true)
    )

    val activities = listOf(
        ActivityItem("A-1","নতুন নোটিশ প্রকাশিত","New notice published","Today","notice"),
        ActivityItem("A-2","সদস্য আবেদন পর্যালোচনা pending","Membership application pending review","Today","member"),
        ActivityItem("A-3","ডোনেশন এন্ট্রি যোগ হয়েছে","Donation entry added","Yesterday","finance"),
        ActivityItem("A-4","ইভেন্ট রেজিস্ট্রেশন চালু","Event registration opened","Yesterday","event")
    )

    val totalMembers = members.size
    val activeMembers = members.count { it.status == "Active" }
    val pendingApplications = members.count { it.status == "Pending" }
    val totalIncome = transactions.filter { it.type == "IN" }.sumOf { it.amount }
    val totalExpense = transactions.filter { it.type == "OUT" }.sumOf { it.amount }
    val totalDonations = transactions.filter { it.category == "Donation" }.sumOf { it.amount }
    val netBalance = totalIncome - totalExpense
}
