package com.github.primechord.ui.pages.editor

import com.codeborne.selenide.Selenide.element

object CatalogNavigationBar {
    fun open(item: NavigationBarItem) = element(item.locator).click()
}

enum class NavigationBarItem(val locator: String) {
    FURNISH("""[data-testid="catalog-interior"]"""),
    MY_ITEMS("""[data-testid="catalog-favorites"]""")
}
