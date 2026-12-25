package com.sonatoni.jubosangha.data.repository

import com.sonatoni.jubosangha.core.designsystem.BrandIdentity

/**
 * Phase 1 foundation repository placeholder.
 * Real data sources (Room/DataStore/remote) will be added in later phases.
 */
class AppInfoRepository {
    fun organizationNameBn(): String = BrandIdentity.organizationNameBn
    fun organizationNameEn(): String = BrandIdentity.organizationNameEnTitleCase
}
