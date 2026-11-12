package com.github.primechord.tests

import com.codeborne.selenide.Selenide.open
import com.github.primechord.api.steps.project.ProjectApiAssertions
import com.github.primechord.common.PLANNER_EMAIL
import com.github.primechord.common.PLANNER_PASSWORD
import com.github.primechord.common.UI_LOGIN_URL
import com.github.primechord.ui.pages.CreateFirstFloorPlanPage
import com.github.primechord.ui.pages.LoginPage
import com.github.primechord.ui.pages.OnboardingPage
import com.github.primechord.ui.pages.component.CookieBanner
import com.github.primechord.ui.pages.editor.FloatButtons
import com.github.primechord.ui.pages.editor.CatalogNavigationBar
import com.github.primechord.ui.pages.editor.CatalogSearchResults
import com.github.primechord.ui.pages.editor.EditorPage
import com.github.primechord.ui.pages.editor.EditorViewMode
import com.github.primechord.ui.pages.editor.FloorComponent
import com.github.primechord.ui.pages.editor.NavigationBarItem
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import kotlin.time.Duration.Companion.seconds

class FurniturePlacementTest {

    @BeforeEach
    fun setUp() {
        open(UI_LOGIN_URL)

        // Prefer to skip login flow and cookie accepting
        CookieBanner.accept()
        LoginPage.signIn(PLANNER_EMAIL, PLANNER_PASSWORD)
        OnboardingPage.skip()
    }

    @Test
    fun addsSofaToProject() {
        CreateFirstFloorPlanPage.createFromScratch()
        CatalogNavigationBar.open(NavigationBarItem.FURNISH)

        val projectHash = EditorPage.getProjectHash()
        ProjectApiAssertions.assertNonRoomItemsCount(
            projectHash = projectHash,
            expectedCount = 0,
        )

        FloorComponent.assertThatItemNotPresent()
        CatalogSearchResults.apply {
            search(SEARCH_QUERY)
            addItemToProject(itemIndex = 0)
        }

        FloatButtons.selectViewMode(EditorViewMode.MODE_3D)
        FloorComponent.assertItemPresent()
        ProjectApiAssertions.assertNonRoomItemsCount(
            projectHash = projectHash,
            expectedCount = 1,
            delay = 10.seconds,
        )
    }

    private companion object {
        const val SEARCH_QUERY = "Sofa"
    }
}
