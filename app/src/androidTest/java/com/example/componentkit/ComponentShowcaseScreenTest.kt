package com.example.componentkit

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import com.example.componentkit.ui.showcase.ComponentShowcaseScreen
import com.example.componentkit.ui.theme.AppTheme
import org.junit.Rule
import org.junit.Test

class ComponentShowcaseScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun showcaseScreenInteractionsWorkEndToEnd() {
        var useDynamic by mutableStateOf(false)
        composeTestRule.setContent {
            AppTheme(dynamicColor = useDynamic) {
                ComponentShowcaseScreen(
                    useDynamic = useDynamic,
                    onDynamicChange = { useDynamic = it }
                )
            }
        }

        // Title and initial state
        composeTestRule.onNodeWithText("Component Kit").assertIsDisplayed()
        composeTestRule.onNodeWithText("Pending").assertIsDisplayed()

        // Status cycling: Pending -> Active -> Done -> Reset -> Pending
        composeTestRule.onNodeWithText("Next status").performClick()
        composeTestRule.onNodeWithText("Active").assertIsDisplayed()
        composeTestRule.onNodeWithText("Next status").performClick()
        composeTestRule.onNodeWithText("Done").assertIsDisplayed()
        composeTestRule.onNodeWithText("Reset").performClick()
        composeTestRule.onNodeWithText("Pending").assertIsDisplayed()

        // Text field validation (>20 characters triggers error)
        composeTestRule.onNodeWithText("Your name").performTextInput("A very long student name")
        composeTestRule.onNodeWithText("Maximum 20 characters").assertIsDisplayed()

        // Expandable card shows personalized details
        composeTestRule.onNodeWithText("Lab 2-D").performClick()
        composeTestRule
            .onNodeWithText("Hello, A very long student name! This card reads only from MaterialTheme.")
            .assertIsDisplayed()

        // Extension component: KitRatingBar
        composeTestRule.onNodeWithContentDescription("Rate 5 out of 5").performClick()
        composeTestRule.onNodeWithText("Rate this kit: 5 / 5").assertIsDisplayed()
    }
}
