package com.example

import com.example.data.gemini.GeminiTimetableScanner
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35])
class GeminiTimetableScannerTest {

    @Test
    fun quotaFailureExplainsHowToRecover() {
        val message = GeminiTimetableScanner.apiErrorMessage(
            httpCode = 429,
            responseBody = """{"error":{"status":"RESOURCE_EXHAUSTED","message":"quota exceeded"}}"""
        )

        assertTrue(message.contains("quota", ignoreCase = true))
        assertTrue(message.contains("AI Studio"))
        assertTrue(message.contains("billing"))
    }

    @Test
    fun quotaDetailsInForbiddenResponseAreRecognized() {
        val message = GeminiTimetableScanner.apiErrorMessage(
            httpCode = 403,
            responseBody = """{"error":{"status":"PERMISSION_DENIED","message":"Free-tier quota limit is 0"}}"""
        )

        assertTrue(message.contains("quota", ignoreCase = true))
    }

    @Test
    fun malformedFailureBodyDoesNotLeakResponseContent() {
        val message = GeminiTimetableScanner.apiErrorMessage(
            httpCode = 503,
            responseBody = """not-json api-key=secret"""
        )

        assertTrue(message.contains("temporarily unavailable"))
        assertTrue(!message.contains("secret"))
    }
}
