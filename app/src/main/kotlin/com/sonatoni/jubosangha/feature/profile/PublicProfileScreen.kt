package com.sonatoni.jubosangha.feature.profile

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.sonatoni.jubosangha.core.ui.HeroBanner
import com.sonatoni.jubosangha.core.ui.InfoCard
import com.sonatoni.jubosangha.core.ui.PreviewBadge
import com.sonatoni.jubosangha.core.ui.ScreenScaffold
import com.sonatoni.jubosangha.core.ui.SectionTitle

@Composable
fun PublicProfileScreen(isBn: Boolean, onBack: () -> Unit) {
    ScreenScaffold(title = if (isBn) "সাংগঠনিক প্রোফাইল" else "Organization Profile", onBack = onBack) {
        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            item { PreviewBadge(isBn); Spacer(Modifier.height(8.dp)); HeroBanner(if (isBn) "সোনাতনী যুব সংঘ" else "Sonatoni Youth Association", if (isBn) "ঐক্য • সেবা • সংস্কৃতি" else "UNITY • SERVICE • CULTURE", if (isBn) "কমিউনিটি সংগঠন" else "Community organization") }
            item { SectionTitle(if (isBn) "আমাদের সম্পর্কে" else "About us"); InfoCard(if (isBn) "পরিচিতি" else "Introduction", if (isBn) "সোনাতনী যুব সংঘ একটি স্থানীয় যুব সংগঠন যা সমাজসেবা, শিক্ষা, সংস্কৃতি ও মানবিক কার্যক্রমে কাজ করে।" else "Sonatoni Youth Association is a local youth organization working in social service, education, culture, and humanitarian activities.") }
            item { SectionTitle(if (isBn) "মিশন ও ভিশন" else "Mission & Vision"); InfoCard(if (isBn) "মিশন" else "Mission", if (isBn) "যুবসমাজকে ঐক্যবদ্ধ করে সমাজের কল্যাণে কাজ করা।" else "Unite youth and work for community welfare."); Spacer(Modifier.height(10.dp)); InfoCard(if (isBn) "ভিশন" else "Vision", if (isBn) "একটি দায়িত্বশীল, সক্রিয় ও মানবিক যুব সমাজ গড়ে তোলা।" else "Build a responsible, active, and humane youth community.") }
            item { SectionTitle(if (isBn) "কার্যক্রম" else "Activities"); InfoCard(if (isBn) "মূল কার্যক্রম" else "Key activities", if (isBn) "রক্তদান, শীতবস্ত্র বিতরণ, বৃক্ষরোপণ, শিক্ষা সহায়তা, সাংস্কৃতিক অনুষ্ঠান।" else "Blood donation, winter relief, tree plantation, education support, cultural programs.") }
            item { Spacer(Modifier.height(24.dp)) }
        }
    }
}
