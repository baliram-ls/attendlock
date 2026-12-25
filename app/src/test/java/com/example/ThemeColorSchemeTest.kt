package com.example

import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.test.junit4.createComposeRule
import com.example.ui.theme.AttendBluePrimary
import com.example.ui.theme.DarkBackground
import com.example.ui.theme.DarkSurface
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.theme.StatusAbsent
import com.example.ui.theme.StatusPresent
import com.example.ui.theme.TextPrimary
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode
import com.github.takahirom.roborazzi.RobolectricDeviceQualifiers

@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(qualifiers = RobolectricDeviceQualifiers.Pixel8, sdk = [35])
class ThemeColorSchemeTest {
    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun `light theme resolves surfaces text accents and status colors`() {
        var colors: List<Color>? = null
        composeTestRule.setContent {
            MyApplicationTheme(darkTheme = false) {
                val resolvedColors = listOf(
                    DarkBackground,
                    DarkSurface,
                    TextPrimary,
                    AttendBluePrimary,
                    StatusPresent,
                    StatusAbsent
                )
                SideEffect {
                    colors = resolvedColors
                }
            }
        }

        composeTestRule.waitForIdle()

        assertEquals(
            listOf(
                Color(0xFFF8FAFC),
                Color.White,
                Color(0xFF0F172A),
                Color(0xFF2563EB),
                Color(0xFF047857),
                Color(0xFFB91C1C)
            ),
            colors
        )
    }

    @Test
    fun `dark theme preserves dark palette and status colors`() {
        var colors: List<Color>? = null
        composeTestRule.setContent {
            MyApplicationTheme(darkTheme = true) {
                val resolvedColors = listOf(
                    DarkBackground,
                    DarkSurface,
                    TextPrimary,
                    AttendBluePrimary,
                    StatusPresent,
                    StatusAbsent
                )
                SideEffect {
                    colors = resolvedColors
                }
            }
        }

        composeTestRule.waitForIdle()

        assertEquals(
            listOf(
                Color(0xFF050505),
                Color(0xFF121214),
                Color(0xFFF8FAFC),
                Color(0xFF3B82F6),
                Color(0xFF10B981),
                Color(0xFFEF4444)
            ),
            colors
        )
    }
}
