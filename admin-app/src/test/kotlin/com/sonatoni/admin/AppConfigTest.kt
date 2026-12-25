package com.sonatoni.admin

import com.sonatoni.core.common.AppConfig
import org.junit.Assert.assertEquals
import org.junit.Test

class AppConfigTest {
    @Test
    fun adminAppIdIsCorrect() {
        assertEquals("com.sonatoni.admin", AppConfig.ADMIN_APP_ID)
    }
}
