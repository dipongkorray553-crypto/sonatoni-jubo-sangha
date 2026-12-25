package com.sonatoni.member

import com.sonatoni.core.common.AppConfig
import org.junit.Assert.assertEquals
import org.junit.Test

class AppConfigTest {
    @Test
    fun memberAppIdIsCorrect() {
        assertEquals("com.sonatoni.member", AppConfig.MEMBER_APP_ID)
    }
}
