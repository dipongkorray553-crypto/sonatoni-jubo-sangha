package com.sonatoni.jubosangha.core.designsystem

import androidx.compose.ui.graphics.toArgb
import org.junit.Assert.assertEquals
import org.junit.Test

class BrandIdentityTest {
    @Test
    fun officialNamesAndMottoUseApprovedExactCopy() {
        assertEquals("সোনাতনী যুব সংঘ", BrandIdentity.organizationNameBn)
        assertEquals("SONATONI YOUTH ASSOCIATION", BrandIdentity.organizationNameEn)
        assertEquals("UNITY • SERVICE • CULTURE", BrandIdentity.mottoEn)
    }

    @Test
    fun primaryBrandColorsMatchTheBrandSpecification() {
        assertEquals(0xFF591D2B.toInt(), Maroon.toArgb())
        assertEquals(0xFFD4AF37.toInt(), Gold.toArgb())
        assertEquals(0xFFF8F1E5.toInt(), Ivory.toArgb())
        assertEquals(0xFF12090D.toInt(), Charcoal.toArgb())
    }
}
