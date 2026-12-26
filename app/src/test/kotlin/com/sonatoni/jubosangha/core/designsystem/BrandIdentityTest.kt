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
        assertEquals(0xFF641D35.toInt(), Maroon.toArgb())
        assertEquals(0xFFC9A45C.toInt(), Gold.toArgb())
        assertEquals(0xFFFAF6EE.toInt(), Ivory.toArgb())
        assertEquals(0xFF171216.toInt(), Charcoal.toArgb())
    }
}
