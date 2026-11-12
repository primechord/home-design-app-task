package com.github.primechord.ui.pages.editor

import com.codeborne.selenide.CollectionCondition
import com.codeborne.selenide.Condition.visible
import com.codeborne.selenide.Selenide.element
import com.github.primechord.ui.selenide.x

object CatalogSearchResults {
    private const val SEARCH_LOCATOR = "//input[@placeholder='Search']"
    private const val CATALOG_LOCATOR = ".catalog-grid"
    private const val CATALOG_ITEM_SELECTOR = """div[draggable="true"]"""

    fun search(query: String) {
        x(SEARCH_LOCATOR)
            .shouldBe(visible)
            .click()

        x(SEARCH_LOCATOR)
            .sendKeys(query)
    }

    fun addItemToProject(itemIndex: Int) {
        element(CATALOG_LOCATOR)
            .findAll(CATALOG_ITEM_SELECTOR)
            .shouldHave(CollectionCondition.sizeGreaterThan(0))
        element(CATALOG_LOCATOR)
            .findAll(CATALOG_ITEM_SELECTOR)
            .get(itemIndex).click()
    }
}
