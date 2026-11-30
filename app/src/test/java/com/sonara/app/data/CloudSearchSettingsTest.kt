package com.sonara.app.data

import org.junit.Assert.assertEquals
import org.junit.Test

class CloudSearchSettingsTest {
    @Test
    fun upgradesExistingQqSearchPreferenceWhileAllowingIndependentSelection() {
        assertEquals("qq", AlawSettings.normalizeCloudSearchSource(null, "qq"))
        assertEquals("netease", AlawSettings.normalizeCloudSearchSource(null, "all"))
        assertEquals("netease", AlawSettings.normalizeCloudSearchSource("netease", "qq"))
        assertEquals("qq", AlawSettings.normalizeCloudSearchSource("qq", "netease"))
        assertEquals("netease", AlawSettings.normalizeCloudSearchSource("unsupported", "qq"))
    }
}
