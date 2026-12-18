package com.example.componentkit

import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.componentkit.ui.components.KitButtonStyle
import com.example.componentkit.ui.components.Status
import com.example.componentkit.ui.theme.AppShapes
import com.example.componentkit.ui.theme.AppTypography
import com.example.componentkit.ui.theme.DarkColors
import com.example.componentkit.ui.theme.LightColors
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

class ComponentKitUnitTest {

    @Test
    fun themeSchemesHaveDistinctLightAndDarkColors() {
        assertNotEquals(LightColors.primary, DarkColors.primary)
        assertNotEquals(LightColors.surface, DarkColors.surface)
        assertNotEquals(LightColors.background, DarkColors.background)
        assertNotEquals(LightColors.primaryContainer, DarkColors.primaryContainer)
        assertNotEquals(LightColors.secondaryContainer, DarkColors.secondaryContainer)
        assertNotEquals(LightColors.tertiaryContainer, DarkColors.tertiaryContainer)
    }

    @Test
    fun typographyMatchesLabSpecification() {
        assertEquals(28.sp, AppTypography.headlineMedium.fontSize)
        assertEquals(36.sp, AppTypography.headlineMedium.lineHeight)
        assertEquals(FontWeight.Bold, AppTypography.headlineMedium.fontWeight)

        assertEquals(16.sp, AppTypography.titleMedium.fontSize)
        assertEquals(24.sp, AppTypography.titleMedium.lineHeight)
        assertEquals(FontWeight.SemiBold, AppTypography.titleMedium.fontWeight)

        assertEquals(14.sp, AppTypography.bodyMedium.fontSize)
        assertEquals(20.sp, AppTypography.bodyMedium.lineHeight)

        assertEquals(14.sp, AppTypography.labelLarge.fontSize)
        assertEquals(20.sp, AppTypography.labelLarge.lineHeight)
        assertEquals(FontWeight.Medium, AppTypography.labelLarge.fontWeight)
    }

    @Test
    fun shapesAreConfigured() {
        assertNotEquals(AppShapes.small, AppShapes.medium)
        assertNotEquals(AppShapes.medium, AppShapes.large)
    }

    @Test
    fun statusCyclesThroughAllThreeValues() {
        val entries = Status.entries
        assertEquals(listOf(Status.Pending, Status.Active, Status.Done), entries)
        val afterPending = entries[(Status.Pending.ordinal + 1) % entries.size]
        val afterActive = entries[(afterPending.ordinal + 1) % entries.size]
        val afterDone = entries[(afterActive.ordinal + 1) % entries.size]
        assertEquals(Status.Active, afterPending)
        assertEquals(Status.Done, afterActive)
        assertEquals(Status.Pending, afterDone)
    }

    @Test
    fun buttonStylesContainAllThreeVariants() {
        assertEquals(
            listOf(KitButtonStyle.Filled, KitButtonStyle.Tonal, KitButtonStyle.Outlined),
            KitButtonStyle.entries
        )
    }

    @Test
    fun componentsFollowThreeLabRules() {
        val componentsDir = File("src/main/java/com/example/componentkit/ui/components")
        assertTrue("Components directory should exist", componentsDir.exists())
        val componentFiles = componentsDir.listFiles { file ->
            file.extension == "kt" && file.name != "ThemePreviews.kt"
        }.orEmpty()
        assertEquals(5, componentFiles.size)

        componentFiles.forEach { file ->
            val content = file.readText()
            assertFalse(
                "${file.name} must not hard-code Color(",
                content.contains("Color(")
            )
            assertFalse(
                "${file.name} must be stateless (no remember)",
                content.contains("remember")
            )
            assertTrue(
                "${file.name} must accept modifier: Modifier = Modifier",
                content.contains("modifier: Modifier = Modifier")
            )
        }
    }
}
